# Replace deprecated theme and colors

Status: in-progress

Move off the old colors, typography and shapes to Material3. Check screens in light and dark on a device.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/Theme.kt`

- [x] `Theme` (class), line 5

## temp/legacy-code

`com/ivy/legacy/legacy/ui/IvyColorPicker.kt`

- [ ] `IvyColor` (class), line 43
- [ ] `ColumnScope.IvyColorPicker` (fun), line 49

`com/ivy/legacy/legacy/ui/theme/IvyColors.kt`

- [ ] `White` (val), line 17
- [ ] `Black` (val), line 20
- [ ] `Ivy` (val), line 24
- [ ] `Blue` (val), line 27
- [ ] `Green` (val), line 30
- [ ] `Orange` (val), line 33
- [ ] `Red` (val), line 36
- [ ] `Red3` (val), line 39
- [ ] `IvyLight` (val), line 43
- [ ] `GreenLight` (val), line 46
- [ ] `OrangeLight` (val), line 49
- [ ] `RedLight` (val), line 52
- [ ] `Red3Light` (val), line 55
- [ ] `IvyDark` (val), line 59
- [ ] `Purple1Dark` (val), line 62
- [ ] `GreenDark` (val), line 67
- [ ] `OrangeDark` (val), line 70
- [ ] `MediumBlack` (val), line 74
- [ ] `Gray` (val), line 77
- [ ] `MediumWhite` (val), line 80
- [ ] `Transparent` (val), line 83
- [ ] `GradientRed` (val), line 86
- [ ] `GradientGreen` (val), line 91
- [ ] `GradientOrangeRevert` (val), line 94
- [ ] `GradientIvy` (val), line 97
- [ ] `Modifier.gradientCutBackgroundTop` (fun), line 100
- [ ] `Modifier.gradientCutBackgroundBottom` (fun), line 119
- [ ] `pureBlur` (fun), line 134
- [ ] `mediumBlur` (fun), line 138
- [ ] `gradientExpenses` (fun), line 142
- [ ] `Gradient` (class), line 146
- [ ] `from` (fun), line 152
- [ ] `from` (fun), line 156
- [ ] `solid` (fun), line 162
- [ ] `black` (fun), line 165
- [ ] `asHorizontalBrush` (fun), line 170
- [ ] `asVerticalBrush` (fun), line 173
- [ ] `findContrastTextColor` (fun), line 177
- [ ] `isDarkColor` (fun), line 182
- [ ] `isDarkColor` (fun), line 187
- [ ] `Color.dynamicContrast` (fun), line 192
- [ ] `Color.lighten` (fun), line 226
- [ ] `Color.darken` (fun), line 234
- [ ] `Color.toHSVSpec` (fun), line 242
- [ ] `HSVSpec` (class), line 250
- [ ] `Color.hsv` (fun), line 257
- [ ] `Int.toComposeColor` (fun), line 277

## temp/old-design

`com/ivy/design/IvyColorPicker.kt`

- [ ] `IVY_COLOR_PICKER_COLORS_FREE` (val), line 55
- [ ] `IVY_COLOR_PICKER_COLORS_PREMIUM` (val), line 63

`com/ivy/design/l0_system/Colors.kt`

- [ ] `White` (val), line 11
- [ ] `Black` (val), line 14
- [ ] `Ivy` (val), line 18
- [ ] `Purple` (val), line 21
- [ ] `Purple1` (val), line 24
- [ ] `Purple2` (val), line 27
- [ ] `Blue` (val), line 30
- [ ] `Blue2` (val), line 33
- [ ] `Blue3` (val), line 36
- [ ] `Green` (val), line 39
- [ ] `Green2` (val), line 42
- [ ] `Green3` (val), line 45
- [ ] `Green4` (val), line 48
- [ ] `Yellow` (val), line 51
- [ ] `Orange` (val), line 54
- [ ] `Orange2` (val), line 57
- [ ] `Orange3` (val), line 60
- [ ] `Red` (val), line 63
- [ ] `Red2` (val), line 66
- [ ] `Red3` (val), line 69
- [ ] `IvyLight` (val), line 73
- [ ] `Purple1Light` (val), line 76
- [ ] `Purple2Light` (val), line 79
- [ ] `BlueLight` (val), line 82
- [ ] `Blue2Light` (val), line 85
- [ ] `Blue3Light` (val), line 88
- [ ] `GreenLight` (val), line 91
- [ ] `Green2Light` (val), line 94
- [ ] `Green3Light` (val), line 97
- [ ] `Green4Light` (val), line 100
- [ ] `YellowLight` (val), line 103
- [ ] `OrangeLight` (val), line 106
- [ ] `Orange2Light` (val), line 109
- [ ] `Orange3Light` (val), line 112
- [ ] `RedLight` (val), line 115
- [ ] `Red2Light` (val), line 118
- [ ] `Red3Light` (val), line 121
- [ ] `IvyDark` (val), line 125
- [ ] `Purple1Dark` (val), line 128
- [ ] `Purple2Dark` (val), line 131
- [ ] `BlueDark` (val), line 134
- [ ] `Blue2Dark` (val), line 137
- [ ] `Blue3Dark` (val), line 140
- [ ] `GreenDark` (val), line 143
- [ ] `Green2Dark` (val), line 146
- [ ] `Green3Dark` (val), line 149
- [ ] `Green4Dark` (val), line 152
- [ ] `YellowDark` (val), line 155
- [ ] `OrangeDark` (val), line 158
- [ ] `Orange2Dark` (val), line 161
- [ ] `Orange3Dark` (val), line 164
- [ ] `RedDark` (val), line 167
- [ ] `Red2Dark` (val), line 170
- [ ] `Red3Dark` (val), line 173
- [ ] `TrueBlack` (val), line 177
- [ ] `MediumBlack` (val), line 180
- [ ] `Gray` (val), line 183
- [ ] `MediumWhite` (val), line 186
- [ ] `Transparent` (val), line 189
- [ ] `GradientGreen` (val), line 192
- [ ] `Gradient` (class), line 195
- [ ] `from` (fun), line 202
- [ ] `solid` (fun), line 208
- [ ] `black` (fun), line 211
- [ ] `asHorizontalBrush` (fun), line 216
- [ ] `findContrastTextColor` (fun), line 220
- [ ] `isDarkColor` (fun), line 225
- [ ] `isDarkColor` (fun), line 230
- [ ] `Color.asBrush` (fun), line 235
- [ ] `Color.dynamicContrast` (fun), line 240
- [ ] `Color.lighten` (fun), line 271
- [ ] `Color.darken` (fun), line 279
- [ ] `Color.toHSVSpec` (fun), line 287
- [ ] `HSVSpec` (class), line 295
- [ ] `Color.hsv` (fun), line 302
- [ ] `Int.toComposeColor` (fun), line 322

`com/ivy/design/l0_system/IvyColors.kt`

- [ ] `IvyColors` (interface), line 5

`com/ivy/design/l0_system/IvyShapes.kt`

- [x] `IvyShapes` (class), line 7

`com/ivy/design/l0_system/IvyTheme.kt`

- [ ] `LocalIvyColors` (val), line 18
- [x] `LocalIvyTypography` (val), line 21
- [x] `LocalIvyShapes` (val), line 24
- [ ] `UI` (object), line 27
- [ ] `IvyTheme` (fun), line 45

`com/ivy/design/l0_system/IvyTypography.kt`

- [x] `IvyTypography` (interface), line 5

`com/ivy/design/l0_system/TypographyExt.kt`

- [ ] `TextStyle.colorAs` (fun), line 9
- [ ] `TextStyle.style` (fun), line 12

`com/ivy/design/l1_buildingBlocks/Shapes.kt`

- [x] `Shape` (fun), line 17

## Notes

- 2026-12-11: Decisions with the user: pure Material3 mapping (screens will look different), one unified design, theme modes Light / Dark / System (AMOLED removed). Work in phases: 1) theme setting, 2) shapes, 3) typography, 4) `UI.colors`, 5) direct color vals and color helpers, 6) delete `IvyTheme`/`UI`/old files.
- 2026-12-11: Phase 1 done. `Theme` moved to `com.ivy.base.model.Theme` (LIGHT, DARK, AUTO), no longer deprecated. Saved "AMOLED_DARK" (Room and backup JSON, via `Theme.fromName` and `ThemeSerializer`) becomes DARK. Theme toggle cycles Light → Dark → System. `IvyMaterial3Theme` lost `isTrueBlack`. Removed the AMOLED string and icon. Verified: `assembleDebug`, all `testDebugUnitTest` (new `ThemeTest`). Not run: device check, detekt, lint, Paparazzi.
- Planned mapping for the next phases: shapes r1/r2 → `shapes.extraLarge`, r3/r4 → `shapes.large`, rFull/circle → `CircleShape`; typo h1 → `displaySmall`, h2 → `headlineLarge`, b1 → `titleLarge`, b2 → `bodyLarge`, c → `labelMedium` (number styles nX → same slots); colors pure → `background`, pureInverse → `onBackground`, medium → `surfaceVariant`, mediumInverse → `inverseSurface`, gray → `outline`, primary → `primary`, primary1 → `primaryContainer`, green → `secondary`, red → `error`, orange → new-design `IvyColors.Orange`.
- 2026-12-11: Phase 2 (shapes) done. All 175 `UI.shapes` uses in 68 files replaced per the mapping above; top-only shapes use the new `CornerBasedShape.top()` in `shared/ui/core/.../design/system/ShapeExt.kt`. Deleted `IvyShapes`, `LocalIvyShapes`, `UI.shapes`, `IvyDesign.shapes()` and the unused `Shape()` building block. Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt (new imports are not sorted yet; run `scripts/detektFormat.sh`), lint, Paparazzi (baselines will need re-recording after all phases). Next: phase 3, typography.
- 2026-12-11: Phase 3 (typography) done, with the default Material3 font (user did not ask to keep Raleway/Open Sans). All 362 `UI.typo` uses in 97 files replaced: h1/nH1 → `displaySmall`, h2/nH2 → `headlineLarge`, b1/nB1 → `titleLarge`, b2/nB2 → `bodyLarge`, c/nC → `labelMedium`. Call sites still pass their own `fontWeight` through the old `TextStyle.style()` helper, which goes in phase 4/6. Deleted `IvyTypography`, `LocalIvyTypography`, `UI.typo`, `IvyDesign.typography()`. The Open Sans and most Raleway font files are now unused (the add-transaction widget still uses `raleway_bold`); left in place. Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt, lint, Paparazzi. Next: phase 4, `UI.colors`.
