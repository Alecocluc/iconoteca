"""Parse one SVG file into an Icon model.

This is still a converter for generated vector assets, not a browser-grade SVG
renderer. It resolves the SVG features that Android VectorDrawable and Compose
ImageVector can represent, and raises for features that would otherwise render
silently wrong.
"""
from __future__ import annotations

import re
import xml.etree.ElementTree as ET
from dataclasses import dataclass, field
from typing import Iterable, TypeAlias

from . import primitives
from .affine import IDENTITY, Matrix, fnum, parse_numbers, parse_transform, scale, translate
from .svgpath import PathCommand, path_bounds, tokenize, transform_nodes

_INITIAL = {
    "fill": "black",
    "stroke": "none",
    "stroke-width": "1",
    "stroke-linecap": "butt",
    "stroke-linejoin": "miter",
    "stroke-miterlimit": "4",
    "fill-rule": "nonzero",
    "fill-opacity": "1",
    "stroke-opacity": "1",
    "opacity": "1",
    "color": None,
    "clip-path": None,
    "mask": None,
    "filter": None,
    "display": "inline",
    "visibility": "visible",
    "vector-effect": None,
}
_PROPS = tuple(_INITIAL)
_NON_INHERITED = (
    "clip-path",
    "mask",
    "opacity",
    "filter",
    "display",
    "vector-effect",
)

_CAP = {"butt": "Butt", "round": "Round", "square": "Square"}
_JOIN = {"miter": "Miter", "round": "Round", "bevel": "Bevel"}
_URL = re.compile(r"url\(\s*['\"]?#([^'\"\)]+)['\"]?\s*\)\s*(.*)")

_NAMED = {
    "aliceblue": "f0f8ff",
    "black": "000000",
    "blue": "0000ff",
    "cyan": "00ffff",
    "darkgray": "a9a9a9",
    "darkgrey": "a9a9a9",
    "gray": "808080",
    "green": "008000",
    "grey": "808080",
    "lime": "00ff00",
    "magenta": "ff00ff",
    "orange": "ffa500",
    "purple": "800080",
    "red": "ff0000",
    "silver": "c0c0c0",
    "transparent": "00000000",
    "white": "ffffff",
    "yellow": "ffff00",
}


class UnsupportedSvgError(ValueError):
    """Raised when the SVG uses a feature the generated targets cannot model."""


@dataclass(frozen=True)
class SolidPaint:
    argb: str


@dataclass(frozen=True)
class GradientStop:
    offset: float
    argb: str


@dataclass(frozen=True)
class LinearGradientPaint:
    stops: tuple[GradientStop, ...]
    x1: float
    y1: float
    x2: float
    y2: float
    tile_mode: str = "Clamp"


@dataclass(frozen=True)
class RadialGradientPaint:
    stops: tuple[GradientStop, ...]
    cx: float
    cy: float
    r: float
    tile_mode: str = "Clamp"


Paint: TypeAlias = SolidPaint | LinearGradientPaint | RadialGradientPaint


@dataclass
class Path:
    nodes: list[PathCommand]
    fill: Paint | None = None
    fill_alpha: float | None = None
    stroke: Paint | None = None
    stroke_alpha: float | None = None
    stroke_width: str | None = None
    stroke_cap: str | None = None
    stroke_join: str | None = None
    stroke_miter: str | None = None
    fill_type: str = "NonZero"


@dataclass
class Group:
    clip: list[PathCommand]
    children: list["Node"] = field(default_factory=list)


Node: TypeAlias = Path | Group


@dataclass
class Icon:
    width: str
    height: str
    nodes: list[Node] = field(default_factory=list)

    @property
    def paths(self) -> list[Path]:
        return list(_iter_paths(self.nodes))


@dataclass(frozen=True)
class _GradientTemplate:
    kind: str
    attrs: dict[str, str]
    stops: tuple[GradientStop, ...]


def _iter_paths(nodes: Iterable[Node]) -> Iterable[Path]:
    for node in nodes:
        if isinstance(node, Path):
            yield node
        else:
            yield from _iter_paths(node.children)


def _localname(tag: str) -> str:
    return tag.rsplit("}", 1)[-1]


def _style_dict(el: ET.Element) -> dict[str, str]:
    raw = el.get("style")
    if not raw:
        return {}
    out = {}
    for decl in raw.split(";"):
        if ":" in decl:
            k, v = decl.split(":", 1)
            out[k.strip()] = v.strip()
    return out


def _props_of(el: ET.Element) -> dict[str, str]:
    style = _style_dict(el)
    out = {}
    for p in _PROPS:
        v = style.get(p, el.get(p))
        if v is not None:
            out[p] = v
    return out


def _href(el: ET.Element) -> str | None:
    return (
        el.get("href")
        or el.get("{http://www.w3.org/1999/xlink}href")
        or el.get("xlink:href")
    )


def _url_ref(value: str | None) -> tuple[str, str | None]:
    if not value:
        return "", None
    low = value.strip().lower()
    if low in ("none", "inherit"):
        return "", None
    m = _URL.match(value.strip())
    if not m:
        return "", value.strip()
    return m.group(1), (m.group(2).strip() or None)


def _num(value: str | None, default: float = 0.0) -> float:
    if value is None:
        return default
    nums = parse_numbers(value)
    return nums[0] if nums else default


def _length_attr(el: ET.Element, key: str, default: float = 0.0) -> float:
    return _num(el.get(key), default)


def _pct_or_num(value: str | None, default: float, scale_value: float) -> float:
    if value is None:
        return default
    raw = value.strip()
    nums = parse_numbers(raw)
    if not nums:
        return default
    n = nums[0]
    if "%" in raw:
        return scale_value * n / 100.0
    return n


def _unit_coord(
    value: str | None,
    default: str,
    *,
    units: str,
    bbox: tuple[float, float, float, float],
    viewport: tuple[float, float],
    axis: str,
) -> float:
    raw = default if value is None else value
    nums = parse_numbers(raw)
    if not nums:
        return 0.0
    n = nums[0]
    is_pct = "%" in raw
    if units == "objectBoundingBox":
        x0, y0, x1, y1 = bbox
        size = (x1 - x0) if axis == "x" else (y1 - y0)
        start = x0 if axis == "x" else y0
        amount = n / 100.0 if is_pct else n
        return start + amount * size
    size = viewport[0] if axis == "x" else viewport[1]
    return n * size / 100.0 if is_pct else n


def _unit_radius(
    value: str | None,
    default: str,
    *,
    units: str,
    bbox: tuple[float, float, float, float],
    viewport: tuple[float, float],
) -> float:
    raw = default if value is None else value
    nums = parse_numbers(raw)
    if not nums:
        return 0.0
    n = nums[0]
    is_pct = "%" in raw
    if units == "objectBoundingBox":
        size = max(bbox[2] - bbox[0], bbox[3] - bbox[1])
        return (n / 100.0 if is_pct else n) * size
    size = max(viewport)
    return n * size / 100.0 if is_pct else n


def parse_color(value: str | None, default_color: str) -> str | None:
    if value is None:
        return None
    v = value.strip()
    low = v.lower()
    if low == "none":
        return None
    if low in ("currentcolor", "inherit"):
        v = default_color
        low = v.lower()
    if low == "transparent":
        return "00000000"
    if v.startswith("#"):
        h = v[1:]
        if len(h) == 3:
            r, g, b = h
            return ("FF" + r + r + g + g + b + b).upper()
        if len(h) == 4:
            r, g, b, a = h
            return (a + a + r + r + g + g + b + b).upper()
        if len(h) == 6:
            return ("FF" + h).upper()
        if len(h) == 8:
            return (h[6:8] + h[0:6]).upper()
    if low in _NAMED:
        h = _NAMED[low]
        return h.upper() if len(h) == 8 else ("FF" + h).upper()
    if low.startswith("rgb"):
        return _rgb_color(v)
    raise UnsupportedSvgError(f"unsupported color value {value!r}")


def _rgb_color(value: str) -> str:
    inside = value[value.find("(") + 1:value.rfind(")")]
    parts = [p.strip() for p in re.split(r"[,/ ]+", inside) if p.strip()]
    if len(parts) < 3:
        raise UnsupportedSvgError(f"unsupported color value {value!r}")

    def channel(raw: str) -> int:
        n = parse_numbers(raw)[0]
        if "%" in raw:
            n = n * 255.0 / 100.0
        return max(0, min(255, round(n)))

    def alpha(raw: str) -> int:
        n = parse_numbers(raw)[0]
        if "%" in raw:
            n = n / 100.0
        return max(0, min(255, round(n * 255.0)))

    a = alpha(parts[3]) if len(parts) > 3 else 255
    r, g, b = channel(parts[0]), channel(parts[1]), channel(parts[2])
    return f"{a:02X}{r:02X}{g:02X}{b:02X}"


def _with_alpha(argb: str, alpha: float) -> str:
    a = int(argb[0:2], 16)
    a = max(0, min(255, round(a * alpha)))
    return f"{a:02X}{argb[2:]}"


def _alpha_value(value: str | None, default: float = 1.0) -> float:
    if value is None:
        return default
    raw = value.strip()
    nums = parse_numbers(raw)
    if not nums:
        return default
    out = nums[0] / 100.0 if "%" in raw else nums[0]
    return max(0.0, min(1.0, out))


def _alpha(props: dict[str, str], key: str) -> float:
    return _alpha_value(props.get(key), 1.0) * _alpha_value(props.get("opacity"), 1.0)


def _hidden(props: dict[str, str]) -> bool:
    return props.get("display") == "none" or props.get("visibility") in ("hidden", "collapse")


def _child_inherited(props: dict[str, str]) -> dict[str, str]:
    child = props.copy()
    for key in _NON_INHERITED:
        child[key] = _INITIAL[key]
    return child


def _to_d(tag: str, el: ET.Element) -> str | None:
    g = lambda k, d=0.0: _length_attr(el, k, d)
    if tag == "path":
        return el.get("d")
    if tag == "circle":
        return primitives.circle(g("cx"), g("cy"), g("r"))
    if tag == "ellipse":
        return primitives.ellipse(g("cx"), g("cy"), g("rx"), g("ry"))
    if tag == "line":
        return primitives.line(g("x1"), g("y1"), g("x2"), g("y2"))
    if tag == "rect":
        rx = el.get("rx")
        ry = el.get("ry")
        rxv = _num(rx, _num(ry, 0.0))
        ryv = _num(ry, _num(rx, 0.0))
        return primitives.rect(g("x"), g("y"), g("width"), g("height"), rxv, ryv)
    if tag == "polyline":
        return primitives.polyline(el.get("points", ""))
    if tag == "polygon":
        return primitives.polygon(el.get("points", ""))
    return None


def _viewport(root: ET.Element) -> tuple[float, float, float, float]:
    vb = root.get("viewBox")
    if vb:
        nums = parse_numbers(vb)
        if len(nums) >= 4:
            return nums[0], nums[1], nums[2], nums[3]
    width = _pct_or_num(root.get("width"), 24.0, 24.0)
    height = _pct_or_num(root.get("height"), 24.0, 24.0)
    return 0.0, 0.0, width, height


def parse_svg(text: str, default_color: str, *, ignore_filters: bool = False) -> Icon:
    root = ET.fromstring(text)
    min_x, min_y, w, h = _viewport(root)
    id_map = _collect_ids(root)
    viewport = (w, h)
    root_props = {**_INITIAL, **_props_of(root)}
    root_matrix = translate(-min_x, -min_y)

    def color_basis(props: dict[str, str]) -> str:
        color = props.get("color")
        if color and color.lower() != "currentcolor":
            parsed = parse_color(color, default_color)
            if parsed is not None:
                return "#" + parsed[2:]
        return default_color

    def resolve_gradient(ref: str, bbox: tuple[float, float, float, float]) -> Paint:
        template = gradient_template(ref, set())
        units = template.attrs.get("gradientUnits", "objectBoundingBox")
        if units not in ("objectBoundingBox", "userSpaceOnUse"):
            raise UnsupportedSvgError(f"unsupported gradientUnits {units!r} in #{ref}")
        tile_mode = _tile_mode(template.attrs.get("spreadMethod", "pad"))
        transform = parse_transform(template.attrs.get("gradientTransform"))

        if template.kind == "linearGradient":
            x1 = _unit_coord(template.attrs.get("x1"), "0%", units=units, bbox=bbox, viewport=viewport, axis="x")
            y1 = _unit_coord(template.attrs.get("y1"), "0%", units=units, bbox=bbox, viewport=viewport, axis="y")
            x2 = _unit_coord(template.attrs.get("x2"), "100%", units=units, bbox=bbox, viewport=viewport, axis="x")
            y2 = _unit_coord(template.attrs.get("y2"), "0%", units=units, bbox=bbox, viewport=viewport, axis="y")
            x1, y1 = transform.apply(x1, y1)
            x2, y2 = transform.apply(x2, y2)
            return LinearGradientPaint(template.stops, x1, y1, x2, y2, tile_mode)

        cx = _unit_coord(template.attrs.get("cx"), "50%", units=units, bbox=bbox, viewport=viewport, axis="x")
        cy = _unit_coord(template.attrs.get("cy"), "50%", units=units, bbox=bbox, viewport=viewport, axis="y")
        r = _unit_radius(template.attrs.get("r"), "50%", units=units, bbox=bbox, viewport=viewport)
        fx = template.attrs.get("fx")
        fy = template.attrs.get("fy")
        if fx is not None or fy is not None:
            fxx = _unit_coord(fx, template.attrs.get("cx", "50%"), units=units, bbox=bbox, viewport=viewport, axis="x")
            fyy = _unit_coord(fy, template.attrs.get("cy", "50%"), units=units, bbox=bbox, viewport=viewport, axis="y")
            if abs(fxx - cx) > 1e-4 or abs(fyy - cy) > 1e-4:
                raise UnsupportedSvgError(f"focal radial gradients are not supported in #{ref}")
        cx, cy = transform.apply(cx, cy)
        rx, ry = transform.apply_vector(r, 0.0)
        radius = max(0.0, (rx * rx + ry * ry) ** 0.5)
        return RadialGradientPaint(template.stops, cx, cy, radius or r, tile_mode)

    def gradient_template(ref: str, seen: set[str]) -> _GradientTemplate:
        if ref in seen:
            raise UnsupportedSvgError(f"recursive gradient reference #{ref}")
        seen.add(ref)
        el = id_map.get(ref)
        if el is None:
            raise UnsupportedSvgError(f"missing gradient #{ref}")
        tag = _localname(el.tag)
        if tag not in ("linearGradient", "radialGradient"):
            raise UnsupportedSvgError(f"#{ref} is not a gradient")

        attrs: dict[str, str] = {}
        stops: tuple[GradientStop, ...] = ()
        href = _href(el)
        if href and href.startswith("#"):
            base = gradient_template(href[1:], seen)
            attrs.update(base.attrs)
            stops = base.stops

        for key, value in el.attrib.items():
            if _localname(key) not in ("id", "href"):
                attrs[_localname(key)] = value
        own_stops = tuple(_parse_stop(stop, color_basis(root_props)) for stop in el if _localname(stop.tag) == "stop")
        if own_stops:
            stops = own_stops
        if len(stops) == 1:
            stops = (GradientStop(0.0, stops[0].argb), GradientStop(1.0, stops[0].argb))
        if not stops:
            raise UnsupportedSvgError(f"gradient #{ref} has no stops")
        return _GradientTemplate(tag, attrs, stops)

    def paint_of(value: str | None, props: dict[str, str], bbox: tuple[float, float, float, float] | None) -> Paint | None:
        if value is None:
            return None
        ref, fallback = _url_ref(value)
        basis = color_basis(props)
        if ref:
            if bbox is None:
                raise UnsupportedSvgError(f"paint server #{ref} needs drawable bounds")
            try:
                return resolve_gradient(ref, bbox)
            except UnsupportedSvgError:
                if fallback:
                    color = parse_color(fallback, basis)
                    return SolidPaint(color) if color is not None else None
                raise
        color = parse_color(value, basis)
        return SolidPaint(color) if color is not None else None

    def clip_from_props(
        props: dict[str, str],
        matrix: Matrix,
        bbox: tuple[float, float, float, float] | None,
        seen: set[str],
    ) -> list[PathCommand]:
        out: list[PathCommand] = []
        for key in ("clip-path", "mask"):
            ref, _fallback = _url_ref(props.get(key))
            if ref:
                out.extend(clip_ref(ref, key, matrix, bbox, seen))
        return out

    def clip_ref(
        ref: str,
        kind: str,
        matrix: Matrix,
        bbox: tuple[float, float, float, float] | None,
        seen: set[str],
    ) -> list[PathCommand]:
        if ref in seen:
            raise UnsupportedSvgError(f"recursive {kind} reference #{ref}")
        target = id_map.get(ref)
        if target is None:
            raise UnsupportedSvgError(f"missing {kind} #{ref}")
        tag = _localname(target.tag)
        units = target.get("clipPathUnits", "userSpaceOnUse") if tag == "clipPath" else "userSpaceOnUse"
        if units == "objectBoundingBox":
            if bbox is None:
                raise UnsupportedSvgError(f"{kind} #{ref} needs drawable bounds")
            x0, y0, x1, y1 = bbox
            base = translate(x0, y0) @ scale(x1 - x0, y1 - y0)
        else:
            base = matrix
        return geometry_from(target, root_props, base, seen | {ref})

    def wrap_clipped(nodes: list[Node], props: dict[str, str], matrix: Matrix, bbox: tuple[float, float, float, float] | None, seen: set[str]) -> list[Node]:
        clip = clip_from_props(props, matrix, bbox, seen)
        if clip and nodes:
            return [Group(clip=clip, children=nodes)]
        return nodes

    def walk(
        el: ET.Element,
        inherited: dict[str, str],
        matrix: Matrix,
        seen: set[str],
        inherited_alpha: float = 1.0,
    ) -> list[Node]:
        tag = _localname(el.tag)
        local_props = _props_of(el)
        props = {**inherited, **local_props}
        if _hidden(props):
            return []
        local_matrix = matrix @ parse_transform(el.get("transform"))
        if not ignore_filters and props.get("filter") not in (None, "none"):
            raise UnsupportedSvgError("filters are not supported by ImageVector/VectorDrawable")

        if tag in ("defs", "linearGradient", "radialGradient", "clipPath", "mask", "symbol", "title", "desc", "metadata"):
            return []
        if tag in ("image", "text", "foreignObject"):
            raise UnsupportedSvgError(f"<{tag}> cannot be represented as vector path data")
        if tag == "use":
            use_alpha = inherited_alpha * _alpha_value(local_props.get("opacity"), 1.0)
            nodes = walk_use(el, props, local_matrix, seen, use_alpha)
            return wrap_clipped(nodes, props, local_matrix, _nodes_bounds(nodes), seen)
        if tag in ("g", "svg"):
            child_props = _child_inherited(props)
            child_alpha = inherited_alpha * _alpha_value(local_props.get("opacity"), 1.0)
            children: list[Node] = []
            for child in el:
                children.extend(walk(child, child_props, local_matrix, seen, child_alpha))
            return wrap_clipped(children, props, local_matrix, _nodes_bounds(children), seen)

        d = _to_d(tag, el)
        if not d:
            return []
        raw_nodes = tokenize(d)
        nodes = transform_nodes(raw_nodes, local_matrix)
        bbox = path_bounds(nodes)
        fill = paint_of(props.get("fill"), props, bbox)
        stroke = paint_of(props.get("stroke"), props, bbox)
        if fill is None and stroke is None:
            return []
        p = Path(nodes=nodes)
        if fill is not None:
            p.fill = fill
            fa = _alpha(props, "fill-opacity") * inherited_alpha
            p.fill_alpha = fa if fa < 1.0 else None
            p.fill_type = "EvenOdd" if props.get("fill-rule") == "evenodd" else "NonZero"
        if stroke is not None:
            p.stroke = stroke
            sa = _alpha(props, "stroke-opacity") * inherited_alpha
            p.stroke_alpha = sa if sa < 1.0 else None
            p.stroke_width = _stroke_width(props, local_matrix)
            p.stroke_cap = _CAP.get((props.get("stroke-linecap") or "butt").lower())
            p.stroke_join = _JOIN.get((props.get("stroke-linejoin") or "miter").lower())
            miter = props.get("stroke-miterlimit")
            if miter and miter != "4":
                p.stroke_miter = fnum(_num(miter, 4.0))
        return wrap_clipped([p], props, local_matrix, bbox, seen)

    def walk_use(
        el: ET.Element,
        props: dict[str, str],
        matrix: Matrix,
        seen: set[str],
        inherited_alpha: float,
    ) -> list[Node]:
        href = _href(el)
        if not href or not href.startswith("#"):
            raise UnsupportedSvgError("<use> without local href cannot be resolved")
        ref = href[1:]
        if ref in seen:
            raise UnsupportedSvgError(f"recursive <use> reference #{ref}")
        target = id_map.get(ref)
        if target is None:
            raise UnsupportedSvgError(f"missing <use> target #{ref}")
        target_tag = _localname(target.tag)
        x = _length_attr(el, "x")
        y = _length_attr(el, "y")
        use_matrix = matrix @ translate(x, y)
        target_props = _child_inherited(props)
        if target_tag == "symbol":
            vb = target.get("viewBox")
            if vb:
                nums = parse_numbers(vb)
                if len(nums) >= 4:
                    tw = _length_attr(el, "width", nums[2])
                    th = _length_attr(el, "height", nums[3])
                    use_matrix = use_matrix @ scale(tw / nums[2], th / nums[3]) @ translate(-nums[0], -nums[1])
            nodes: list[Node] = []
            for child in target:
                nodes.extend(walk(child, target_props, use_matrix, seen | {ref}, inherited_alpha))
            return nodes
        return walk(target, target_props, use_matrix, seen | {ref}, inherited_alpha)

    def geometry_from(el: ET.Element, inherited: dict[str, str], matrix: Matrix, seen: set[str]) -> list[PathCommand]:
        tag = _localname(el.tag)
        props = {**inherited, **_props_of(el)}
        if _hidden(props):
            return []
        local_matrix = matrix @ parse_transform(el.get("transform"))
        if tag == "use":
            nodes: list[PathCommand] = []
            for node in walk_use(el, props, local_matrix, seen, 1.0):
                nodes.extend(_node_clip_data(node))
            return nodes
        d = _to_d(tag, el)
        if d:
            return transform_nodes(tokenize(d), local_matrix)
        nodes: list[PathCommand] = []
        if tag in ("clipPath", "mask", "g", "svg", "symbol", "defs"):
            child_props = _child_inherited(props)
            for child in el:
                nodes.extend(geometry_from(child, child_props, local_matrix, seen))
        return nodes

    icon = Icon(width=fnum(w), height=fnum(h))
    icon.nodes = walk(root, root_props, root_matrix, set())
    return icon


def _parse_stop(el: ET.Element, default_color: str) -> GradientStop:
    style = _style_dict(el)
    offset = _alpha_value(style.get("offset", el.get("offset")), 0.0)
    color_value = style.get("stop-color", el.get("stop-color", "black"))
    opacity = _alpha_value(style.get("stop-opacity", el.get("stop-opacity")), 1.0)
    opacity *= _alpha_value(style.get("opacity", el.get("opacity")), 1.0)
    color = parse_color(color_value, default_color)
    if color is None:
        color = "00000000"
    return GradientStop(offset, _with_alpha(color, opacity))


def _tile_mode(spread: str) -> str:
    low = spread.lower()
    if low in ("pad", "clamp"):
        return "Clamp"
    if low == "repeat":
        return "Repeated"
    if low == "reflect":
        return "Mirror"
    raise UnsupportedSvgError(f"unsupported gradient spreadMethod {spread!r}")


def _stroke_width(props: dict[str, str], matrix: Matrix) -> str:
    raw = props.get("stroke-width", "1")
    width = _num(raw, 1.0)
    if props.get("vector-effect") != "non-scaling-stroke":
        width *= matrix.stroke_scale()
    return fnum(width)


def _collect_ids(root: ET.Element) -> dict[str, ET.Element]:
    out: dict[str, ET.Element] = {}
    for el in root.iter():
        ident = el.get("id")
        if ident:
            out[ident] = el
    return out


def _node_clip_data(node: Node) -> list[PathCommand]:
    if isinstance(node, Path):
        return node.nodes
    out: list[PathCommand] = []
    for child in node.children:
        out.extend(_node_clip_data(child))
    return out


def _nodes_bounds(nodes: list[Node]) -> tuple[float, float, float, float] | None:
    boxes = []
    for node in nodes:
        if isinstance(node, Path):
            box = path_bounds(node.nodes)
        else:
            box = _nodes_bounds(node.children)
        if box is not None:
            boxes.append(box)
    if not boxes:
        return None
    return (
        min(b[0] for b in boxes),
        min(b[1] for b in boxes),
        max(b[2] for b in boxes),
        max(b[3] for b in boxes),
    )
