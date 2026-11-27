# NXForge architecture (initial proposal)

## Layering
- **App / UI:** Android activity, navigation, library views, settings and controller overlays.
- **Domain:** library entries, per-title preferences, profiles and diagnostics models.
- **Platform:** Android storage picker, input APIs, sensors, audio, thermal status and lifecycle.
- **Core adapter:** interface boundary for a future emulator core; intentionally empty until a compatible integration is selected and reviewed.
- **Graphics configuration:** renderer options and diagnostics presentation; no driver replacement or system-level changes.

## Design principles
1. Keep UI independent from core implementation.
2. Treat core integration as a separately reviewed module.
3. Preserve upstream attribution and license obligations.
4. Do not bundle proprietary firmware, keys, games or system assets.
5. Expose user-controlled options; avoid claiming performance improvements without device tests.
6. Collect diagnostics locally by default; make any future sharing opt-in.

## Current status
Only a minimal Compose Android shell is present. No emulation, game scanning, rendering, controller mapping, save-state, audio, or shader-cache functionality is implemented yet.
