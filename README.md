# Iconoteca

> A large, multi-platform **icon library for Jetpack Compose and Compose Multiplatform** — many popular icon packs shipped as both Android Vector Drawables and Compose `ImageVector`s, all from one deterministic generator.

*Iconoteca* (from the same root as *library* / *biblioteca*) means "a curated archive of icons" — which is exactly what this is: every pack pinned to an exact upstream release, generated deterministically, and committed to the repo.

Every icon is committed and exposed as a lazily-initialized, tree-shakeable property, so R8 / dead-code elimination keeps only the icons you actually use. Packs are added and updated through a single config-driven generator (`icongen`), and per-module build boilerplate is handled by convention plugins — adding a pack is one `pack.toml` and one command.

- **Group:** `com.alecocluc.iconoteca`
- **Version:** `0.1.0`
- **Repo:** [github.com/alecocluc/iconoteca](https://github.com/alecocluc/iconoteca)

---

## Status

Thirteen packs are generated and committed, in 82 Gradle modules. Two more packs, stateful icons and a searchable gallery are planned.

**Not on Maven Central yet.** Until the first release, build the modules you need from source (see [Installation](#installation)).

### Available now

| Pack | Version | Variants | License |
|---|---|---|---|
| Bootstrap | v1.13.1 | outline, fill | MIT |
| Codicons | v0.0.45 | — | CC BY 4.0 |
| Feather | v4.29.2 | — | MIT |
| Fluent UI System Icons | 1.1.333 | filled, regular, light, color | MIT |
| Font Awesome | v7.3.0 | solid, regular, brands | CC BY 4.0 (icons) |
| Heroicons | v2.2.0 | outline, solid, mini, micro | MIT |
| Lucide | 1.21.0 | — | ISC |
| Material Icons | v0.14.15 | filled, outlined, rounded, sharp, twotone | Apache-2.0 |
| Material Symbols | 0.45.8 | outlined, rounded, sharp (+ filled of each) | Apache-2.0 |
| Phosphor | v2.0.8 | thin, light, regular, bold, fill, duotone | MIT |
| Radix | `112af91` | — | MIT |
| Simple Icons | 16.26.0 | — (brand logos) | CC0-1.0 |
| Tabler | v3.44.0 | outline, filled | MIT |

Versions are the pinned upstream ref in each `pack.toml`. Font Awesome, Material
Icons, Fluent UI, Material Symbols, and Simple Icons are pulled from their npm
packages, so their versions are npm package versions. Font Awesome ships the
three **Free** styles only. Radix is pinned to an exact upstream commit because
its current raw SVG assets are newer than its published npm bundle.

Fluent UI keeps the upstream size suffix in each icon name (for example,
`FluentIcons.Regular.AccessTime24`). Ten Color calendar assets use decorative
SVG drop shadows that neither target supports; their generated vectors retain
all source geometry and color/gradient paint while omitting only that shadow.

Bootstrap ships from one flat upstream set, not separate folders: `outline`
is every icon without a `-fill` companion, `fill` is the `-fill` subset (with
the suffix stripped).

### Planned

| Pack | Variants | License |
|---|---|---|
| Iconoir | — | MIT |
| Remix Icon | line, fill | Apache-2.0 |

Each pack carries its upstream license, shipped as `LICENSE.md` inside the pack's module(s) — see [License & attribution](#license--attribution).

---

## Android vs Compose Multiplatform

Every pack ships in **two flavors**, because the packs are large (Tabler alone is ~6k icons across its variants):

- **Android** (`icons-<pack>[-<variant>]-android`) — bundles icons as Android Vector Drawable XML, used through `R.drawable`. R8 strips unused drawables, and Android Studio shows XML previews in autocomplete.
- **Compose Multiplatform** (`icons-<pack>[-<variant>]-cmp`) — adds icons as Compose `ImageVector` extension properties (e.g. `Lucide.Activity`). Works on Android, JVM, iOS, JS and WASM. Each icon is a lazily-initialized property, so R8/dead-code elimination keeps only what you use.

Pick whichever matches your project; both are published from the same generated source.

---

## Installation

The artifacts are not published yet. Clone the repo and publish the modules you need to your local Maven repository:

```bash
./gradlew :icons-lucide-cmp:publishToMavenLocal
```

Then add `mavenLocal()` to your repositories and the dependency for the pack/variant.

### Lucide (single variant)

**Android**
```kotlin
dependencies {
    implementation("com.alecocluc.iconoteca:icons-lucide-android:0.1.0")
}
```

**Compose Multiplatform**
```kotlin
dependencies {
    implementation("com.alecocluc.iconoteca:icons-lucide-cmp:0.1.0")
}
```

### A pack with variants (Phosphor)

```kotlin
dependencies {
    // pick only the weights you use
    implementation("com.alecocluc.iconoteca:icons-phosphor-regular-cmp:0.1.0")
    implementation("com.alecocluc.iconoteca:icons-phosphor-fill-cmp:0.1.0")
}
```

Artifact ids follow `icons-<pack>[-<variant>]-<flavor>`, e.g. `icons-heroicons-solid-android`, `icons-tabler-outline-cmp`.

---

## Usage

### Android

```kotlin
Icon(
    painter = painterResource(R.drawable.lucide_ic_activity),
    contentDescription = null,
)
```

Drawable names follow `<pack>_ic_<name>` (e.g. `tabler_outline_ic_home`, `phosphor_fill_ic_heart`).

### Compose Multiplatform

```kotlin
// single-variant pack
Icon(Lucide.Activity, contentDescription = null)

// multi-variant pack — variant is a nested object
Icon(Heroicons.Solid.Star, contentDescription = null)
Icon(Phosphor.Bold.Heart, contentDescription = null)
Icon(Tabler.Filled.Home, contentDescription = null)
Icon(MaterialIcons.Rounded.Home, contentDescription = null)
Icon(MaterialSymbols.Outlined.Home, contentDescription = null)
Icon(MaterialSymbols.OutlinedFilled.Home, contentDescription = null)
Icon(FontAwesome.Brands.Github, contentDescription = null)
Icon(Bootstrap.Fill.Alarm, contentDescription = null)
Icon(FluentIcons.Regular.Home24, contentDescription = null)

// single-variant pack
Icon(Codicons.Account, contentDescription = null)
Icon(Radix.Home, contentDescription = null)
Icon(SimpleIcons.Github, contentDescription = null)
```

### Planned: stateful icons (fill on select)

A composable that crossfades between two variants of an icon, for selected tabs, favorites and toggles. It is designed but not built: see [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md#stateful-crossfade-icons).

---

## Browse & search

- The planned **gallery** app (Android / desktop / web / iOS) will let you search across every pack and variant, preview stateful icons, and copy the import + usage snippet.
- For local QA, `tools/icon-preview` is a tiny static viewer that renders the generated drawables straight from the repo — see [tools/icon-preview/README.md](tools/icon-preview/README.md).

---

## License & attribution

- **Library code** (generator and convention plugins): MIT — see [`LICENSE`](LICENSE).
- **Icon artwork**: each pack retains its **upstream license**, named in the `LICENSE.md` inside the pack's module(s). The full texts are in [`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md). Notable cases:
  - **Lucide** — ISC (portions MIT, from Feather).
  - **Simple Icons** — CC0-1.0 for the artwork, but **brand logos may be trademarked**; lawful use is the consumer's responsibility. This caveat is restated in the Simple Icons module.

You are responsible for complying with the license of whichever pack(s) you ship.

---

## Documentation

| Doc | What's in it |
|---|---|
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | Module layout, naming, KMP targets, convention plugins, the `icongen` generator, and the stateful-icon / gallery design |
| [tools/icongen/README.md](tools/icongen/README.md) | Running the generator, `pack.toml` schema, SVG support |

## Contributing

Adding or updating a pack is a single `icongen` command — no per-pack scripts. Drop a `tools/icongen/packs/<pack>/pack.toml`, run `python icongen.py sync <pack> --apply`, and review the byte-deterministic diff. The full workflow is in [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md#6-the-icongen-generator).
