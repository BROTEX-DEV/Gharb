# PIXORA

PIXORA is an independent Android digital-art studio inspired by professional raster-art workflows.

This project lives in `/PIXORA` inside the Gharb repository. Existing Gharb files are kept untouched.

## Current foundation
- Native Android project using Kotlin and Jetpack Compose
- Dark workspace with purple accents
- Touch drawing canvas with brush size and color controls
- Basic undo and clear actions
- Initial structure for the editable `.pix` document format

## Planned
- Layer stack, masks and blend modes
- Brush engine and stylus pressure support
- Image import/export and PSD compatibility where feasible
- Versioned layered `.pix` project archive
- Animation timeline and vector tools

## Build
Open this `PIXORA` folder in Android Studio and sync Gradle. Use JDK 17 and a recent Android Gradle Plugin.

The `.pix` format is intended to preserve editable project/layer data, not just a flattened image.