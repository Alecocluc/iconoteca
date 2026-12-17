"""Name sanitization: upstream icon names -> Kotlin identifiers / resource names.

`pascal` and `snake` are intentionally simple and total; collisions are detected
by the caller (sync) rather than silently resolved here.
"""
from __future__ import annotations

import re

_SPLIT = re.compile(r"[-_ ]+")


def pascal(name: str) -> str:
    """`a-arrow-down` -> `AArrowDown`. Leading digit gets a `_` prefix so the
    result is a valid Kotlin identifier (`1-circle` -> `_1Circle`)."""
    parts = [p for p in _SPLIT.split(name) if p]
    out = "".join(p[:1].upper() + p[1:] for p in parts)
    if out and out[0].isdigit():
        out = "_" + out
    return out


def snake(name: str) -> str:
    """`a-arrow-down` -> `a_arrow_down` for resource file names."""
    return _SPLIT.sub("_", name).lower()
