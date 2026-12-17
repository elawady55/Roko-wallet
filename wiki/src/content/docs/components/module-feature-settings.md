---
title: "feature/settings"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [ChooseStartDateOfMonthModal](#choosestartdateofmonthmodal) | 🟡 Partly | 👁️ Yes | — |
| [SettingsScreen](#settingsscreen) | ❌ No | — | — |
| [SettingsUiTest](#settingsuitest) | ➖ Not applicable | — | — |

## ChooseStartDateOfMonthModal

**File:** [`feature/settings/src/main/java/com/ivy/settings/ChooseStartDateOfMonthModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/settings/src/main/java/com/ivy/settings/ChooseStartDateOfMonthModal.kt#L35) (line 35)

**`@Preview`:** 👁️ `Preview` (ChooseStartDateOfMonthModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to choose the day the financial month starts.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [SettingsScreen](/components/module-feature-settings/#settingsscreen)

**Material 3:** 🟡 Partly — uses `ModalBottomSheet`, `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## SettingsScreen

**File:** [`feature/settings/src/main/java/com/ivy/settings/SettingsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/settings/src/main/java/com/ivy/settings/SettingsScreen.kt#L81) (line 81)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Settings screen: currency, name, theme, app lock, backup/restore, import, links and danger zone.

**Depends on:** [ChooseStartDateOfMonthModal](/components/module-feature-settings/#choosestartdateofmonthmodal), [CurrencyModal](/components/module-shared-ui-common/#currencymodal), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [IvyTopBar](/components/module-shared-ui-core/#ivytopbar), [ProgressDialog](/components/module-shared-ui-core/#progressdialog), [TextInputSheet](/components/module-shared-ui-core/#textinputsheet)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ❌ No — uses `Switch`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Hardcoded `fontSize`.** Use a `MaterialTheme.typography` style (e.g. `displaySmall`, `headlineMedium`) instead of a fixed size.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.
- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## SettingsUiTest

**File:** [`feature/settings/src/main/java/com/ivy/settings/SettingsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/settings/src/main/java/com/ivy/settings/SettingsScreen.kt#L1189) (line 1189)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Screenshot-test hook for the Settings screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
