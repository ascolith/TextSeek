# Spec Delta

## Purpose

Lets users tune the camera image resolution used for text analysis, balancing recognition speed against accuracy, and applies that choice to the camera analysis stream.

## ADDED Requirements

### Requirement: Configurable resolution presets
The system SHALL define the analysis resolution choices as one ordered list of ten 4:3 presets from lowest to highest resolution, with `1920x1440` as the fifth preset and the default. The option values and count SHALL be defined in one place so the available choices can be changed without changing the slider or camera logic.

#### Scenario: Default preset is the current resolution
- **WHEN** the analysis resolution setting has never been changed
- **THEN** the selected preset is the fifth option and its dimensions are `1920x1440`

#### Scenario: Slider adapts to the preset list
- **WHEN** the number of configured presets changes
- **THEN** the Settings slider exposes one stop per configured preset without further UI changes

### Requirement: Resolution setting persistence
The system SHALL persist the selected analysis resolution as an app setting. Invalid, malformed, or unknown stored values SHALL fall back to `1920x1440`. The setting SHALL be included in settings backup export and import.

#### Scenario: Selected resolution survives a restart
- **WHEN** the user selects a preset and later relaunches the app
- **THEN** the Settings screen and camera analysis use that selected preset

#### Scenario: Unreadable stored resolution falls back to default
- **WHEN** the stored setting value is not one of the configured presets
- **THEN** the effective resolution is `1920x1440`

#### Scenario: Backup round trip preserves the resolution
- **WHEN** settings are exported and then imported into a fresh install
- **THEN** the exported analysis resolution is restored

### Requirement: Settings slider with trade-off guidance
The Settings screen SHALL present an Analysis Resolution slider for the configured presets. It SHALL show the currently selected dimensions and guidance that updates as the slider moves, explaining that higher resolution is more accurate but slower and lower resolution is faster but less accurate.

#### Scenario: Moving toward higher resolution shows accuracy guidance
- **WHEN** the user moves the slider into the upper part of the preset range
- **THEN** the displayed dimensions update to that preset and the guidance indicates higher accuracy at the cost of speed

#### Scenario: Moving toward lower resolution shows speed guidance
- **WHEN** the user moves the slider into the lower part of the preset range
- **THEN** the displayed dimensions update to that preset and the guidance indicates faster analysis with lower accuracy

#### Scenario: Guidance remains meaningful for any preset count
- **WHEN** the configured preset count is changed
- **THEN** the low, balanced, and high guidance ranges are derived from the slider position relative to the configured option count

### Requirement: Debounced slider persistence
Slider changes SHALL update the shown selection immediately, while persisting the setting SHALL be debounced so rapid movement saves only the value where the user settles.

#### Scenario: Rapid slider drag saves the final value only
- **WHEN** the user moves the slider across several presets faster than the debounce interval
- **THEN** the UI updates on each move, the setting is written once after movement stops, and the stored value is the final selected preset

### Requirement: Camera analysis applies selected resolution
Camera image analysis SHALL target the selected preset dimensions using a 4:3 aspect ratio and the existing closest-higher-then-lower fallback when the device does not support the exact size. Changes while the camera is bound SHALL take effect without reopening the screen, with rapid changes coalesced so the session is rebound only for the latest selected resolution.

#### Scenario: Camera starts with the selected resolution
- **WHEN** the camera screen binds analysis
- **THEN** the analysis use case requests the currently selected preset dimensions with a 4:3 aspect ratio

#### Scenario: Changing resolution while the camera is active
- **WHEN** the analysis resolution setting changes while the camera is bound
- **THEN** the analysis stream is rebound to request the new dimensions

#### Scenario: Rapid resolution changes do not thrash the camera
- **WHEN** the analysis resolution setting changes several times in quick succession while the camera is bound
- **THEN** the camera does not perform a rebind for every intermediate value and ends on the latest selected resolution
