#!/usr/bin/env python3
"""icongen — one config-driven generator for every icon pack.

Usage:
    python icongen.py list
    python icongen.py sync <pack> [--apply]
    python icongen.py validate <pack>

`sync` fetches the pinned upstream ref into a git-ignored work dir, regenerates
Android XML + Compose Kotlin + the namespace object, scaffolds missing module
build files, and (with --apply) prunes icons removed upstream. `validate`
byte-compares regenerated output against the committed files (CI determinism
guard). All per-pack specifics live in packs/<pack>/pack.toml.
"""
from __future__ import annotations

import argparse
import os
import re
import shutil
import stat
import subprocess
import sys
import tarfile
import tomllib
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent.parent          # repo root
PACKS_DIR = HERE / "packs"
WORK_DIR = HERE / ".work"

sys.path.insert(0, str(HERE))
from core.naming import pascal, snake                       # noqa: E402
from core.parse import UnsupportedSvgError, parse_svg       # noqa: E402
from core.emit_xml import emit_xml                          # noqa: E402
from core.emit_kt import emit_kt                            # noqa: E402
from core.emit_namespace import emit_namespace             # noqa: E402


# ----------------------------------------------------------------------------- config

def load_pack(name: str) -> dict:
    f = PACKS_DIR / name / "pack.toml"
    if not f.exists():
        sys.exit(f"no such pack: {name} (expected {f})")
    with f.open("rb") as fh:
        return tomllib.load(fh)


def all_packs() -> list[str]:
    return sorted(p.name for p in PACKS_DIR.iterdir() if (p / "pack.toml").exists())


def pkg_path(package: str) -> Path:
    return Path(*package.split("."))


# ----------------------------------------------------------------------------- source

def _rm(path: Path) -> None:
    def on_err(func, p, _exc):
        os.chmod(p, stat.S_IWRITE)
        func(p)
    if path.exists():
        shutil.rmtree(path, onexc=on_err)


def ensure_source(cfg: dict) -> Path:
    src, name, ref = cfg["source"], cfg["pack"]["name"], cfg["source"]["ref"]
    kind = src.get("kind", "git")
    dest = WORK_DIR / name
    marker = dest / ".icongen-ref"
    marker_value = f"{kind}:{ref}"
    if marker.exists():
        old_marker = marker.read_text().strip()
        if old_marker in (marker_value, ref):
            return dest
    _rm(dest)
    dest.parent.mkdir(parents=True, exist_ok=True)
    if kind == "git":
        print(f"  cloning {src['repo']} @ {ref} ...")
        if src.get("branch"):
            # `git clone --branch` only accepts branch/tag names. Some icon
            # projects publish raw assets between package releases, so allow a
            # pack to pin an exact commit while declaring the branch followed
            # by `update`.
            subprocess.run(
                ["git", "init", "--quiet", str(dest)],
                check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
            )
            subprocess.run(
                ["git", "-C", str(dest), "remote", "add", "origin", src["repo"]],
                check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
            )
            subprocess.run(
                ["git", "-C", str(dest), "fetch", "--depth", "1", "origin", ref],
                check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
            )
            subprocess.run(
                ["git", "-C", str(dest), "checkout", "--quiet", "--detach", "FETCH_HEAD"],
                check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
            )
        else:
            subprocess.run(
                ["git", "clone", "--depth", "1", "--branch", ref, "--single-branch",
                 src["repo"], str(dest)],
                check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
            )
    elif kind == "npm":
        package = src.get("package") or src.get("repo")
        if not package:
            sys.exit(f"  npm source for {name} needs source.package")
        _fetch_npm(package, ref, dest)
    else:
        sys.exit(f"  unsupported source kind {kind!r} for {name}")
    marker.write_text(marker_value)
    return dest


def _safe_extract(tar: tarfile.TarFile, dest: Path) -> None:
    base = dest.resolve()
    for member in tar.getmembers():
        target = (dest / member.name).resolve()
        if base not in (target, *target.parents):
            raise RuntimeError(f"unsafe tar member: {member.name}")
    tar.extractall(dest)


def _fetch_npm(package: str, ref: str, dest: Path) -> None:
    spec = package if ref in ("", "latest") else f"{package}@{ref}"
    tmp = dest.parent / f".{dest.name}-npm"
    _rm(tmp)
    tmp.mkdir(parents=True, exist_ok=True)
    print(f"  packing npm {spec} ...")
    # Resolve the executable so Windows finds `npm.cmd` (CreateProcess won't
    # locate it from a bare "npm" the way a shell does).
    npm = shutil.which("npm")
    if npm is None:
        sys.exit("  npm source requested, but npm is not on PATH")
    result = subprocess.run(
        [npm, "pack", spec, "--silent", "--pack-destination", str(tmp)],
        check=True, text=True, capture_output=True,
    )
    tarballs = [tmp / line.strip() for line in result.stdout.splitlines() if line.strip()]
    tarball = next((p for p in tarballs if p.exists()), None)
    if tarball is None:
        found = sorted(tmp.glob("*.tgz"))
        tarball = found[0] if found else None
    if tarball is None:
        sys.exit(f"  npm pack produced no tarball for {spec}")
    extract_dir = tmp / "extract"
    extract_dir.mkdir(parents=True, exist_ok=True)
    with tarfile.open(tarball, "r:gz") as tf:
        _safe_extract(tf, extract_dir)
    package_root = extract_dir / "package"
    if not package_root.exists():
        dirs = [p for p in extract_dir.iterdir() if p.is_dir()]
        package_root = dirs[0] if len(dirs) == 1 else extract_dir
    shutil.copytree(package_root, dest)
    _rm(tmp)


# ----------------------------------------------------------------------------- latest version

# A "stable" tag is purely numeric/dotted (optionally `v`-prefixed): `v1.13.1`,
# `0.0.45`. Pre-release / CI tags like Codicons' `v0.0.46-22` are skipped.
_STABLE_TAG = re.compile(r"^v?\d+(?:\.\d+)*$")


def _version_key(tag: str) -> tuple[int, ...]:
    return tuple(int(part) for part in tag.lstrip("vV").split("."))


def _latest_git_tag(repo: str) -> str:
    out = subprocess.run(
        ["git", "ls-remote", "--tags", "--refs", repo],
        check=True, text=True, capture_output=True,
    ).stdout
    tags = [line.rsplit("refs/tags/", 1)[1].strip()
            for line in out.splitlines() if "refs/tags/" in line]
    stable = [t for t in tags if _STABLE_TAG.match(t)]
    if not stable:
        sys.exit(f"  no stable tags found at {repo}")
    return max(stable, key=_version_key)


def _latest_git_commit(repo: str, branch: str) -> str:
    out = subprocess.run(
        ["git", "ls-remote", repo, f"refs/heads/{branch}"],
        check=True, text=True, capture_output=True,
    ).stdout.strip()
    if not out:
        sys.exit(f"  branch {branch!r} not found at {repo}")
    return out.split()[0]


def _latest_npm_version(package: str) -> str:
    npm = shutil.which("npm")
    if npm is None:
        sys.exit("  npm not on PATH")
    out = subprocess.run(
        [npm, "view", package, "version"],
        check=True, text=True, capture_output=True,
    ).stdout.strip()
    if not out:
        sys.exit(f"  npm view returned no version for {package}")
    return out


def resolve_latest(src: dict) -> str:
    """Latest stable upstream version string, in the exact form usable as a ref."""
    kind = src.get("kind", "git")
    if kind == "git":
        if branch := src.get("branch"):
            return _latest_git_commit(src["repo"], branch)
        return _latest_git_tag(src["repo"])
    if kind == "npm":
        package = src.get("package") or src.get("repo")
        return _latest_npm_version(package)
    sys.exit(f"  cannot resolve latest for source kind {kind!r}")


def set_pack_ref(name: str, new_ref: str) -> None:
    """Rewrite the single `ref = "..."` line in a pack.toml, preserving layout."""
    f = PACKS_DIR / name / "pack.toml"
    text = f.read_text(encoding="utf-8")
    new_text, n = re.subn(
        r'(?m)^(\s*ref\s*=\s*)["\'][^"\']*["\']',
        lambda m: f'{m.group(1)}"{new_ref}"', text, count=1)
    if n != 1:
        sys.exit(f"  could not rewrite ref in {f} (matched {n} times)")
    f.write_text(new_text, encoding="utf-8", newline="\n")


# ----------------------------------------------------------------------------- layout

def cmp_module(pack: str, variant: str) -> str:
    return f"icons-{pack}-{variant}-cmp" if variant else f"icons-{pack}-cmp"


def android_module(pack: str, variant: str) -> str:
    return f"icons-{pack}-{variant}-android" if variant else f"icons-{pack}-android"


def base_cmp_module(pack: str) -> str:
    return f"icons-{pack}-cmp"


def receiver_for(receiver: str, variant: str) -> str:
    return f"{receiver}.{pascal(variant)}" if variant else receiver


def resource_name(pack: str, variant: str, name: str) -> str:
    # Variant ids may contain hyphens for readable module/object names (for
    # example `outlined-filled`), but Android file resources only permit
    # lowercase ASCII letters, digits, and underscores.
    base = f"{pack}_{snake(variant)}_ic_" if variant else f"{pack}_ic_"
    return base + snake(name)


def icon_name(svg: Path, variant_cfg: dict) -> str:
    name = svg.stem
    suffix = variant_cfg.get("name_strip_suffix")
    if suffix and name.endswith(suffix):
        name = name[: -len(suffix)]
    return name


# ----------------------------------------------------------------------------- generate

def build_file(plugin: str, base_dep: str | None = None) -> str:
    if base_dep is None:
        return f'plugins {{\n    id("{plugin}")\n}}\n'
    return (
        f'plugins {{\n    id("{plugin}")\n}}\n\n'
        f"kotlin {{\n    sourceSets {{\n"
        f"        commonMain.dependencies {{\n"
        f'            api(project(":{base_dep}"))\n'
        f"        }}\n    }}\n}}\n"
    )


def license_md(cfg: dict) -> str:
    p = cfg["pack"]
    text = (
        f"# {p['receiver']} icons\n\n"
        f"Icon artwork is licensed under **{p['license']}** by its upstream authors.\n\n"
        f"Source: {cfg['source']['repo']} (ref `{cfg['source']['ref']}`)\n\n"
        f"License: {p['license_url']}\n"
    )
    if notice := p.get("license_notice"):
        text += f"\n{notice.strip()}\n"
    return text


def generate(cfg: dict) -> tuple[dict[Path, str], set[Path]]:
    """Return (files: {abs_path: content}, managed_dirs) for the whole pack."""
    pack = cfg["pack"]["name"]
    receiver = cfg["pack"]["receiver"]
    package = cfg["pack"]["package"]
    overrides = cfg["pack"].get("name_overrides", {})
    variants = cfg["variant"]
    multi = len(variants) > 1 or (variants and variants[0]["id"])

    repo = ensure_source(cfg)
    files: dict[Path, str] = {}
    managed: set[Path] = set()
    variant_objects: list[str] = []

    for v in variants:
        vid = v["id"]
        if vid:
            variant_objects.append(pascal(vid))
        recv = receiver_for(receiver, vid)
        cmp_dir = ROOT / cmp_module(pack, vid)
        and_dir = ROOT / android_module(pack, vid)
        kt_dir = cmp_dir / "src" / "commonMain" / "kotlin" / pkg_path(package)
        draw_dir = and_dir / "src" / "main" / "res" / "drawable"
        managed.add(kt_dir)
        managed.add(draw_dir)

        # module scaffolding
        base_dep = base_cmp_module(pack) if vid else None
        files[cmp_dir / "build.gradle.kts"] = build_file("icons.cmp", base_dep)
        files[and_dir / "build.gradle.kts"] = build_file("icons.android")
        files[cmp_dir / "LICENSE.md"] = license_md(cfg)
        files[and_dir / "LICENSE.md"] = license_md(cfg)

        svgs = sorted(repo.glob(v["glob"]), key=lambda p: p.stem)
        exclude = v.get("exclude_glob")
        if exclude:
            globs = [exclude] if isinstance(exclude, str) else exclude
            excluded = {p for g in globs for p in repo.glob(g)}
            svgs = [s for s in svgs if s not in excluded]
        if not svgs:
            sys.exit(f"  no SVGs matched {v['glob']!r} for {pack}/{vid or '(single)'}")

        # Collisions are detected case-insensitively: output filenames must be
        # unique on case-insensitive filesystems (Windows/macOS checkouts), and
        # path keys in `files` compare case-insensitively there too — so a
        # case-only clash would otherwise silently drop an icon on those hosts.
        seen: dict[str, tuple[str, str]] = {}   # casefolded prop -> (prop, name)
        for svg in svgs:
            name = icon_name(svg, v)
            prop = overrides.get(name) or pascal(name)
            key = prop.casefold()
            if key in seen and seen[key][1] != name:
                prev_prop, prev_name = seen[key]
                sys.exit(f"  name collision: {name!r} ({prop}) and "
                         f"{prev_name!r} ({prev_prop}) in {pack}/{vid or '(single)'}")
            seen[key] = (prop, name)
            try:
                icon = parse_svg(
                    svg.read_text(encoding="utf-8"),
                    v["default_color"],
                    ignore_filters=v.get("ignore_filters", False),
                )
            except UnsupportedSvgError as e:
                rel = svg.relative_to(repo)
                sys.exit(f"  unsupported SVG {pack}/{vid or '(single)'} {rel}: {e}")
            except Exception as e:
                rel = svg.relative_to(repo)
                sys.exit(
                    f"  failed to parse SVG {pack}/{vid or '(single)'} {rel}: "
                    f"{type(e).__name__}: {e}"
                )
            files[kt_dir / f"{prop}.kt"] = emit_kt(
                icon, package=package, receiver=recv, prop=prop)
            files[draw_dir / f"{resource_name(pack, vid, name)}.xml"] = emit_xml(icon)

    # namespace object lives in the (base) cmp module
    base_dir = ROOT / base_cmp_module(pack)
    ns_dir = base_dir / "src" / "commonMain" / "kotlin" / pkg_path(package)
    files[ns_dir / f"{receiver}.kt"] = emit_namespace(package, receiver, variant_objects)
    if multi:
        managed.add(ns_dir)
        files[base_dir / "build.gradle.kts"] = build_file("icons.cmp")
        files[base_dir / "LICENSE.md"] = license_md(cfg)

    return files, managed


# ----------------------------------------------------------------------------- commands

def cmd_list(_args) -> None:
    for name in all_packs():
        cfg = load_pack(name)
        vs = cfg["variant"]
        ids = [v["id"] or "(single)" for v in vs]
        print(f"{name:14} ref={cfg['source']['ref']:10} variants={len(vs)}  [{', '.join(ids)}]")


def _summary(files: dict[Path, str]) -> str:
    kt = sum(1 for p in files if p.suffix == ".kt")
    xml = sum(1 for p in files if p.suffix == ".xml")
    return f"{kt} Kotlin, {xml} XML, {len(files)} files total"


def _targets(args) -> list[str]:
    """Resolve the pack(s) a command runs on from `<pack>` or `--all`."""
    if args.all:
        if args.pack:
            sys.exit("  pass a pack name or --all, not both")
        return all_packs()
    if not args.pack:
        sys.exit("  pass a pack name or --all")
    return [args.pack]


def _apply(files: dict[Path, str], managed: set[Path]) -> int:
    """Prune stale files, write the generated set, return the prune count."""
    pruned = 0
    for d in managed:
        if d.exists():
            for existing in d.iterdir():
                if existing.is_file() and existing not in files:
                    existing.unlink()
                    pruned += 1
    for path, content in files.items():
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8", newline="\n")
    return pruned


def cmd_sync(args) -> None:
    for name in _targets(args):
        cfg = load_pack(name)
        print(f"sync {name} @ {cfg['source']['ref']}")
        files, managed = generate(cfg)
        print(f"  generated: {_summary(files)}")
        if not args.apply:
            print("  (dry run — pass --apply to write)")
            continue
        pruned = _apply(files, managed)
        print(f"  wrote {len(files)} files, pruned {pruned} stale")


def cmd_update(args) -> None:
    for name in _targets(args):
        src = load_pack(name)["source"]
        current = src["ref"]
        latest = resolve_latest(src)
        if latest == current:
            print(f"update {name}: already at {current} (latest stable)")
            continue
        print(f"update {name}: {current} -> {latest}")
        if not args.apply:
            print("  (check only — pass --apply to bump ref + regenerate)")
            continue
        set_pack_ref(name, latest)
        files, managed = generate(load_pack(name))   # reloads with the new ref
        pruned = _apply(files, managed)
        print(f"  bumped ref, regenerated: {_summary(files)}, pruned {pruned} stale")


def _validate_one(name: str) -> bool:
    cfg = load_pack(name)
    files, managed = generate(cfg)
    mismatched, missing = [], []
    for path, content in files.items():
        if not path.exists():
            missing.append(path)
        elif path.read_text(encoding="utf-8") != content:
            mismatched.append(path)
    extra = []
    for d in managed:
        if d.exists():
            for existing in d.iterdir():
                if existing.is_file() and existing not in files:
                    extra.append(existing)
    ok = not (mismatched or missing or extra)
    print(f"validate {name}: {'OK' if ok else 'FAILED'} ({_summary(files)})")
    for label, items in (("missing", missing), ("mismatched", mismatched), ("extra", extra)):
        for p in items[:10]:
            print(f"  {label}: {p.relative_to(ROOT)}")
        if len(items) > 10:
            print(f"  ... and {len(items) - 10} more {label}")
    return ok


def cmd_validate(args) -> None:
    results = [_validate_one(name) for name in _targets(args)]
    sys.exit(0 if all(results) else 1)


def main() -> None:
    ap = argparse.ArgumentParser(prog="icongen")
    sub = ap.add_subparsers(dest="cmd", required=True)
    sub.add_parser("list").set_defaults(func=cmd_list)
    for cmd, func in (("sync", cmd_sync), ("update", cmd_update), ("validate", cmd_validate)):
        p = sub.add_parser(cmd)
        p.add_argument("pack", nargs="?")
        p.add_argument("--all", action="store_true", help="run on every configured pack")
        if cmd in ("sync", "update"):
            p.add_argument("--apply", action="store_true", help="write changes (default: dry run)")
        p.set_defaults(func=func)
    args = ap.parse_args()
    args.func(args)


if __name__ == "__main__":
    main()
