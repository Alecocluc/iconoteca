"""Emit a Compose `ImageVector` extension property (`*-cmp` source) from an `Icon`.

Produces the lazily-initialized per-icon property used by consumers:
`val <Receiver>.<Name>: ImageVector` backed by a private nullable field.
"""
from __future__ import annotations

from .affine import fnum
from .parse import (
    Group,
    Icon,
    LinearGradientPaint,
    Node,
    Paint,
    Path,
    RadialGradientPaint,
    SolidPaint,
)
from .svgpath import PathCommand

_METHOD = {
    "M": "moveTo", "m": "moveToRelative",
    "L": "lineTo", "l": "lineToRelative",
    "H": "horizontalLineTo", "h": "horizontalLineToRelative",
    "V": "verticalLineTo", "v": "verticalLineToRelative",
    "C": "curveTo", "c": "curveToRelative",
    "S": "reflectiveCurveTo", "s": "reflectiveCurveToRelative",
    "Q": "quadTo", "q": "quadToRelative",
    "T": "reflectiveQuadTo", "t": "reflectiveQuadToRelative",
    "A": "arcTo", "a": "arcToRelative",
}


def kt_num(tok: str) -> str:
    """SVG numeric token -> valid Kotlin Float literal (`.5` -> `0.5f`)."""
    s = tok
    if s and s[0] == "+":
        s = s[1:]
    if s.startswith("."):
        s = "0" + s
    elif s.startswith("-."):
        s = "-0" + s[1:]
    if s.endswith("."):
        s += "0"
    return s + "f"


def _flag(tok: str) -> str:
    return "true" if tok == "1" else "false"


def _node_line(node: PathCommand) -> str:
    cmd, args = node.cmd, node.args
    if cmd in "Zz":
        return "close()"
    method = _METHOD[cmd]
    if cmd in "Aa":
        rx, ry, rot, large, sweep, x, y = args
        return (
            f"{method}({kt_num(rx)}, {kt_num(ry)}, {kt_num(rot)}, "
            f"{_flag(large)}, {_flag(sweep)}, {kt_num(x)}, {kt_num(y)})"
        )
    return f"{method}({', '.join(kt_num(a) for a in args)})"


def _paint_expr(paint: Paint) -> str:
    if isinstance(paint, SolidPaint):
        return f"SolidColor(Color(0x{paint.argb}))"
    stops = ", ".join(f"{kt_num(fnum(s.offset))} to Color(0x{s.argb})" for s in paint.stops)
    if isinstance(paint, LinearGradientPaint):
        return (
            f"Brush.linearGradient({stops}, "
            f"start = Offset({kt_num(fnum(paint.x1))}, {kt_num(fnum(paint.y1))}), "
            f"end = Offset({kt_num(fnum(paint.x2))}, {kt_num(fnum(paint.y2))}), "
            f"tileMode = TileMode.{paint.tile_mode})"
        )
    return (
        f"Brush.radialGradient({stops}, "
        f"center = Offset({kt_num(fnum(paint.cx))}, {kt_num(fnum(paint.cy))}), "
        f"radius = {kt_num(fnum(paint.r))}, "
        f"tileMode = TileMode.{paint.tile_mode})"
    )


def _path_block(p: Path, indent: str) -> list[str]:
    args: list[str] = []
    if p.fill is not None:
        if p.fill_type == "EvenOdd":
            args.append("pathFillType = PathFillType.EvenOdd")
        args.append(f"fill = {_paint_expr(p.fill)}")
        if p.fill_alpha is not None:
            args.append(f"fillAlpha = {kt_num(fnum(p.fill_alpha))}")
    if p.stroke is not None:
        args.append(f"stroke = {_paint_expr(p.stroke)}")
        if p.stroke_alpha is not None:
            args.append(f"strokeAlpha = {kt_num(fnum(p.stroke_alpha))}")
        if p.stroke_width is not None:
            args.append(f"strokeLineWidth = {kt_num(p.stroke_width)}")
        if p.stroke_cap:
            args.append(f"strokeLineCap = StrokeCap.{p.stroke_cap}")
        if p.stroke_join:
            args.append(f"strokeLineJoin = StrokeJoin.{p.stroke_join}")
        if p.stroke_miter:
            args.append(f"strokeLineMiter = {kt_num(p.stroke_miter)}")
    lines = [f"{indent}path("]
    for a in args:
        lines.append(f"{indent}    {a},")
    lines.append(f"{indent}) {{")
    for node in p.nodes:
        lines.append(f"{indent}    {_node_line(node)}")
    lines.append(f"{indent}}}")
    return lines


def _clip_block(nodes: list[PathCommand], indent: str) -> list[str]:
    lines = [f"{indent}clipPathData = PathData {{"]
    for node in nodes:
        lines.append(f"{indent}    {_node_line(node)}")
    lines.append(f"{indent}}},")
    return lines


def _group_block(g: Group, indent: str) -> list[str]:
    lines = [f"{indent}group("]
    lines.extend(_clip_block(g.clip, indent + "    "))
    lines.append(f"{indent}) {{")
    for child in g.children:
        lines.extend(_node_block(child, indent + "    "))
    lines.append(f"{indent}}}")
    return lines


def _node_block(node: Node, indent: str) -> list[str]:
    if isinstance(node, Path):
        return _path_block(node, indent)
    return _group_block(node, indent)


def _walk_nodes(nodes: list[Node]) -> list[Node]:
    out: list[Node] = []
    for node in nodes:
        out.append(node)
        if isinstance(node, Group):
            out.extend(_walk_nodes(node.children))
    return out


def _imports(icon: Icon) -> list[str]:
    base = {
        "androidx.compose.ui.graphics.Color",
        "androidx.compose.ui.graphics.vector.ImageVector",
        "androidx.compose.ui.graphics.vector.path",
        "androidx.compose.ui.unit.dp",
    }
    nodes = _walk_nodes(icon.nodes)
    paints = [paint for p in icon.paths for paint in (p.fill, p.stroke) if paint is not None]
    if any(isinstance(paint, SolidPaint) for paint in paints):
        base.add("androidx.compose.ui.graphics.SolidColor")
    if any(isinstance(paint, (LinearGradientPaint, RadialGradientPaint)) for paint in paints):
        base.add("androidx.compose.ui.geometry.Offset")
        base.add("androidx.compose.ui.graphics.Brush")
        base.add("androidx.compose.ui.graphics.TileMode")
    if any(isinstance(node, Group) for node in nodes):
        base.add("androidx.compose.ui.graphics.vector.PathData")
        base.add("androidx.compose.ui.graphics.vector.group")
    for p in icon.paths:
        if p.fill is not None and p.fill_type == "EvenOdd":
            base.add("androidx.compose.ui.graphics.PathFillType")
        if p.stroke_cap:
            base.add("androidx.compose.ui.graphics.StrokeCap")
        if p.stroke_join:
            base.add("androidx.compose.ui.graphics.StrokeJoin")
    return sorted(base)


def emit_kt(icon: Icon, *, package: str, receiver: str, prop: str) -> str:
    backing = "_" + prop
    imports = "\n".join(f"import {i}" for i in _imports(icon))
    body: list[str] = []
    for node in icon.nodes:
        body.extend(_node_block(node, "            "))
    body_str = "\n".join(body)
    return (
        f"package {package}\n\n"
        f"{imports}\n\n"
        f"public val {receiver}.{prop}: ImageVector\n"
        f"    get() {{\n"
        f"        if ({backing} != null) {{\n"
        f"            return {backing}!!\n"
        f"        }}\n"
        f"        {backing} = ImageVector.Builder(\n"
        f'            name = "{prop}",\n'
        f"            defaultWidth = {icon.width}.dp,\n"
        f"            defaultHeight = {icon.height}.dp,\n"
        f"            viewportWidth = {icon.width}f,\n"
        f"            viewportHeight = {icon.height}f,\n"
        f"        ).apply {{\n"
        f"{body_str}\n"
        f"        }}.build()\n"
        f"        return {backing}!!\n"
        f"    }}\n\n"
        f'@Suppress("ObjectPropertyName")\n'
        f"private var {backing}: ImageVector? = null\n"
    )
