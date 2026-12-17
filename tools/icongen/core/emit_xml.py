"""Emit an Android Vector Drawable (`res/drawable/*.xml`) from an `Icon`."""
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
from .svgpath import to_path_data

_CAP = {"Butt": "butt", "Round": "round", "Square": "square"}
_JOIN = {"Miter": "miter", "Round": "round", "Bevel": "bevel"}
_TILE = {"Clamp": "clamp", "Repeated": "repeat", "Mirror": "mirror"}


def _color(argb: str) -> str:
    return "#" + argb


def _alpha(a: float) -> str:
    return fnum(a)


def _paint_is_gradient(paint: Paint | None) -> bool:
    return isinstance(paint, (LinearGradientPaint, RadialGradientPaint))


def _has_gradient(nodes: list[Node]) -> bool:
    for node in nodes:
        if isinstance(node, Path):
            if _paint_is_gradient(node.fill) or _paint_is_gradient(node.stroke):
                return True
        elif _has_gradient(node.children):
            return True
    return False


def _gradient_xml(name: str, paint: LinearGradientPaint | RadialGradientPaint, indent: str) -> str:
    gradient_attrs: list[str]
    if isinstance(paint, LinearGradientPaint):
        gradient_attrs = [
            'android:type="linear"',
            f'android:startX="{fnum(paint.x1)}"',
            f'android:startY="{fnum(paint.y1)}"',
            f'android:endX="{fnum(paint.x2)}"',
            f'android:endY="{fnum(paint.y2)}"',
            f'android:tileMode="{_TILE[paint.tile_mode]}"',
        ]
    else:
        gradient_attrs = [
            'android:type="radial"',
            f'android:centerX="{fnum(paint.cx)}"',
            f'android:centerY="{fnum(paint.cy)}"',
            f'android:gradientRadius="{fnum(paint.r)}"',
            f'android:tileMode="{_TILE[paint.tile_mode]}"',
        ]
    attrs = ("\n" + indent + "        ").join(gradient_attrs)
    stops = "\n".join(
        f'{indent}        <item android:offset="{fnum(s.offset)}" android:color="{_color(s.argb)}" />'
        for s in paint.stops
    )
    return (
        f'{indent}<aapt:attr name="android:{name}">\n'
        f"{indent}    <gradient\n"
        f"{indent}        {attrs}>\n"
        f"{stops}\n"
        f"{indent}    </gradient>\n"
        f"{indent}</aapt:attr>"
    )


def _path_xml(p: Path, indent: str) -> str:
    attrs = [f'android:pathData="{to_path_data(p.nodes)}"']
    children: list[str] = []
    if p.fill is not None:
        if isinstance(p.fill, SolidPaint):
            attrs.append(f'android:fillColor="{_color(p.fill.argb)}"')
        else:
            children.append(_gradient_xml("fillColor", p.fill, indent + "    "))
        if p.fill_alpha is not None:
            attrs.append(f'android:fillAlpha="{_alpha(p.fill_alpha)}"')
        if p.fill_type == "EvenOdd":
            attrs.append('android:fillType="evenOdd"')
    if p.stroke is not None:
        if isinstance(p.stroke, SolidPaint):
            attrs.append(f'android:strokeColor="{_color(p.stroke.argb)}"')
        else:
            children.append(_gradient_xml("strokeColor", p.stroke, indent + "    "))
        if p.stroke_alpha is not None:
            attrs.append(f'android:strokeAlpha="{_alpha(p.stroke_alpha)}"')
        if p.stroke_width is not None:
            attrs.append(f'android:strokeWidth="{p.stroke_width}"')
        if p.stroke_cap:
            attrs.append(f'android:strokeLineCap="{_CAP[p.stroke_cap]}"')
        if p.stroke_join:
            attrs.append(f'android:strokeLineJoin="{_JOIN[p.stroke_join]}"')
        if p.stroke_miter:
            attrs.append(f'android:strokeMiterLimit="{p.stroke_miter}"')
    body = ("\n" + indent + "    ").join(attrs)
    if not children:
        return f"{indent}<path\n{indent}    {body} />"
    child_body = "\n".join(children)
    return f"{indent}<path\n{indent}    {body}>\n{child_body}\n{indent}</path>"


def _group_xml(g: Group, indent: str) -> str:
    children = [_node_xml(child, indent + "    ") for child in g.children]
    body = "\n".join(
        [f'{indent}    <clip-path android:pathData="{to_path_data(g.clip)}" />', *children]
    )
    return f"{indent}<group>\n{body}\n{indent}</group>"


def _node_xml(node: Node, indent: str) -> str:
    if isinstance(node, Path):
        return _path_xml(node, indent)
    return _group_xml(node, indent)


def emit_xml(icon: Icon) -> str:
    namespaces = 'xmlns:android="http://schemas.android.com/apk/res/android"'
    if _has_gradient(icon.nodes):
        namespaces += '\n    xmlns:aapt="http://schemas.android.com/aapt"'
    body = "\n".join(_node_xml(node, "    ") for node in icon.nodes)
    return (
        f"<vector {namespaces}\n"
        f'    android:width="{icon.width}dp"\n'
        f'    android:height="{icon.height}dp"\n'
        f'    android:viewportWidth="{icon.width}"\n'
        f'    android:viewportHeight="{icon.height}">\n'
        f"{body}\n"
        "</vector>\n"
    )
