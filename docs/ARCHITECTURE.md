# Architecture

How Iconoteca is structured, named, built, and generated — plus the design of two planned features: **stateful (crossfade) icons** and a **searchable gallery**.

> **Planned, not built yet:** `icons-animated-cmp`, `gallery/`, the CI jobs and the Maven Central release. The sections about them describe the design.

Identity is fixed: Maven group and base package are `com.alecocluc.iconoteca`, the repo is `github.com/alecocluc/iconoteca`.

---

## 1. Goals & non-goals

**Goals**
- Per-icon, lazily-initialized `ImageVector` properties (CMP) + Vector Drawable XML (Android), both **committed** to the repo and tree-shakeable.
- One config-driven generator (`icongen`) for every pack — no per-pack scripts.
- No per-module build boilerplate (convention plugins).
- **Stateful (crossfade) icons** and a **searchable gallery**.

**Non-goals (for v1)**
- No build-time or runtime icon generation — storage stays "commit generated files".
- No path-morphing animation (crossfade only — see [Stateful crossfade icons](#stateful-crossfade-icons)).

Why commit generated files: it keeps the repo trivially buildable and IDE-browsable, gives per-icon R8 tree-shaking with zero build-time tooling, and makes every change a reviewable diff. The cost — large diffs on a pack update — is contained by the determinism guard (§6.3).

---

## 2. Repository layout

```
iconoteca/
├─ settings.gradle.kts            # auto-includes every icons-* module; CI reads this for the publish matrix
├─ gradle.properties             # icons.group + icons.version (single source of truth)
├─ gradle/
│  └─ libs.versions.toml          # version catalog (Kotlin, Compose, AGP, plugin versions)
├─ build-logic/                   # convention plugins (see §5)
│  ├─ build.gradle.kts
│  └─ src/main/kotlin/
│     ├─ icons.cmp.gradle.kts
│     ├─ icons.android.gradle.kts
│     └─ icons.publish.gradle.kts
├─ icons-animated-cmp/            # (planned) the ONLY hand-written library module (stateful icons)
├─ gallery/                       # (planned) KMP demo app with search
├─ tools/
│  ├─ icongen/                    # the unified generator (Python) — see §6
│  │  ├─ core/                    # SVG -> pathData -> XML/KT
│  │  ├─ icongen.py               # CLI entrypoint
│  │  └─ packs/<pack>/pack.toml   # one declarative config per pack
│  └─ icon-preview/               # static QA viewer for generated drawables
├─ icons-lucide-android/          # generated: res/drawable/*.xml
├─ icons-lucide-cmp/              # generated: commonMain/.../*.kt
├─ icons-phosphor-<variant>-android/
├─ icons-phosphor-<variant>-cmp/
├─ ...                            # one module pair per pack/variant
└─ docs/
```

Generated icon modules contain **only** generated content plus a one-line `build.gradle.kts` that applies a convention plugin (§5). The pack's source SVGs are **not** committed; they are fetched on demand by `icongen` into a git-ignored work dir.

---

## 3. Module & naming conventions

| Thing | Convention | Example |
|---|---|---|
| Artifact id | `icons-<pack>[-<variant>]-<flavor>` | `icons-phosphor-duotone-cmp` |
| Maven group | `com.alecocluc.iconoteca` | — |
| Kotlin package | `com.alecocluc.iconoteca.icons.<pack>` | `…icons.lucide` |
| Android namespace | same as Kotlin package | `…icons.lucide` |
| Drawable resource | `<pack>_ic_<snake_name>.xml` | `lucide_ic_a_arrow_down.xml` |
| CMP namespace object | `Pascal(pack)` | `Lucide`, `Heroicons` |
| CMP icon property | `Receiver.Pascal(name)` | `Lucide.AArrowDown` |
| CMP variant nesting | nested object inside pack object | `Phosphor.Bold.Heart` |

**Name sanitization:**
- `pascal(name)` — split on `-`/`_`, capitalize each part, join. Leading digits are prefixed to keep a valid Kotlin identifier (e.g. `1-circle` → `_1Circle`).
- `snake(name)` — replace `-` with `_` for resource file names.

### Variant → module mapping

Each variant is its **own module pair** (one Android, one CMP), so consumers depend only on the weights they use and R8 keeps method count down. Within CMP, variants are exposed as nested objects under a single pack object so the call site reads naturally:

```kotlin
object Lucide                          // single-variant pack
object Phosphor { object Thin; object Light; object Regular; object Bold; object Fill; object Duotone }
object Heroicons { object Outline; object Solid; object Mini; object Micro }
object Tabler { object Outline; object Filled }
```

A small **base/aggregator module** (e.g. `icons-phosphor-cmp`) ships the empty namespace object + nested variant objects; each variant module adds its icons as extension properties on the matching nested object.

---

## 4. Platforms & toolchain

- **CMP targets:** `android` (single variant, via `com.android.kotlin.multiplatform.library`), `jvm`, `wasmJs { browser() }`, `js(IR) { browser() }`, `iosArm64`, `iosSimulatorArm64`.
- **Android (`-android`) modules:** resource-only `com.android.library` (Vector Drawable XML, no Kotlin), `minSdk` from the catalog, `compileSdk` 36.
- **Versions** (`gradle/libs.versions.toml`): Kotlin 2.4.x, Compose 1.11.x, AGP 9.3.x, Gradle 9.6.x, Vanniktech maven-publish 0.37.x, JDK 17 toolchain. AGP 9.3 requires Gradle ≥ 9.5 and JDK ≥ 17; the build runs on JDK 17–25.
- Single source of truth for the library version: `icons.version` in `gradle.properties`, read by the publish convention plugin.

---

## 5. Convention plugins (kill the boilerplate)

Without them, the same ~50 lines of KMP setup + `mavenPublishing { pom { … } }` would be copy-pasted into every icon module, and changing the POM would mean editing dozens of files. Instead, three precompiled script plugins in `build-logic/` carry it:

- **`icons.publish`** — Vanniktech config, Maven Central target, conditional signing, and the shared POM (license, SCM, developer, issue management). Reads group/version from `gradle.properties` and artifactId from the project name.
- **`icons.cmp`** — applies Compose + KMP + the AGP 9 KMP Android library plugin (`com.android.kotlin.multiplatform.library`, configured via `kotlin { android { … } }`), sets up the full target matrix and the JDK toolchain, adds `compose.foundation`, derives the Android namespace from the module path, and applies `icons.publish`.
- **`icons.android`** — applies `com.android.library` (resource-only, no Kotlin) and `icons.publish`; configures namespace/`compileSdk`/`minSdk` via the AGP 9 `com.android.build.api.dsl.LibraryExtension`.

A generated CMP icon module's entire build file becomes:

```kotlin
plugins { id("icons.cmp") }
// nothing else — artifactId, namespace, POM all derived by convention
```

`icongen` writes exactly this file when it scaffolds a new pack/variant module, so adding a pack never touches publishing config.

---

## 6. The `icongen` generator

One Python CLI replaces every per-pack script. All per-pack specifics live in declarative config rather than code; the shared conversion core turns SVG into byte-stable Android XML and Compose Kotlin.

### 6.1 Per-pack config (`tools/icongen/packs/<pack>/pack.toml`)

Everything that differs between packs is declarative:

```toml
[pack]
name        = "phosphor"
receiver    = "Phosphor"
package     = "com.alecocluc.iconoteca.icons.phosphor"
license     = "MIT"
license_url = "https://github.com/phosphor-icons/core/blob/main/LICENSE"

[source]
kind = "git"                                  # or "npm"
repo = "https://github.com/phosphor-icons/core.git"
ref  = "v2.0.8"                               # pinned

[[variant]]
id    = "regular"
glob  = "assets/regular/*.svg"
default_color = "#000000"
name_strip_suffix = ""                        # optional repeated upstream suffix

# ...one [[variant]] block per weight
```

Single-variant packs (Lucide, Feather, …) declare exactly one variant with `id = ""`. The config also carries optional `name_overrides` for upstream names that collide or are invalid identifiers.

### 6.2 CLI

```
icongen list                       # all configured packs + variant counts
icongen sync <pack>                # dry run: fetch upstream + report counts
icongen sync <pack> --apply        # regenerate XML + KT + namespace files, prune removed
icongen validate <pack>            # byte-compare regenerated output vs committed (CI guard)
```

`sync --apply` does the full job for a pack: fetch the pinned ref into the work dir, parse each SVG, emit the Android XML and CMP Kotlin, write the namespace `Pack.kt` (+ nested variant objects), delete icons removed upstream, and scaffold any missing module/build files via the convention-plugin template.

### 6.3 Determinism guard

Output must be byte-stable so PRs are reviewable and CI can verify nobody hand-edited generated code. A CI job runs `icongen validate <pack>` for every pack; a mismatch fails the build. Parse failures are never skipped silently — `sync` and `validate` abort and print the pack, variant, SVG path, and reason.

### 6.4 Update workflow (one command per pack)

```
# bump `ref` in pack.toml
icongen sync lucide --apply     # regenerate
# review diff, commit, tag -> CI publishes
```

---

## 7. Consumer API design

- **CMP:** `val Receiver.Name: ImageVector` with a private lazily-initialized backing field. Tree-shaking keeps only referenced properties. Usage: `Icon(Lucide.Activity, contentDescription = null)`.
- **Android:** Vector Drawable XML in `res/drawable`, used via `painterResource(R.drawable.<pack>_ic_<name>)`.
- **Stateful:** `icons-animated-cmp` provides `AnimatedIcon(...)` operating on any two `ImageVector`s — see below.

---

## 8. Build & release

- **Publishing:** Vanniktech → Maven Central, group `com.alecocluc.iconoteca`, conditional in-memory signing, automatic release. Centralized in the `icons.publish` convention plugin.
- **Matrix publish CI:** a setup job parses module names from `settings.gradle.kts` (excluding `gallery`), and a matrix job runs `:<module>:assemble` then `:<module>:publishAllPublicationsToMavenCentral` per module.
- **PR checks:** `icongen validate` (determinism), building a `:gallery` target, and an `icons-animated-cmp` test module.

---

## Stateful crossfade icons

*Planned, not built yet.*

The "fill on select" idea, generalized, lives in `icons-animated-cmp` — the **only hand-written library module**; everything else is generated. A single composable animates between **two** `ImageVector`s based on a boolean — e.g. an outlined heart that fills when favorited, or a tab icon that goes filled when selected.

### Why crossfade (not morphing)

Path morphing (interpolating one path's vertices into another's) only works when both variants share compatible path structure, which is **not** generally true across icon packs — outline and fill versions of the same glyph routinely have different node counts and subpaths. Crossfade (optionally with a small scale/alpha pop) works for **every** pack and every variant pair, looks good, and is trivial to reason about. Morphing is parked as a future, per-pack opt-in.

### API

```kotlin
package com.alecocluc.iconoteca.icons.animated

enum class IconTransition { Crossfade, CrossfadeScale }

@Composable
fun AnimatedIcon(
    selected: Boolean,
    unselected: ImageVector,         // shown when !selected  (e.g. outlined)
    onSelected: ImageVector,         // shown when  selected  (e.g. filled)
    contentDescription: String?,
    modifier: Modifier = Modifier,
    transition: IconTransition = IconTransition.Crossfade,
    animationSpec: AnimationSpec<Float> = tween(durationMillis = 200),
    tint: Color = LocalContentColor.current,
)
```

Behavior:
- A single `animateFloatAsState` drives progress `0f → 1f` on `selected`.
- `Crossfade` blends alpha between the two layers; `CrossfadeScale` additionally scales the incoming icon from ~0.85f for a subtle "pop".
- Both layers are tinted with `tint`; `null` tint draws the icon's own colors (for multicolor packs like Phosphor duotone or Simple Icons).
- Pure Compose `graphicsLayer` + two `Image(imageVector = …)` draws — no Android-only APIs, so it ships on all CMP targets.

### Convenience overload

```kotlin
@Composable
fun AnimatedToggleIcon(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    unselected: ImageVector,
    onSelected: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
)  // wraps AnimatedIcon in a toggleable() with role = Switch
```

### Recommended variant pairings

`AnimatedIcon` is pack-agnostic, but these pairs are the intended "outline → fill" couples:

| Pack | unselected | onSelected |
|---|---|---|
| Phosphor | `Phosphor.Regular.X` | `Phosphor.Fill.X` |
| Tabler | `Tabler.Outline.X` | `Tabler.Filled.X` |
| Heroicons | `Heroicons.Outline.X` | `Heroicons.Solid.X` |
| Bootstrap | `Bootstrap.Outline.X` | `Bootstrap.Fill.X` |
| Remix Icon *(planned)* | `RemixIcon.Line.X` | `RemixIcon.Fill.X` |
| Material Icons | `MaterialIcons.Outlined.X` | `MaterialIcons.Filled.X` |
| Material Symbols | `MaterialSymbols.Outlined.X` | `MaterialSymbols.OutlinedFilled.X` |

> Single-style packs (Lucide, Feather, Codicons, Radix, Simple Icons, Iconoir) have no native fill variant. They still work with `AnimatedIcon` if you pass any two icons, but they are not "fill-on-select" pairs out of the box.

---

## Searchable gallery

*Planned, not built yet.*

A KMP demo app (Android / desktop-JVM / web-wasm/js / iOS) that doubles as living documentation.

### Capabilities

- **Search** by icon name across all packs and variants (debounced, case/whitespace-insensitive; matches `home`, `home-2`, `homeFilled`).
- **Filter** by pack and by variant (chips).
- **Grid** of results with the icon + its identifier; lazy + windowed so large packs stay smooth.
- **Stateful preview**: a toggle row demoing `AnimatedIcon` on the selected icon's outline/fill pair.
- **Copy snippet**: tap an icon to copy the ready-to-paste import + call site, for both CMP (`Icon(Pack.Variant.Name, …)`) and Android (`R.drawable.pack_ic_name`).

### Data source

To avoid the gallery depending on every pack at once (a huge build), `icongen` emits a lightweight **catalog** per pack — a generated `List<GalleryEntry>` in each module's `*-cmp` source set under a `gallery` package. The gallery app aggregates whichever catalogs are on its classpath, so its build stays configurable (include only the packs you want to demo).

```kotlin
data class GalleryEntry(
    val pack: String,
    val variant: String?,     // null for single-variant packs
    val name: String,         // upstream name, e.g. "a-arrow-down"
    val property: String,     // call site, e.g. "Lucide.AArrowDown"
    val drawable: String,     // e.g. "lucide_ic_a_arrow_down"
    val image: ImageVector,
)
```

For quick local QA without the full gallery build, `tools/icon-preview` is a static viewer that renders the generated Android drawables straight from the repo.
