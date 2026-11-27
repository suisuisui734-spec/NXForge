# NXForge

**Forge Your Gaming Experience.**

NXForge is an Android-first, ARM64-oriented emulator frontend and research scaffold. It aims to provide a clean custom UI, game-library management, configurable controls, diagnostics, and a modular integration boundary for legally obtained and license-compatible emulator components.

> **Status:** Early scaffold. This repository does not currently contain a Nintendo Switch emulator core and cannot run Switch games yet.

## Project goals
- Android app foundation and custom identity
- Modular frontend/core boundary (core integration is not yet implemented)
- Local library discovery UX (planned)
- Controller configuration and touch controls (planned)
- Per-title configuration and diagnostic reporting (planned)
- Performance and graphics settings UI (planned; no guaranteed FPS gains)
- Reproducible Android builds and CI

## Build
Requires Android SDK and a compatible JDK (17).

```sh
gradle assembleDebug
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.

## Legal and safety
NXForge does not distribute games, console firmware, encryption keys, or other proprietary console materials. Users are responsible for sourcing and using materials lawfully. Any future emulator-core integration must respect its license, attribution, notices, and source-distribution requirements. No core is bundled at this stage.

## Project structure
- `app/`: Android frontend application
- `docs/`: architecture and project notes
- `core-interface/`: integration design notes only; no emulator implementation yet

## License
Frontend scaffold is licensed under GPL-3.0-or-later. See `LICENSE`. Any future third-party components may have separate licenses and notices.
