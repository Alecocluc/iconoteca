from __future__ import annotations

import json
import re
import sys
import xml.etree.ElementTree as ET
from dataclasses import dataclass
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

try:
    import tomllib
except ModuleNotFoundError:  # pragma: no cover - Python < 3.11 fallback.
    print("Python 3.11+ is required to read pack.toml files.", file=sys.stderr)
    raise


ROOT = Path(__file__).resolve().parents[2]
PACKS_DIR = ROOT / "tools" / "icongen" / "packs"
OUT_FILE = Path(__file__).resolve().parent / "catalog.js"
ANDROID_NS = "{http://schemas.android.com/apk/res/android}"
AAPT_NS = "{http://schemas.android.com/aapt}"
SPLIT = re.compile(r"[-_ ]+")
CAMEL_BOUNDARY = re.compile(r"(?<=[a-z0-9])(?=[A-Z])")

# Intended "outline -> fill" couples for the stateful (fill-on-select) preview,
# mirroring docs/ARCHITECTURE.md#recommended-variant-pairings. Only emitted for
# packs whose both variants are actually present in the catalog.
STATEFUL_PAIRS = {
    "phosphor": ("regular", "fill"),
    "tabler": ("outline", "filled"),
    "heroicons": ("outline", "solid"),
    "bootstrap": ("outline", "fill"),
    "fluentui": ("regular", "filled"),
    "materialicons": ("outlined", "filled"),
    "materialsymbols": ("outlined", "outlined-filled"),
}


@dataclass(frozen=True)
class Variant:
    pack: str
    pack_label: str
    receiver: str
    ref: str
    license: str
    license_url: str
    id: str
    module: str
    cmp_module: str
    resource_prefix: str
    name_overrides: dict[str, str]


def pascal(name: str) -> str:
    parts = [part for part in SPLIT.split(name) if part]
    out = "".join(part[:1].upper() + part[1:] for part in parts)
    if out and out[0].isdigit():
        return f"_{out}"
    return out


def title(name: str) -> str:
    return " ".join(part[:1].upper() + part[1:] for part in SPLIT.split(name) if part)


def snake(name: str) -> str:
    return SPLIT.sub("_", name).lower()


def receiver_title(name: str) -> str:
    return CAMEL_BOUNDARY.sub(" ", name)


def attr(node: ET.Element, name: str) -> str | None:
    return node.attrib.get(f"{ANDROID_NS}{name}")


def parse_dimension(value: str | None, fallback: float) -> float:
    if not value:
        return fallback
    number = re.match(r"-?\d+(?:\.\d+)?", value)
    return float(number.group(0)) if number else fallback


def parse_alpha(value: str | None) -> float:
    if value is None:
        return 1.0
    try:
        return max(0.0, min(float(value), 1.0))
    except ValueError:
        return 1.0


def color_and_alpha(value: str | None) -> tuple[str | None, float]:
    if not value:
        return None, 1.0
    if not value.startswith("#"):
        return value, 1.0

    raw = value[1:]
    if len(raw) == 8:
        alpha = int(raw[:2], 16) / 255
        return f"#{raw[2:]}", alpha
    if len(raw) == 6:
        return value, 1.0
    if len(raw) == 4:
        alpha = int(raw[0] * 2, 16) / 255
        return f"#{raw[1] * 2}{raw[2] * 2}{raw[3] * 2}", alpha
    if len(raw) == 3:
        return f"#{raw[0] * 2}{raw[1] * 2}{raw[2] * 2}", 1.0
    return value, 1.0


def vector_gradient(path: ET.Element, paint_name: str) -> dict[str, Any] | None:
    attr_name = f"android:{paint_name}"
    holder = next(
        (
            child
            for child in path
            if child.tag == f"{AAPT_NS}attr" and child.attrib.get("name") == attr_name
        ),
        None,
    )
    if holder is None:
        return None

    gradient = next((child for child in holder if child.tag == "gradient"), None)
    if gradient is None:
        return None

    gradient_type = attr(gradient, "type") or "linear"
    out: dict[str, Any] = {
        "type": gradient_type,
        "spreadMethod": {
            "clamp": "pad",
            "repeat": "repeat",
            "mirror": "reflect",
        }.get(attr(gradient, "tileMode") or "clamp", "pad"),
        "stops": [],
    }
    if gradient_type == "radial":
        out.update(
            {
                "cx": parse_dimension(attr(gradient, "centerX"), 0.0),
                "cy": parse_dimension(attr(gradient, "centerY"), 0.0),
                "r": parse_dimension(attr(gradient, "gradientRadius"), 0.0),
            }
        )
    else:
        out.update(
            {
                "x1": parse_dimension(attr(gradient, "startX"), 0.0),
                "y1": parse_dimension(attr(gradient, "startY"), 0.0),
                "x2": parse_dimension(attr(gradient, "endX"), 0.0),
                "y2": parse_dimension(attr(gradient, "endY"), 0.0),
            }
        )

    for item in gradient:
        if item.tag != "item":
            continue
        color, alpha = color_and_alpha(attr(item, "color"))
        if not color:
            continue
        stop: dict[str, Any] = {
            "offset": parse_dimension(attr(item, "offset"), 0.0),
            "color": color,
        }
        if alpha < 0.999:
            stop["opacity"] = round(alpha, 4)
        out["stops"].append(stop)

    return out if out["stops"] else None


def svg_path(path: ET.Element) -> dict[str, Any] | None:
    data = attr(path, "pathData")
    if not data:
        return None

    fill_gradient = vector_gradient(path, "fillColor")
    stroke_gradient = vector_gradient(path, "strokeColor")
    fill_color, fill_color_alpha = color_and_alpha(attr(path, "fillColor"))
    stroke_color, stroke_color_alpha = color_and_alpha(attr(path, "strokeColor"))
    fill_alpha = fill_color_alpha * parse_alpha(attr(path, "fillAlpha"))
    stroke_alpha = stroke_color_alpha * parse_alpha(attr(path, "strokeAlpha"))

    out: dict[str, Any] = {"d": data}
    if fill_gradient:
        out["fillGradient"] = fill_gradient
        if fill_alpha < 0.999:
            out["fillOpacity"] = round(fill_alpha, 4)
    elif fill_color:
        out["fill"] = fill_color
        if fill_alpha < 0.999:
            out["fillOpacity"] = round(fill_alpha, 4)
    else:
        out["fill"] = "none"

    fill_type = attr(path, "fillType")
    if fill_type == "evenOdd":
        out["fillRule"] = "evenodd"
        out["clipRule"] = "evenodd"

    if stroke_gradient or stroke_color:
        if stroke_gradient:
            out["strokeGradient"] = stroke_gradient
        else:
            out["stroke"] = stroke_color
        if stroke_alpha < 0.999:
            out["strokeOpacity"] = round(stroke_alpha, 4)

        stroke_width = attr(path, "strokeWidth")
        if stroke_width:
            out["strokeWidth"] = parse_dimension(stroke_width, 1.0)

        line_cap = attr(path, "strokeLineCap")
        if line_cap:
            out["strokeLinecap"] = line_cap

        line_join = attr(path, "strokeLineJoin")
        if line_join:
            out["strokeLinejoin"] = line_join

        miter_limit = attr(path, "strokeMiterLimit")
        if miter_limit:
            out["strokeMiterlimit"] = parse_dimension(miter_limit, 4.0)

    return out


def parse_vector(path: Path) -> tuple[dict[str, Any] | None, str | None]:
    try:
        root = ET.parse(path).getroot()
    except ET.ParseError as exc:
        return None, str(exc)

    if root.tag != "vector":
        return None, "Root element is not <vector>"

    viewport_width = parse_dimension(attr(root, "viewportWidth"), parse_dimension(attr(root, "width"), 24.0))
    viewport_height = parse_dimension(attr(root, "viewportHeight"), parse_dimension(attr(root, "height"), 24.0))
    paths = [item for item in (svg_path(child) for child in root.iter("path")) if item]

    # A pathless vector is a valid, intentionally blank glyph (e.g. Codicons'
    # `blank` spacer), not a failure — render it as an empty tile.
    return {
        "viewBox": f"0 0 {viewport_width:g} {viewport_height:g}",
        "paths": paths,
    }, None


def load_variants() -> list[Variant]:
    variants: list[Variant] = []
    for config_path in sorted(PACKS_DIR.glob("*/pack.toml")):
        config = tomllib.loads(config_path.read_text(encoding="utf-8"))
        pack = config["pack"]
        pack_name = pack["name"]
        receiver = pack["receiver"]
        pack_label = pack.get("display_name", receiver_title(receiver))
        source_ref = config.get("source", {}).get("ref", "")
        license_name = pack.get("license", "")
        license_url = pack.get("license_url", "")
        name_overrides = {snake(name): value for name, value in pack.get("name_overrides", {}).items()}

        for variant in config.get("variant", []):
            variant_id = variant.get("id", "")
            suffix = f"-{variant_id}" if variant_id else ""
            infix = f"{snake(variant_id)}_" if variant_id else ""
            variants.append(
                Variant(
                    pack=pack_name,
                    pack_label=pack_label,
                    receiver=receiver,
                    ref=source_ref,
                    license=license_name,
                    license_url=license_url,
                    id=variant_id,
                    module=f"icons-{pack_name}{suffix}-android",
                    cmp_module=f"icons-{pack_name}{suffix}-cmp",
                    resource_prefix=f"{pack_name}_{infix}ic_",
                    name_overrides=name_overrides,
                )
            )

    return variants


def icon_property(variant: Variant, icon_name: str) -> str:
    icon = variant.name_overrides.get(icon_name) or pascal(icon_name)
    if variant.id:
        return f"{variant.receiver}.{pascal(variant.id)}.{icon}"
    return f"{variant.receiver}.{icon}"


def collect() -> dict[str, Any]:
    variants = load_variants()
    icons: list[dict[str, Any]] = []
    failures: list[dict[str, str]] = []
    summaries: dict[str, dict[str, Any]] = {}

    for variant in variants:
        pack_summary = summaries.setdefault(
            variant.pack,
            {
                "pack": variant.pack,
                "label": variant.pack_label,
                "receiver": variant.receiver,
                "ref": variant.ref,
                "license": variant.license,
                "licenseUrl": variant.license_url,
                "total": 0,
                "variants": [],
            },
        )

        variant_summary = {
            "id": variant.id,
            "label": title(variant.id) if variant.id else "Default",
            "androidModule": variant.module,
            "cmpModule": variant.cmp_module,
            "count": 0,
            "missing": False,
        }
        pack_summary["variants"].append(variant_summary)

        drawable_dir = ROOT / variant.module / "src" / "main" / "res" / "drawable"
        if not drawable_dir.exists():
            variant_summary["missing"] = True
            failures.append(
                {
                    "pack": variant.pack,
                    "variant": variant.id,
                    "module": variant.module,
                    "file": str(drawable_dir.relative_to(ROOT)),
                    "error": "Drawable directory is missing",
                }
            )
            continue

        for xml_path in sorted(drawable_dir.glob("*.xml")):
            stem = xml_path.stem
            if not stem.startswith(variant.resource_prefix):
                failures.append(
                    {
                        "pack": variant.pack,
                        "variant": variant.id,
                        "module": variant.module,
                        "file": str(xml_path.relative_to(ROOT)),
                        "error": f"Drawable name does not start with {variant.resource_prefix}",
                    }
                )
                continue

            icon_name = stem.removeprefix(variant.resource_prefix)
            vector, error = parse_vector(xml_path)
            if error:
                failures.append(
                    {
                        "pack": variant.pack,
                        "variant": variant.id,
                        "module": variant.module,
                        "file": str(xml_path.relative_to(ROOT)),
                        "error": error,
                    }
                )
                continue

            icons.append(
                {
                    "pack": variant.pack,
                    "variant": variant.id,
                    "variantLabel": variant_summary["label"],
                    "name": icon_name,
                    "label": title(icon_name),
                    "androidModule": variant.module,
                    "cmpModule": variant.cmp_module,
                    "drawable": stem,
                    "property": icon_property(variant, icon_name),
                    "vector": vector,
                }
            )
            variant_summary["count"] += 1
            pack_summary["total"] += 1

    stateful = {}
    for pack, summary in summaries.items():
        pair = STATEFUL_PAIRS.get(pack)
        if not pair:
            continue
        labels = {variant["id"]: variant["label"] for variant in summary["variants"]}
        unselected, on_selected = pair
        if unselected in labels and on_selected in labels:
            stateful[pack] = {
                "unselected": unselected,
                "onSelected": on_selected,
                "unselectedLabel": labels[unselected],
                "onSelectedLabel": labels[on_selected],
            }

    return {
        "generatedAt": datetime.now(timezone.utc).isoformat(timespec="seconds"),
        "iconCount": len(icons),
        "failureCount": len(failures),
        "packs": sorted(summaries.values(), key=lambda item: item["pack"]),
        "statefulPairs": stateful,
        "icons": icons,
        "failures": failures,
    }


def main() -> None:
    catalog = collect()
    payload = json.dumps(catalog, separators=(",", ":"), ensure_ascii=False)
    OUT_FILE.write_text(f"window.ICON_PREVIEW_CATALOG={payload};\n", encoding="utf-8")
    print(
        f"Wrote {OUT_FILE.relative_to(ROOT)} with "
        f"{catalog['iconCount']} icons and {catalog['failureCount']} failures."
    )


if __name__ == "__main__":
    main()
