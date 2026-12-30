# Design

## Context

See `proposal.md` for motivation.

- `CameraController` builds a `Preview` and an `ImageAnalysis` use case. The analysis use case currently uses a fixed `ResolutionStrategy` target of `Size(1920, 1440)` with `RATIO_4_3_FALLBACK_AUTO_STRATEGY` and `FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER`.
- `AppSetting<T>` defines persisted settings with encode/decode functions. `AppSetting.all` drives backup export/import and has a reflection-based test requiring every subclass to be listed.
- `CameraScreenViewModel` already injects `IAppSettingsRepository` and observes `AppSetting.TextRecognitionScript`; `CameraController` lives in `core/hardware`, which depends only on `domain`, not `core/data`.
- The Settings screen uses Orbit MVI with `SettingsViewModel`, `UiState`, and `ScreenIntent`.

## Goals / Non-Goals

**Goals:**

- Keep the resolution catalog (values, order, count, default) in one place.
- Persist the selected resolution as a real resolution value rather than a fragile list index.
- Update the slider label and trade-off guidance immediately as the slider moves, while avoiding a write per slider tick.
- Apply resolution changes to an active camera session without thrashing the camera.
- Reuse the existing settings backup mechanism and test conventions.

**Non-Goals:**

- Changing the preview resolution or the camera aspect ratio strategy.
- Showing the actual camera stream size negotiated by CameraX on a specific device.
- Changing ML Kit recognition behavior or adding device-specific presets.
- Adding a migration for pre-existing installs (there is no stored value yet).

## Decisions

### Preset catalog in `domain`

Add a pure-JVM `AnalysisResolution(width: Int, height: Int)` value type and a single `AnalysisResolutionPresets` catalog in `domain`, avoiding `android.util.Size` so the model stays Android-free. The catalog exposes an ordered `options` list and a `default` value. Initial ten 4:3 presets, low to high:

`640x480`, `800x600`, `1024x768`, `1280x960`, `1920x1440` (default, fifth option), `2304x1728`, `2560x1920`, `3072x2304`, `3456x2592`, `4032x3024`.

Tuning after device testing means editing this list; the slider and camera consume the list rather than hard-coded counts or dimensions.

### Persist dimensions, not the slider index

Add `AppSetting.AnalysisResolution` with key `analysis_resolution`, defaulting to the catalog default. Encode as `"<width>x<height>"`; decode accepts only values present in the catalog and otherwise returns `null` so the repository falls back to the default. This avoids silently remapping a user's saved index when options are reordered, removed, or added. Add it to `AppSetting.all`, which automatically includes it in export/import and the `AppSettingTest` coverage.

### Settings state, debounce, and flush

`UiState` holds the selected `AnalysisResolution`. The slider maps between option index and resolution using the catalog. On each slider move, `SettingsViewModel` updates state immediately so the dimensions and guidance stay live, and submits the selection to a debounced persistence pipeline. `onValueChangeFinished` triggers an immediate flush of the latest selection so leaving the screen right after a drag does not lose the final value. Rapid movement therefore produces one write of the settled value rather than one write per tick.

### Trade-off guidance

Derive guidance from the selected index relative to `options.size`, not from fixed pixel thresholds, so it remains correct if the option count changes. Split the range into low, balanced, and high bands (e.g. thirds) with string resources explaining faster/less accurate, balanced, and slower/more accurate. Display the current dimensions alongside the guidance and expose the combined state through slider semantics for accessibility.

### Camera resolution flow and rebinding

Extend `ICameraController.bindToCamera` to accept the analysis resolution as a `Flow<AnalysisResolution>`. `CameraScreenViewModel` passes `appSettingsRepository.observe(AppSetting.AnalysisResolution)`, which keeps the repository dependency out of `core/hardware`.

Inside `CameraController`:

- Build the analysis `ResolutionSelector` from the supplied resolution, preserving the current 4:3 aspect ratio and closest-higher-then-lower fallback.
- Apply the initial resolution immediately when binding.
- For later emissions, debounce/coalesce changes and serialize rebinds so only the latest selected resolution causes a rebind. Reuse the `Preview` use case where possible, recreate the `ImageAnalysis` use case, unbind the old session config, bind the new session, and restore zoom/torch state as the existing bind path does.
- Cancel the resolution collector on unbind/cancellation and clean up the analyzer exactly as before.

Alternative considered: have `CameraController` depend on `IAppSettingsRepository` directly. Rejected because it would make `core/hardware` depend on `core/data` and invert the current layering.

Alternative considered: store the slider index. Rejected because editing the preset list during device testing would move users to a different resolution or out of range.

## Risks / Trade-offs

- [CameraX may not offer the exact requested size] → Keep `FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER`; users choose a target, and device testing validates the chosen presets.
- [High presets increase ML Kit latency and memory use] → Keep the current preset as default and show trade-off guidance; values remain easy to tune in one catalog.
- [Rebinding the analysis stream can briefly interrupt frames] → Debounce/coalesce changes and reuse the preview use case; verify behavior on device.
- [Editing the preset catalog invalidates an old saved resolution] → Stored values not in the catalog fall back to the default instead of choosing an unrelated index.
- [A debounced write could be lost if the screen closes immediately] → Flush on slider drag end and keep the debounce interval short.

## Migration Plan

No migration is required. With no stored key, the new setting reads as the catalog default (`1920x1440`). Old backups without the key leave the setting unchanged on import; new backups include it through `AppSetting.all`. Rollback removes the setting and restores the fixed `1920x1440` target.

## Open Questions

Exact preset values and count are provisional and will be tuned after device testing; the catalog isolates those changes from the UI and camera code without changing the specs or design.
