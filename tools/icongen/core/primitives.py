"""Convert SVG basic shapes to equivalent path `d` strings.

Output is a plain `d` string that the parser then tokenizes, so shapes and
`<path>` elements share one code path downstream. Computed coordinates are
formatted with `fnum` (fixed precision, trailing zeros stripped) for stable,
deterministic output.
"""
from __future__ import annotations


def fnum(v: float) -> str:
    s = f"{v:.4f}".rstrip("0").rstrip(".")
    if s in ("", "-0"):
        return "0"
    return s


def circle(cx: float, cy: float, r: float) -> str:
    return ellipse(cx, cy, r, r)


def ellipse(cx: float, cy: float, rx: float, ry: float) -> str:
    # two relative semicircle arcs starting at the left-most point
    return (
        f"M{fnum(cx - rx)} {fnum(cy)}"
        f"a{fnum(rx)} {fnum(ry)} 0 1 0 {fnum(2 * rx)} 0"
        f"a{fnum(rx)} {fnum(ry)} 0 1 0 {fnum(-2 * rx)} 0"
        "z"
    )


def line(x1: float, y1: float, x2: float, y2: float) -> str:
    return f"M{fnum(x1)} {fnum(y1)}L{fnum(x2)} {fnum(y2)}"


def _points(points: str) -> list[tuple[str, str]]:
    nums = [t for t in points.replace(",", " ").split() if t]
    return [(nums[i], nums[i + 1]) for i in range(0, len(nums) - 1, 2)]


def polyline(points: str, close: bool = False) -> str:
    pts = _points(points)
    if not pts:
        return ""
    d = f"M{pts[0][0]} {pts[0][1]}" + "".join(f"L{x} {y}" for x, y in pts[1:])
    return d + "z" if close else d


def polygon(points: str) -> str:
    return polyline(points, close=True)


def rect(x: float, y: float, w: float, h: float, rx: float, ry: float) -> str:
    rx = max(0.0, min(rx, w / 2))
    ry = max(0.0, min(ry, h / 2))
    if rx == 0 and ry == 0:
        return f"M{fnum(x)} {fnum(y)}h{fnum(w)}v{fnum(h)}h{fnum(-w)}z"
    return (
        f"M{fnum(x + rx)} {fnum(y)}"
        f"h{fnum(w - 2 * rx)}"
        f"a{fnum(rx)} {fnum(ry)} 0 0 1 {fnum(rx)} {fnum(ry)}"
        f"v{fnum(h - 2 * ry)}"
        f"a{fnum(rx)} {fnum(ry)} 0 0 1 {fnum(-rx)} {fnum(ry)}"
        f"h{fnum(-(w - 2 * rx))}"
        f"a{fnum(rx)} {fnum(ry)} 0 0 1 {fnum(-rx)} {fnum(-ry)}"
        f"v{fnum(-(h - 2 * ry))}"
        f"a{fnum(rx)} {fnum(ry)} 0 0 1 {fnum(rx)} {fnum(-ry)}"
        "z"
    )
