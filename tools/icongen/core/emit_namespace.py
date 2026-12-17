"""Emit the CMP namespace object file (`<Receiver>.kt`).

Single-variant packs get a bare `object Lucide`; multi-variant packs get a
`object Tabler { object Outline; object Filled }` so call sites read
`Tabler.Outline.Home`.
"""
from __future__ import annotations


def emit_namespace(package: str, receiver: str, variant_objects: list[str]) -> str:
    head = f"package {package}\n\n"
    if not variant_objects:
        return head + f"public object {receiver}\n"
    body = "\n".join(f"    public object {v}" for v in variant_objects)
    return head + f"public object {receiver} {{\n{body}\n}}\n"
