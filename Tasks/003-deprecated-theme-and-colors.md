# Replace deprecated theme and colors

Status: done

Move off the old colors, typography and shapes to Material3. Check screens in light and dark on a device.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/Theme.kt`

- [x] `Theme` (class), line 5

## temp/legacy-code

`com/ivy/legacy/legacy/ui/theme/IvyColors.kt`

- [x] `White` (val), line 17
- [x] `Black` (val), line 20
- [x] `Ivy` (val), line 24
- [x] `Blue` (val), line 27
- [x] `Green` (val), line 30
- [x] `Orange` (val), line 33
- [x] `Red` (val), line 36
- [x] `Red3` (val), line 39
- [x] `IvyLight` (val), line 43
- [x] `GreenLight` (val), line 46
- [x] `OrangeLight` (val), line 49
- [x] `RedLight` (val), line 52
- [x] `Red3Light` (val), line 55
- [x] `IvyDark` (val), line 59
- [x] `Purple1Dark` (val), line 62
- [x] `GreenDark` (val), line 67
- [x] `OrangeDark` (val), line 70
- [x] `MediumBlack` (val), line 74
- [x] `Gray` (val), line 77
- [x] `MediumWhite` (val), line 80
- [x] `Transparent` (val), line 83
- [x] `GradientRed` (val), line 86
- [x] `GradientGreen` (val), line 91
- [x] `GradientOrangeRevert` (val), line 94
- [x] `GradientIvy` (val), line 97
- [x] `Modifier.gradientCutBackgroundTop` (fun), line 100
- [x] `Modifier.gradientCutBackgroundBottom` (fun), line 119
- [x] `pureBlur` (fun), line 134
- [x] `mediumBlur` (fun), line 138
- [x] `gradientExpenses` (fun), line 142
- [x] `Gradient` (class), line 146
- [x] `from` (fun), line 152
- [x] `from` (fun), line 156
- [x] `solid` (fun), line 162
- [x] `black` (fun), line 165
- [x] `asHorizontalBrush` (fun), line 170
- [x] `asVerticalBrush` (fun), line 173
- [x] `findContrastTextColor` (fun), line 177
- [x] `isDarkColor` (fun), line 182
- [x] `isDarkColor` (fun), line 187
- [x] `Color.dynamicContrast` (fun), line 192
- [x] `Color.lighten` (fun), line 226
- [x] `Color.darken` (fun), line 234
- [x] `Color.toHSVSpec` (fun), line 242
- [x] `HSVSpec` (class), line 250
- [x] `Color.hsv` (fun), line 257
- [x] `Int.toComposeColor` (fun), line 277

## temp/old-design

`com/ivy/design/IvyColorPicker.kt`

- [x] `IVY_COLOR_PICKER_COLORS_FREE` (val), line 55
- [x] `IVY_COLOR_PICKER_COLORS_PREMIUM` (val), line 63

`com/ivy/design/l0_system/Colors.kt`

- [x] `White` (val), line 11
- [x] `Black` (val), line 14
- [x] `Ivy` (val), line 18
- [x] `Purple` (val), line 21
- [x] `Purple1` (val), line 24
- [x] `Purple2` (val), line 27
- [x] `Blue` (val), line 30
- [x] `Blue2` (val), line 33
- [x] `Blue3` (val), line 36
- [x] `Green` (val), line 39
- [x] `Green2` (val), line 42
- [x] `Green3` (val), line 45
- [x] `Green4` (val), line 48
- [x] `Yellow` (val), line 51
- [x] `Orange` (val), line 54
- [x] `Orange2` (val), line 57
- [x] `Orange3` (val), line 60
- [x] `Red` (val), line 63
- [x] `Red2` (val), line 66
- [x] `Red3` (val), line 69
- [x] `IvyLight` (val), line 73
- [x] `Purple1Light` (val), line 76
- [x] `Purple2Light` (val), line 79
- [x] `BlueLight` (val), line 82
- [x] `Blue2Light` (val), line 85
- [x] `Blue3Light` (val), line 88
- [x] `GreenLight` (val), line 91
- [x] `Green2Light` (val), line 94
- [x] `Green3Light` (val), line 97
- [x] `Green4Light` (val), line 100
- [x] `YellowLight` (val), line 103
- [x] `OrangeLight` (val), line 106
- [x] `Orange2Light` (val), line 109
- [x] `Orange3Light` (val), line 112
- [x] `RedLight` (val), line 115
- [x] `Red2Light` (val), line 118
- [x] `Red3Light` (val), line 121
- [x] `IvyDark` (val), line 125
- [x] `Purple1Dark` (val), line 128
- [x] `Purple2Dark` (val), line 131
- [x] `BlueDark` (val), line 134
- [x] `Blue2Dark` (val), line 137
- [x] `Blue3Dark` (val), line 140
- [x] `GreenDark` (val), line 143
- [x] `Green2Dark` (val), line 146
- [x] `Green3Dark` (val), line 149
- [x] `Green4Dark` (val), line 152
- [x] `YellowDark` (val), line 155
- [x] `OrangeDark` (val), line 158
- [x] `Orange2Dark` (val), line 161
- [x] `Orange3Dark` (val), line 164
- [x] `RedDark` (val), line 167
- [x] `Red2Dark` (val), line 170
- [x] `Red3Dark` (val), line 173
- [x] `TrueBlack` (val), line 177
- [x] `MediumBlack` (val), line 180
- [x] `Gray` (val), line 183
- [x] `MediumWhite` (val), line 186
- [x] `Transparent` (val), line 189
- [x] `GradientGreen` (val), line 192
- [x] `Gradient` (class), line 195
- [x] `from` (fun), line 202
- [x] `solid` (fun), line 208
- [x] `black` (fun), line 211
- [x] `asHorizontalBrush` (fun), line 216
- [x] `findContrastTextColor` (fun), line 220
- [x] `isDarkColor` (fun), line 225
- [x] `isDarkColor` (fun), line 230
- [x] `Color.asBrush` (fun), line 235
- [x] `Color.dynamicContrast` (fun), line 240
- [x] `Color.lighten` (fun), line 271
- [x] `Color.darken` (fun), line 279
- [x] `Color.toHSVSpec` (fun), line 287
- [x] `HSVSpec` (class), line 295
- [x] `Color.hsv` (fun), line 302
- [x] `Int.toComposeColor` (fun), line 322

`com/ivy/design/l0_system/IvyColors.kt`

- [x] `IvyColors` (interface), line 5

`com/ivy/design/l0_system/IvyShapes.kt`

- [x] `IvyShapes` (class), line 7

`com/ivy/design/l0_system/IvyTheme.kt`

- [x] `LocalIvyColors` (val), line 18
- [x] `LocalIvyTypography` (val), line 21
- [x] `LocalIvyShapes` (val), line 24
- [x] `UI` (object), line 27
- [x] `IvyTheme` (fun), line 45

`com/ivy/design/l0_system/IvyTypography.kt`

- [x] `IvyTypography` (interface), line 5

`com/ivy/design/l0_system/TypographyExt.kt`

- [x] `TextStyle.colorAs` (fun), line 9
- [x] `TextStyle.style` (fun), line 12

`com/ivy/design/l1_buildingBlocks/Shapes.kt`

- [x] `Shape` (fun), line 17

## Notes

- 2026-12-11: Decisions with the user: pure Material3 mapping (screens will look different), one unified design, theme modes Light / Dark / System (AMOLED removed). Work in phases: 1) theme setting, 2) shapes, 3) typography, 4) `UI.colors`, 5) direct color vals and color helpers, 6) delete `IvyTheme`/`UI`/old files.
- 2026-12-11: Phase 1 done. `Theme` moved to `com.ivy.base.model.Theme` (LIGHT, DARK, AUTO), no longer deprecated. Saved "AMOLED_DARK" (Room and backup JSON, via `Theme.fromName` and `ThemeSerializer`) becomes DARK. Theme toggle cycles Light → Dark → System. `IvyMaterial3Theme` lost `isTrueBlack`. Removed the AMOLED string and icon. Verified: `assembleDebug`, all `testDebugUnitTest` (new `ThemeTest`). Not run: device check, detekt, lint, Paparazzi.
- Planned mapping for the next phases: shapes r1/r2 → `shapes.extraLarge`, r3/r4 → `shapes.large`, rFull/circle → `CircleShape`; typo h1 → `displaySmall`, h2 → `headlineLarge`, b1 → `titleLarge`, b2 → `bodyLarge`, c → `labelMedium` (number styles nX → same slots); colors pure → `background`, pureInverse → `onBackground`, medium → `surfaceVariant`, mediumInverse → `inverseSurface`, gray → `outline`, primary → `primary`, primary1 → `primaryContainer`, green → `secondary`, red → `error`, orange → new-design `IvyColors.Orange`.
- 2026-12-11: Phase 2 (shapes) done. All 175 `UI.shapes` uses in 68 files replaced per the mapping above; top-only shapes use the new `CornerBasedShape.top()` in `shared/ui/core/.../design/system/ShapeExt.kt`. Deleted `IvyShapes`, `LocalIvyShapes`, `UI.shapes`, `IvyDesign.shapes()` and the unused `Shape()` building block. Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt (new imports are not sorted yet; run `scripts/detektFormat.sh`), lint, Paparazzi (baselines will need re-recording after all phases). Next: phase 3, typography.
- 2026-12-11: Phase 3 (typography) done, with the default Material3 font (user did not ask to keep Raleway/Open Sans). All 362 `UI.typo` uses in 97 files replaced: h1/nH1 → `displaySmall`, h2/nH2 → `headlineLarge`, b1/nB1 → `titleLarge`, b2/nB2 → `bodyLarge`, c/nC → `labelMedium`. Call sites still pass their own `fontWeight` through the old `TextStyle.style()` helper, which goes in phase 4/6. Deleted `IvyTypography`, `LocalIvyTypography`, `UI.typo`, `IvyDesign.typography()`. The Open Sans and most Raleway font files are now unused (the add-transaction widget still uses `raleway_bold`); left in place. Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt, lint, Paparazzi. Next: phase 4, `UI.colors`.
- 2026-12-11: Phase 4 step 1 (user request): theme colors now live in XML, one file per variant: `shared/ui/core/src/main/res/values/colors_theme_light.xml` and `colors_theme_dark.xml` (same names, `light_`/`dark_` prefix; values copied 1:1 from the old Kotlin `ColorScheme`). `ThemeVariant` (enum, `design/system/ThemeVariant.kt`) maps each variant to its resource ids; `IvyMaterial3Theme(variant)` builds the `ColorScheme` from them. Colors Material3 has no slot for (income, expense, warning and their `on` colors) are in `IvyExtraColors`, read with `IvyTheme.extraColors`. Not using `values-night` because the in-app theme choice must win over the system setting. To add a variant: copy an XML file under a new prefix and add a `ThemeVariant` entry. New `ThemeColorFilesTest` checks every variant has a file with the same color names. Verified: `assembleDebug`, all `testDebugUnitTest`; `:shared:ui:core:verifyPaparazziDebug` fails identically with and without this step (OpenSourceCard 4.32% light / 0.54% dark, already failing at the phase 3 commit), so this step changes no pixels. Updated mapping for the call sites: green → `IvyTheme.extraColors.income`, red → `IvyTheme.extraColors.expense`, orange → `IvyTheme.extraColors.warning`; the rest as planned.
- 2026-12-11: Phase 4 done. All ~440 `UI.colors` uses in 124 files replaced: pure → `colorScheme.background`, pureInverse → `onBackground`, medium → `surfaceVariant`, mediumInverse → `inverseSurface`, gray → `outline`, primary → `primary`, primary1 → `primaryContainer`, green → `IvyTheme.extraColors.income`, green1 → `secondaryContainer`, red → `IvyTheme.extraColors.expense`, orange → `IvyTheme.extraColors.warning`, isLight → `IvyTheme.variant.isLight` (new: `ThemeVariant.isLight` and `LocalThemeVariant`). Deleted `IvyColors` (old interface), `LocalIvyColors`, the `UI` object and `IvyDesign.colors()`; `IvyTheme` (still deprecated, phase 6) now just picks light/dark from the `Theme` setting, sets the status bar and wraps `IvyMaterial3Theme`. `TextStyle.style()` now defaults to `onBackground`. Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt, lint, Paparazzi. Next: phase 5, direct color vals (`Green`, `Red`, …) and color helpers in old-design `Colors.kt` and legacy `IvyColors.kt`.
- 2026-12-11: Phase 5 done. Most old color constants are stored data (default category/account colors in `PreloadDataLogic`, CSV import, the color picker), so they keep their exact values: new `ItemColors` object in `shared/ui/core/.../design/system/colors/ItemColors.kt` holds the 51 pickable colors plus `free`/`premium` lists (replace `IVY_COLOR_PICKER_COLORS_*`); checked against the deleted file, all 51 hex values are identical. Neutrals moved to the new-design `IvyColors` (White, Black, Gray; MediumBlack → `DarkGray`, MediumWhite → `ExtraLightGray`), `Transparent` → `Color.Transparent`, old-design `Purple` (same value as `Ivy`) → `ItemColors.Ivy`. Color helpers (`findContrastTextColor`, `isDarkColor`, `dynamicContrast`, `lighten`/`darken`, `hsv`, `toComposeColor`, `asBrush`) → `ColorUtils.kt`; `Gradient`, the named gradients, `pureBlur`/`mediumBlur`/`gradientExpenses` and the gradient-cut modifiers → `Gradient.kt` (same package, unchanged behavior). Call sites changed only their imports (object members imported directly). Deleted old-design `Colors.kt` and `IvyColorPicker.kt`; legacy `IvyColors.kt` now holds only the never-deprecated `Purple`/`GradientPurple`. Still hard-coded (not theme-aware): UI uses of `ItemColors` such as green/red gradients on buttons; making those follow the theme is a later design pass. Left unticked: legacy `IvyColorPicker` composable and `IvyColor` (a UI component, fits task 005). Verified: `assembleDebug`, all `testDebugUnitTest`. Not run: device check, detekt, lint, Paparazzi. Next: phase 6, `IvyTheme` and `TextStyle.style`/`colorAs`.
- 2026-12-11: Phase 6 done. All 347 `TextStyle.style(...)` calls (100 files) and 5 `colorAs(...)` calls now use Compose's `TextStyle.copy(...)`. `style()` defaulted color to `onBackground` and weight to Bold; the 67 calls that relied on those defaults got them written out explicitly, so the result is unchanged. `IvyTheme` replaced by a non-deprecated `IvyMaterial3Theme(theme: Theme)` overload in `shared/ui/core` (picks light/dark/system, sets status bar icon color); the old one's `window.statusBarColor = Transparent` was dropped because `RootActivity` already calls `enableEdgeToEdge()`. Deleted the whole old-design `l0_system` package (`IvyTheme.kt`, `TypographyExt.kt`). Verified: `assembleDebug`, all `testDebugUnitTest`. `./gradlew detekt` FAILS (partial list, it stops at the first failing module): mostly formatting from these edits (ArgumentListWrapping 35, line length 24, import order), plus NoImplicitFunctionReturnType, ModifierClickableOrder (rule now recognizes Material3 shapes), CompositionLocalAllowlist for the new `LocalIvyExtraColors`/`LocalThemeVariant`, MagicNumber. Left: fix detekt (start with `scripts/detektFormat.sh`), legacy `IvyColorPicker`/`IvyColor` (unticked, UI component), re-record Paparazzi baselines, device check in light/dark/system.
- 2026-12-11: Finished. `detektFormat` on all files changed since task 2, then fixed the rest: explicit return types and a plain `@Immutable class` (with equals/hashCode) for `Gradient`, named constants in `ColorUtils`, braces for two multi-line if/else, clickable moved after shape modifiers in 8 places (the parent `clip` keeps the same look), `LocalIvyExtraColors`/`LocalThemeVariant` added to `CompositionLocalAllowlist` in `config/detekt/config.yml`, suppressions on legacy `ReorderModal`, `IvyBasicTextField` and `Month` whose baseline entries went stale, renamed `DueSection.kt` → `LegacyDueSection.kt`, removed a blank line in `DateExt.kt` (the last four were already failing after task 2). Compose stability baseline: renamed the 4 moved helpers (`pureBlur`, `mediumBlur`, `gradientExpenses`, `Gradient.black`) and dropped the deleted `l0_system` entries. Screenshot regression found and fixed: nested `IvyPreview { }` defaulted to light and turned the Transactions Dark screenshot light; `IvyPreview`'s `dark` now defaults to the enclosing theme. Re-recorded all 42 Paparazzi baselines and reviewed Home, Transactions, Accounts, Categories, Reports and Loans in light and dark. Moved the two legacy `IvyColorPicker` items to task 005 (UI component). Verified: `./gradlew detekt` passes, `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug` pass. `scripts/composeStability.sh` builds `assembleDemo` and lists only baselined composables; it still reports them on this Windows checkout because the baseline file is checked out with CRLF (stored LF in git), which was already the case before this task. Not done: running the app on a device.
- 2026-12-11: Follow-up bug fix: the `ColorScheme` built in `IvyMaterial3Theme` used the old constructor, so the newer Material3 surface roles (`surfaceDim`, `surfaceBright`, `surfaceContainerLowest`…`Highest`) were transparent. Visible as the date picker's month/year list having no background, and Material3 cards (e.g. `OpenSourceCard`) drawn transparent. Added the 7 colors to `colors_theme_light.xml`/`colors_theme_dark.xml` (stepped between `surface` and `surfaceVariant`), `ThemeColorRes` and the scheme. Re-recorded 12 Paparazzi baselines (core, attributions, poll, disclaimer, contributors). Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug`, `detekt`. Not checked on a device.
