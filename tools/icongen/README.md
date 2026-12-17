# icongen

One config-driven generator for every icon pack. Replaces per-pack scripts with
declarative `packs/<pack>/pack.toml` + a shared conversion core. See
[ARCHITECTURE section 6](../../docs/ARCHITECTURE.md#6-the-icongen-generator).

## Usage

```bash
cd tools/icongen
python icongen.py list                 # configured packs + variant counts
python icongen.py sync <pack>          # dry run: fetch + report counts
python icongen.py sync <pack> --apply  # regenerate XML + KT + namespace, prune removed
python icongen.py sync --all --apply   # regenerate every pack at its pinned ref
python icongen.py update <pack>        # show latest stable upstream release (no changes)
python icongen.py update <pack> --apply# bump pack.toml ref to latest stable, then regenerate
python icongen.py update --all --apply # bump every pack to latest stable + regenerate
python icongen.py validate <pack>      # byte-compare committed output vs regenerated (CI guard)
python icongen.py validate --all       # validate every pack
```

`sync`, `update`, and `validate` take either a `<pack>` or `--all`. `sync` and
`update` are dry runs until `--apply`.

`update` keeps packs **pinned**: it resolves the latest *stable* upstream
release (highest plain-numeric tag — pre-release/CI tags like `v0.0.46-22` are
skipped; npm sources use the `latest` dist-tag), rewrites the `ref` in
`pack.toml`, and regenerates. Commit the `pack.toml` bump together with the icon
changes so `validate` stays a deterministic guard.

Requires Python 3.11+ (`tomllib`) and `git` on PATH (`npm` too, for npm-sourced
packs). Git upstream SVGs are cloned at the pinned ref into `.work/`
(git-ignored, never committed).

## How it works

`pack.toml` declares the source repo/ref, the file glob per variant, and the
default color. `sync` fetches the pinned ref, then for each SVG:

1. `core/parse.py` resolves inherited paint attributes, maps `currentColor` to
   the configured color, resolves local `<defs>`/`<use>`/`<symbol>` references,
   keeps supported clip paths, and converts `<circle>`/`<rect>`/`<line>`/
   `<polyline>`/`<polygon>`/`<ellipse>` to path data (`core/primitives.py`).
2. `core/svgpath.py` tokenizes the path `d` string (implicit repeats, `M` to
   `L`, compact arc flags). When an SVG transform or non-zero viewBox origin is
   present, paths are normalized to absolute transformed coordinates.
3. `core/emit_xml.py` writes the Android Vector Drawable; `core/emit_kt.py`
   writes the lazily-initialized Compose `ImageVector` extension property;
   `core/emit_namespace.py` writes the `<Receiver>` object (with nested variant
   objects for multi-variant packs).

Output is deterministic, so `validate` is a required CI check: regenerating must
byte-match the committed files.

Parse failures are not skipped silently. `sync` and `validate` abort and print
the pack, variant, SVG path, exception type, and reason. Unsupported SVG
features that cannot be represented in both Android VectorDrawable and Compose
ImageVector deliberately fail this way.

## SVG support

Supported: basic shapes, paths, inherited presentation attributes, solid fills
and strokes, linear/radial gradients, local `<defs>`/`<use>`/`<symbol>`, local
clip paths, SVG transforms, and non-zero `viewBox` origins.

Unsupported by design: filters, raster `<image>`, `<text>`, `foreignObject`,
external references, and focal radial gradients. Masks are accepted only when
they can be treated like local vector clip geometry.

A variant may opt into `ignore_filters = true` when filters are purely
decorative and retaining the unfiltered source geometry is an acceptable vector
fallback. This is intentionally explicit because neither generated target can
represent SVG blur/drop-shadow filters.

## Adding / updating a pack

- **Update to latest:** `update <pack> --apply` (resolves the latest stable ref,
  bumps `pack.toml`, regenerates). Or bump `ref` by hand and `sync <pack> --apply`.
  Review the diff either way.
- **New pack:** drop a `packs/<pack>/pack.toml`, run `sync <pack> --apply`.

### pack.toml schema

```toml
[pack]
name        = "lucide"          # artifact/module slug
receiver    = "Lucide"          # CMP namespace object
display_name = "Lucide"         # optional gallery/preview label
package     = "com.alecocluc.iconoteca.icons.lucide"
license     = "ISC"
license_url = "https://.../LICENSE"

[source]
kind = "git"
repo = "https://github.com/lucide-icons/lucide.git"
ref  = "v0.265.0"               # pinned

# Repositories that publish assets between releases can instead follow a
# branch while pinning its exact commit. `update` resolves the branch HEAD and
# writes the new commit to `ref`; `sync`/`validate` fetch that exact commit.
# branch = "main"
# ref    = "0123456789abcdef..."

# NPM sources are also supported:
# kind    = "npm"
# package = "@scope/icons"
# ref     = "1.2.3"

[[variant]]                     # one block per weight; id="" for single-variant packs
id            = ""              # e.g. "outline" / "filled" -> Tabler.Outline.X
glob          = "icons/*.svg"
default_color = "#000000"       # currentColor maps here
# optional: strip a repeated upstream filename suffix before naming outputs,
# e.g. `heart-thin.svg` under the `thin` variant -> `Phosphor.Thin.Heart`
name_strip_suffix = "-thin"
# optional: drop files matched by a glob (or list of globs) from this variant —
# used when a flat upstream dir mixes styles, e.g. Bootstrap's `icons/*.svg`
# contains both `alarm.svg` and `alarm-fill.svg`; the outline variant excludes
# `icons/*-fill.svg`. A list can also drop specific alias files outright.
exclude_glob = "icons/*-fill.svg"

# optional: retain source geometry while omitting SVG filter effects that
# ImageVector and VectorDrawable cannot represent
ignore_filters = true

# optional: name_overrides under [pack] for invalid/colliding identifiers
# optional: license_notice under [pack] appends an artwork/trademark notice to
# every generated LICENSE.md for the pack
```
