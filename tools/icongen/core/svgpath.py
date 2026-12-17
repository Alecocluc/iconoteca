"""SVG path `d` parsing and re-emission.

`tokenize` turns a `d` string into a flat list of single `PathCommand`s with
implicit repeats expanded and the `M`->`L` rule applied. Numeric arguments are
kept as their *original textual tokens* (only sign/decimal normalized) so that
re-emission is byte-faithful and free of float drift. Arc flags are kept as the
single chars `"0"`/`"1"`.

The same command list feeds both emitters:
- `to_path_data` -> a compact comma-separated `d` string for Android pathData.
- the Kotlin emitter walks the commands directly.
"""
from __future__ import annotations

import math
import re
from dataclasses import dataclass

from .affine import IDENTITY, Matrix, fnum

_NUM = re.compile(r"[-+]?(?:\d*\.\d+|\d+\.?)(?:[eE][-+]?\d+)?")
_SEP = " \t\r\n,"
_CMDS = "MmLlHhVvCcSsQqTtAaZz"

# argument count per command (lower-cased key)
_ARGC = {"m": 2, "l": 2, "h": 1, "v": 1, "c": 6, "s": 4, "q": 4, "t": 2, "a": 7, "z": 0}


@dataclass(frozen=True)
class PathCommand:
    cmd: str            # single SVG command letter, e.g. 'M', 'l', 'a', 'Z'
    args: tuple[str, ...]  # textual argument tokens (arc flags are '0'/'1')


def _skip_sep(d: str, i: int) -> int:
    n = len(d)
    while i < n and d[i] in _SEP:
        i += 1
    return i


def tokenize(d: str) -> list[PathCommand]:
    nodes: list[PathCommand] = []
    i, n = 0, len(d)
    cur: str | None = None
    while i < n:
        ch = d[i]
        if ch in _SEP:
            i += 1
            continue
        if ch in _CMDS:
            cur = ch
            i += 1
            if cur in "Zz":
                nodes.append(PathCommand(cur, ()))
                cur = None
            continue
        if cur is None:
            raise ValueError(f"path data must start with a command: {d!r}")
        cmd = cur
        argc = _ARGC[cmd.lower()]
        is_arc = cmd in "Aa"
        args: list[str] = []
        for k in range(argc):
            i = _skip_sep(d, i)
            if is_arc and k in (3, 4):
                if i >= n or d[i] not in "01":
                    raise ValueError(f"bad arc flag at {i} in {d!r}")
                args.append(d[i])
                i += 1
            else:
                m = _NUM.match(d, i)
                if not m:
                    raise ValueError(f"expected number at {i} in {d!r}")
                args.append(m.group())
                i = m.end()
        nodes.append(PathCommand(cmd, tuple(args)))
        # after the first M/m group, subsequent coordinate groups are implicit L/l
        if cmd == "M":
            cur = "L"
        elif cmd == "m":
            cur = "l"
    return nodes


def to_path_data(nodes: list[PathCommand]) -> str:
    """Serialize commands to a compact, unambiguous `d` string (comma-separated
    args), suitable for Android `android:pathData`."""
    return "".join(cmd.cmd + ",".join(cmd.args) for cmd in nodes)


def transform_nodes(nodes: list[PathCommand], matrix: Matrix = IDENTITY) -> list[PathCommand]:
    """Return absolute path commands with ``matrix`` applied.

    If the matrix is identity, the original command list is returned unchanged so
    generated output for simple icons stays byte-stable. When a transform is
    needed, shorthand commands are expanded, H/V become L, and arcs become cubic
    curves because a generic affine matrix can turn circular arcs into shapes
    that SVG arc parameters cannot express.
    """
    if matrix.is_identity():
        return nodes
    out: list[PathCommand] = []
    for seg in _absolute_segments(nodes):
        kind = seg[0]
        if kind == "Z":
            out.append(PathCommand("Z", ()))
        elif kind == "M":
            out.append(PathCommand("M", _point_args(matrix, seg[1], seg[2])))
        elif kind == "L":
            out.append(PathCommand("L", _point_args(matrix, seg[1], seg[2])))
        elif kind == "Q":
            out.append(PathCommand("Q", _points_args(matrix, seg[1:])))
        elif kind == "C":
            out.append(PathCommand("C", _points_args(matrix, seg[1:])))
        elif kind == "A":
            _x0, _y0, rx, ry, rot, large, sweep, x1, y1, x2, y2 = seg[1:]
            cubics = _arc_to_cubics(x1, y1, rx, ry, rot, large, sweep, x2, y2)
            if not cubics:
                out.append(PathCommand("L", _point_args(matrix, x2, y2)))
            for cubic in cubics:
                out.append(PathCommand("C", _points_args(matrix, cubic)))
    return out


def path_bounds(nodes: list[PathCommand]) -> tuple[float, float, float, float] | None:
    points: list[tuple[float, float]] = []
    for seg in _absolute_segments(nodes):
        kind = seg[0]
        if kind in ("M", "L"):
            points.append((seg[1], seg[2]))
        elif kind == "Q":
            points.extend([(seg[1], seg[2]), (seg[3], seg[4])])
        elif kind == "C":
            points.extend([(seg[1], seg[2]), (seg[3], seg[4]), (seg[5], seg[6])])
        elif kind == "A":
            _x0, _y0, rx, ry, rot, large, sweep, x1, y1, x2, y2 = seg[1:]
            points.append((x1, y1))
            points.append((x2, y2))
            for cubic in _arc_to_cubics(x1, y1, rx, ry, rot, large, sweep, x2, y2):
                points.extend([(cubic[0], cubic[1]), (cubic[2], cubic[3]), (cubic[4], cubic[5])])
    if not points:
        return None
    xs = [p[0] for p in points]
    ys = [p[1] for p in points]
    return min(xs), min(ys), max(xs), max(ys)


def _point_args(matrix: Matrix, x: float, y: float) -> tuple[str, str]:
    tx, ty = matrix.apply(x, y)
    return fnum(tx), fnum(ty)


def _points_args(matrix: Matrix, values: tuple[float, ...]) -> tuple[str, ...]:
    args: list[str] = []
    for i in range(0, len(values), 2):
        args.extend(_point_args(matrix, values[i], values[i + 1]))
    return tuple(args)


def _f(tok: str) -> float:
    return float(tok)


def _absolute_segments(nodes: list[PathCommand]) -> list[tuple]:
    out: list[tuple] = []
    cx = cy = 0.0
    sx = sy = 0.0
    last_cubic: tuple[float, float] | None = None
    last_quad: tuple[float, float] | None = None
    prev = ""

    for node in nodes:
        cmd = node.cmd
        lower = cmd.lower()
        rel = cmd.islower()
        args = tuple(_f(a) for a in node.args)

        def abs_xy(x: float, y: float) -> tuple[float, float]:
            return (cx + x, cy + y) if rel else (x, y)

        if lower == "z":
            out.append(("Z",))
            cx, cy = sx, sy
            last_cubic = None
            last_quad = None
        elif lower == "m":
            cx, cy = abs_xy(args[0], args[1])
            sx, sy = cx, cy
            out.append(("M", cx, cy))
            last_cubic = None
            last_quad = None
        elif lower == "l":
            cx, cy = abs_xy(args[0], args[1])
            out.append(("L", cx, cy))
            last_cubic = None
            last_quad = None
        elif lower == "h":
            cx = cx + args[0] if rel else args[0]
            out.append(("L", cx, cy))
            last_cubic = None
            last_quad = None
        elif lower == "v":
            cy = cy + args[0] if rel else args[0]
            out.append(("L", cx, cy))
            last_cubic = None
            last_quad = None
        elif lower == "c":
            x1, y1 = abs_xy(args[0], args[1])
            x2, y2 = abs_xy(args[2], args[3])
            cx, cy = abs_xy(args[4], args[5])
            out.append(("C", x1, y1, x2, y2, cx, cy))
            last_cubic = (x2, y2)
            last_quad = None
        elif lower == "s":
            if prev.lower() in ("c", "s") and last_cubic is not None:
                x1, y1 = 2 * cx - last_cubic[0], 2 * cy - last_cubic[1]
            else:
                x1, y1 = cx, cy
            x2, y2 = abs_xy(args[0], args[1])
            cx, cy = abs_xy(args[2], args[3])
            out.append(("C", x1, y1, x2, y2, cx, cy))
            last_cubic = (x2, y2)
            last_quad = None
        elif lower == "q":
            x1, y1 = abs_xy(args[0], args[1])
            cx, cy = abs_xy(args[2], args[3])
            out.append(("Q", x1, y1, cx, cy))
            last_quad = (x1, y1)
            last_cubic = None
        elif lower == "t":
            if prev.lower() in ("q", "t") and last_quad is not None:
                x1, y1 = 2 * cx - last_quad[0], 2 * cy - last_quad[1]
            else:
                x1, y1 = cx, cy
            cx, cy = abs_xy(args[0], args[1])
            out.append(("Q", x1, y1, cx, cy))
            last_quad = (x1, y1)
            last_cubic = None
        elif lower == "a":
            x1, y1 = cx, cy
            cx, cy = abs_xy(args[5], args[6])
            out.append(("A", x1, y1, abs(args[0]), abs(args[1]), args[2], args[3], args[4], x1, y1, cx, cy))
            last_cubic = None
            last_quad = None
        prev = cmd
    return out


def _angle(ux: float, uy: float, vx: float, vy: float) -> float:
    dot = ux * vx + uy * vy
    length = math.hypot(ux, uy) * math.hypot(vx, vy)
    if length == 0:
        return 0.0
    value = max(-1.0, min(1.0, dot / length))
    sign = -1.0 if ux * vy - uy * vx < 0 else 1.0
    return sign * math.acos(value)


def _arc_to_cubics(
    x1: float,
    y1: float,
    rx: float,
    ry: float,
    rotation: float,
    large_arc: float,
    sweep: float,
    x2: float,
    y2: float,
) -> list[tuple[float, float, float, float, float, float]]:
    if rx == 0 or ry == 0 or (x1 == x2 and y1 == y2):
        return []

    phi = math.radians(rotation % 360.0)
    cos_phi = math.cos(phi)
    sin_phi = math.sin(phi)
    dx = (x1 - x2) / 2.0
    dy = (y1 - y2) / 2.0
    x1p = cos_phi * dx + sin_phi * dy
    y1p = -sin_phi * dx + cos_phi * dy

    rx = abs(rx)
    ry = abs(ry)
    lam = (x1p * x1p) / (rx * rx) + (y1p * y1p) / (ry * ry)
    if lam > 1:
        s = math.sqrt(lam)
        rx *= s
        ry *= s

    rx2 = rx * rx
    ry2 = ry * ry
    x1p2 = x1p * x1p
    y1p2 = y1p * y1p
    denom = rx2 * y1p2 + ry2 * x1p2
    if denom == 0:
        return []
    sign = -1.0 if bool(large_arc) == bool(sweep) else 1.0
    coef = sign * math.sqrt(max(0.0, (rx2 * ry2 - rx2 * y1p2 - ry2 * x1p2) / denom))
    cxp = coef * (rx * y1p / ry)
    cyp = coef * (-ry * x1p / rx)
    cx = cos_phi * cxp - sin_phi * cyp + (x1 + x2) / 2.0
    cy = sin_phi * cxp + cos_phi * cyp + (y1 + y2) / 2.0

    theta1 = _angle(1.0, 0.0, (x1p - cxp) / rx, (y1p - cyp) / ry)
    delta = _angle(
        (x1p - cxp) / rx,
        (y1p - cyp) / ry,
        (-x1p - cxp) / rx,
        (-y1p - cyp) / ry,
    )
    if not sweep and delta > 0:
        delta -= 2 * math.pi
    elif sweep and delta < 0:
        delta += 2 * math.pi

    segs = max(1, int(math.ceil(abs(delta) / (math.pi / 2.0))))
    delta_seg = delta / segs
    cubics: list[tuple[float, float, float, float, float, float]] = []

    def map_point(x: float, y: float) -> tuple[float, float]:
        return (
            cx + rx * cos_phi * x - ry * sin_phi * y,
            cy + rx * sin_phi * x + ry * cos_phi * y,
        )

    t = theta1
    for _ in range(segs):
        t2 = t + delta_seg
        alpha = 4.0 / 3.0 * math.tan((t2 - t) / 4.0)
        p1 = (math.cos(t) - alpha * math.sin(t), math.sin(t) + alpha * math.cos(t))
        p2 = (math.cos(t2) + alpha * math.sin(t2), math.sin(t2) - alpha * math.cos(t2))
        p3 = (math.cos(t2), math.sin(t2))
        c1 = map_point(*p1)
        c2 = map_point(*p2)
        p = map_point(*p3)
        cubics.append((c1[0], c1[1], c2[0], c2[1], p[0], p[1]))
        t = t2
    return cubics
