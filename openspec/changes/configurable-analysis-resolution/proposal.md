# Proposal

## Why

The camera currently feeds ML Kit analysis frames at a hard-coded `1920x1440` target resolution. Speed and accuracy trade-offs vary by device, and the right value needs device testing, so the resolution should be user-configurable and easy to tune without changing app code.

## What Changes

- Add a persisted app setting for the camera analysis image resolution, defaulting to `1920x1440`.
- Define the available resolutions as one ordered list of ten 4:3 presets spanning lower and higher resolutions, with the current default at position 5. Preset values and the number of presets live in one place so they can be adjusted after device testing.
- Add an Analysis Resolution slider to the Settings screen. It shows the selected resolution and guidance that updates as the slider moves: lower resolutions are faster but less accurate, higher resolutions are more accurate but slower. The slider adapts to the configured option count.
- Save slider changes with debouncing, and apply the selected resolution to camera image analysis. If the camera is bound when the setting changes, rebind the analysis stream with the new resolution while coalescing rapid changes.
- Include the new setting in settings backup export and import through the existing app-setting mechanism.

## Capabilities

### New Capabilities

- `analysis-resolution`: The configurable camera analysis image resolution: its presets and default, Settings slider and trade-off guidance, persistence and backup coverage, and application to camera image analysis with throttled updates.

### Modified Capabilities

None.

## Impact

- `domain`: `AppSetting` gains the analysis resolution setting; a preset catalog defines the ordered options and default.
- `feature-settings`: Settings state, intents, view model debounced saving, slider UI, and user-facing strings.
- `core/hardware`: `CameraController` builds the analysis resolution selector from the selected preset and rebinds the camera session when the setting changes.
- `feature-camerascreen`: supplies the analysis resolution setting stream to the camera controller.
- Tests: app setting encode/decode and backup behavior, settings view model, preset/selector mapping.
