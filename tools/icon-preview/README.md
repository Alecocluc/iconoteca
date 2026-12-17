# Icon Preview

Tiny static QA viewer for generated icon modules.

Build the local catalog:

```powershell
python tools\icon-preview\build_catalog.py
```

Serve the preview:

```powershell
python -m http.server 8765 --directory tools\icon-preview
```

Open `http://127.0.0.1:8765/`.

The catalog is generated from `icons-*-android/src/main/res/drawable/*.xml`
and is intentionally ignored by git. Rebuild it whenever packs or generated
drawables change; the indexer reads pack/variant/license metadata directly from
each `tools/icongen/packs/*/pack.toml`.
