"""Small SVG affine-transform helpers.

The matrix convention matches SVG's ``matrix(a b c d e f)``:

    x' = a*x + c*y + e
    y' = b*x + d*y + f
"""
from __future__ import annotations

import math
import re
from dataclasses import dataclass

_TRANSFORM = re.compile(r"([A-Za-z]+)\s*\(([^)]*)\)")
_NUM = re.compile(r"[-+]?(?:\d*\.\d+|\d+\.?)(?:[eE][-+]?\d+)?")


@dataclass(frozen=True)
class Matrix:
    a: float = 1.0
    b: float = 0.0
    c: float = 0.0
    d: float = 1.0
    e: float = 0.0
    f: float = 0.0

    def __matmul__(self, other: "Matrix") -> "Matrix":
        return Matrix(
            self.a * other.a + self.c * other.b,
            self.b * other.a + self.d * other.b,
            self.a * other.c + self.c * other.d,
            self.b * other.c + self.d * other.d,
            self.a * other.e + self.c * other.f + self.e,
            self.b * other.e + self.d * other.f + self.f,
        )

    def apply(self, x: float, y: float) -> tuple[float, float]:
        return (
            self.a * x + self.c * y + self.e,
            self.b * x + self.d * y + self.f,
        )

    def apply_vector(self, x: float, y: float) -> tuple[float, float]:
        return (
            self.a * x + self.c * y,
            self.b * x + self.d * y,
        )

    def is_identity(self) -> bool:
        return (
            _near(self.a, 1.0)
            and _near(self.b, 0.0)
            and _near(self.c, 0.0)
            and _near(self.d, 1.0)
            and _near(self.e, 0.0)
            and _near(self.f, 0.0)
        )

    def stroke_scale(self) -> float:
        sx = math.hypot(self.a, self.b)
        sy = math.hypot(self.c, self.d)
        if _near(sx, 0.0) and _near(sy, 0.0):
            return 1.0
        if _near(sx, 0.0):
            return sy
        if _near(sy, 0.0):
            return sx
        return (sx + sy) / 2.0


IDENTITY = Matrix()


def _near(a: float, b: float) -> bool:
    return abs(a - b) < 1e-9


def translate(tx: float, ty: float = 0.0) -> Matrix:
    return Matrix(1.0, 0.0, 0.0, 1.0, tx, ty)


def scale(sx: float, sy: float | None = None) -> Matrix:
    return Matrix(sx, 0.0, 0.0, sx if sy is None else sy, 0.0, 0.0)


def rotate(degrees: float, cx: float = 0.0, cy: float = 0.0) -> Matrix:
    r = math.radians(degrees)
    cos_v = math.cos(r)
    sin_v = math.sin(r)
    m = Matrix(cos_v, sin_v, -sin_v, cos_v, 0.0, 0.0)
    if cx or cy:
        return translate(cx, cy) @ m @ translate(-cx, -cy)
    return m


def skew_x(degrees: float) -> Matrix:
    return Matrix(1.0, 0.0, math.tan(math.radians(degrees)), 1.0, 0.0, 0.0)


def skew_y(degrees: float) -> Matrix:
    return Matrix(1.0, math.tan(math.radians(degrees)), 0.0, 1.0, 0.0, 0.0)


def parse_numbers(value: str | None) -> list[float]:
    if not value:
        return []
    return [float(m.group()) for m in _NUM.finditer(value)]


def parse_transform(value: str | None) -> Matrix:
    if not value:
        return IDENTITY
    out = IDENTITY
    for name, raw_args in _TRANSFORM.findall(value):
        args = parse_numbers(raw_args)
        lname = name.lower()
        if lname == "matrix" and len(args) >= 6:
            op = Matrix(args[0], args[1], args[2], args[3], args[4], args[5])
        elif lname == "translate" and args:
            op = translate(args[0], args[1] if len(args) > 1 else 0.0)
        elif lname == "scale" and args:
            op = scale(args[0], args[1] if len(args) > 1 else None)
        elif lname == "rotate" and args:
            if len(args) >= 3:
                op = rotate(args[0], args[1], args[2])
            else:
                op = rotate(args[0])
        elif lname == "skewx" and args:
            op = skew_x(args[0])
        elif lname == "skewy" and args:
            op = skew_y(args[0])
        else:
            continue
        out = out @ op
    return out


def fnum(v: float) -> str:
    s = f"{v:.4f}".rstrip("0").rstrip(".")
    if s in ("", "-0"):
        return "0"
    return s
