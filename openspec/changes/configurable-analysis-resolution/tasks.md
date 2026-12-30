# Tasks

## 1. Domain presets and setting

- [x] 1.1 Add `AnalysisResolution(width, height)` and a single `AnalysisResolutionPresets` catalog in `domain` with ten ordered 4:3 presets, `1920x1440` as the fifth/default option, and no Android dependencies; verify with a domain unit test asserting the option count, ordering, 4:3 ratio, default value, and that the default is the fifth option (`./gradlew :domain:test`)
- [x] 1.2 Add `AppSetting.AnalysisResolution` using `analysis_resolution` and `width x height` encoding, decoding only values in the preset catalog and falling back to the default for invalid/unknown values, and add it to `AppSetting.all`; verify with `AppSettingTest` updates covering default, round-trip of every preset, unknown/malformed rejection, and `AppSetting.all` reflection check (`./gradlew :domain:test`)
- [x] 1.3 Extend `DefaultAppSettingsRepositoryTest` to cover setting, exporting, importing, and invalid-value fallback for the analysis resolution setting; verify with `./gradlew :core:data:testDebugUnitTest`

## 2. Settings slider and persistence

- [x] 2.1 Add the analysis resolution selection to `UiState` and `ScreenIntent`, observe the setting in `SettingsViewModel`, update UI state immediately on slider changes, debounce persistence of rapid changes, and flush the latest value when a drag finishes; verify with `SettingsViewModelTest` cases for reading the stored resolution, immediate state update, rapid-change single write/final value, and flush-on-finish (`./gradlew :feature-settings:testDebugUnitTest`)
- [x] 2.2 Add string resources for the Analysis Resolution label, dimension format, and low/balanced/high trade-off guidance; add a position-relative guidance helper tested for any option count; verify with unit tests for low, balanced, and high bands and with `./gradlew :feature-settings:testDebugUnitTest`
- [x] 2.3 Render an Analysis Resolution slider in `SettingsScreen` with discrete stops derived from the preset catalog, live dimensions, live trade-off guidance, `onValueChangeFinished` flush intent, and accessible state description; verify the Settings screen compiles and previews render via `./gradlew :feature-settings:compileDebugKotlin :app:assembleDebug`

## 3. Camera application of resolution

- [x] 3.1 Change `ICameraController.bindToCamera` to accept a `Flow<AnalysisResolution>` and update `CameraScreenViewModel` to pass `appSettingsRepository.observe(AppSetting.AnalysisResolution)`, updating test fakes so existing camera screen tests still pass; verify with `./gradlew :feature-camerascreen:testDebugUnitTest`
- [x] 3.2 Update `CameraController` to build the analysis `ResolutionSelector` from the supplied resolution (4:3 aspect ratio, closest-higher-then-lower fallback), apply the initial value immediately, and debounce/coalesce later changes into serialized session rebinds that recreate the analysis use case, reuse the preview where possible, restore zoom/torch state, and clean up correctly on cancellation; verify with `./gradlew :core:hardware:compileDebugKotlin :feature-camerascreen:testDebugUnitTest`

## 4. Integration verification

- [x] 4.1 Run the full check suite and fix any regressions: `./gradlew testDebugUnitTest :app:lintDebug :app:assembleDebug`
- [ ] 4.2 Verify on a device that the slider updates dimensions and guidance live, the selection persists across restart, rapid slider drags do not thrash the camera/analysis stream, the default is `1920x1440`, and export/import preserves the selection
