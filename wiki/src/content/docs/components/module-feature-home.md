---
title: "feature/home"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [BufferBattery](#bufferbattery) | ✅ Yes | — | ✓ |
| [BufferModal](#buffermodal) | ✅ Yes | — | — |
| [HomeHeader](#homeheader) | ✅ Yes | — | — |
| [CashFlowInfo](#cashflowinfo) | 🟡 Partly | — | ✓ |
| [MoreMenu](#moremenu) | ❌ No | 👁️ Yes | — |
| [HomeTab](#hometab) | ✅ Yes | — | ✓ |
| [HomeUi](#homeui) | ✅ Yes | 👁️ Yes | ✓ |
| [HomeLazyColumn](#homelazycolumn) | ✅ Yes | — | — |
| [HomeUiTest](#homeuitest) | ➖ Not applicable | — | ✓ |
| [CustomerJourney](#customerjourney) | ✅ Yes | — | — |
| [CustomerJourneyCard](#customerjourneycard) | 🟡 Partly | 👁️ Yes | ✓ |

## BufferBattery

**File:** [`feature/home/src/main/java/com/ivy/home/BufferBattery.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/BufferBattery.kt#L14) (line 14)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BufferBattery, light theme](images/BufferBattery.png) | ![BufferBattery, dark theme](images/BufferBattery-dark.png) |

**Responsibilities:** Savings-buffer meter (balance vs buffer) on the home screen; wraps SpendingMeter.

**Depends on:** [SpendingMeter](/components/module-shared-ui-core/#spendingmeter)

**Used by:** [BufferModal](/components/module-feature-home/#buffermodal), [MoreMenu](/components/module-feature-home/#moremenu)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BufferModal

**File:** [`feature/home/src/main/java/com/ivy/home/BufferModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/BufferModal.kt#L31) (line 31)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to set the savings buffer amount.

**Depends on:** [AmountModal](/components/module-shared-ui-common/#amountmodal), [BufferBattery](/components/module-feature-home/#bufferbattery), [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection), [ModalSave](/components/module-shared-ui-core/#modalsave)

**Used by:** [HomeUi](/components/module-feature-home/#homeui)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## HomeHeader

**File:** [`feature/home/src/main/java/com/ivy/home/HomeHeader.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeHeader.kt#L64) (line 64)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Collapsing top part of Home: greeting, period selector and balance.

**Depends on:** [BalanceRowMini](/components/module-shared-ui-common/#balancerowmini), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [HomeUi](/components/module-feature-home/#homeui)

**Material 3:** ✅ Yes — uses `HorizontalDivider`

Built from Material 3 components and theme tokens; no migration needed.

## CashFlowInfo

**File:** [`feature/home/src/main/java/com/ivy/home/HomeHeader.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeHeader.kt#L211) (line 211)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![CashFlowInfo, light theme](images/CashFlowInfo.png) | ![CashFlowInfo, dark theme](images/CashFlowInfo-dark.png) |

**Responsibilities:** Home card with balance, monthly income and expenses, and the 'more' menu trigger.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [BalanceRow](/components/module-shared-ui-common/#balancerow)

**Used by:** [HomeLazyColumn](/components/module-feature-home/#homelazycolumn)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## MoreMenu

**File:** [`feature/home/src/main/java/com/ivy/home/HomeMoreMenu.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeMoreMenu.kt#L86) (line 86)

**`@Preview`:** 👁️ `Preview_Expanded` (HomeMoreMenu.kt), `Preview` (HomeMoreMenu.kt)

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** Home 'more' menu: shortcuts to settings, categories, budgets, theme toggle and other screens.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [BufferBattery](/components/module-feature-home/#bufferbattery), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [HomeUi](/components/module-feature-home/#homeui)

**Material 3:** ❌ No — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.
- **Custom drawing.** Fine where M3 has no equivalent (charts); for meters consider `LinearProgressIndicator`. Read colors from `colorScheme`.
- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## HomeTab

**File:** [`feature/home/src/main/java/com/ivy/home/HomeTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeTab.kt#L68) (line 68)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![HomeTab, light theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BLight%5D.png) | ![HomeTab, dark theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Home tab entry: gets HomeViewModel and renders HomeUi.

**Depends on:** [HomeUi](/components/module-feature-home/#homeui)

**Used by:** [MainScreen](/components/module-feature-main/#mainscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## HomeUi

**File:** [`feature/home/src/main/java/com/ivy/home/HomeTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeTab.kt#L79) (line 79)

**`@Preview`:** 👁️ `PreviewHomeTab` (HomeTab.kt)

| Light | Dark |
|---|---|
| ![HomeUi, light theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BLight%5D.png) | ![HomeUi, dark theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Stateless Home screen: header, cash flow, upcoming/overdue payments, history and modals.

**Depends on:** [BufferModal](/components/module-feature-home/#buffermodal), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [CurrencyModal](/components/module-shared-ui-common/#currencymodal), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [HomeHeader](/components/module-feature-home/#homeheader), [HomeLazyColumn](/components/module-feature-home/#homelazycolumn), [MoreMenu](/components/module-feature-home/#moremenu)

**Used by:** [HomeTab](/components/module-feature-home/#hometab)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## HomeLazyColumn

**File:** [`feature/home/src/main/java/com/ivy/home/HomeTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeTab.kt#L264) (line 264)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Scrolling list of Home: cash flow info, customer journey cards, due sections and transaction history.

**Depends on:** [CashFlowInfo](/components/module-feature-home/#cashflowinfo), [CustomerJourney](/components/module-feature-home/#customerjourney)

**Used by:** [HomeUi](/components/module-feature-home/#homeui)

**Material 3:** ✅ Yes — uses `HorizontalDivider`

Built from Material 3 components and theme tokens; no migration needed.

## HomeUiTest

**File:** [`feature/home/src/main/java/com/ivy/home/HomeTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeTab.kt#L431) (line 431)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![HomeUiTest, light theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BLight%5D.png) | ![HomeUiTest, dark theme](../../../../../feature/home/src/test/snapshots/images/com.ivy.home_HomePaparazziTest_snapshot_Home_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Home screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## CustomerJourney

**File:** [`feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourney.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourney.kt#L39) (line 39)

**`@Preview`:** none

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** List of onboarding/tip cards shown on Home.

**Depends on:** [CustomerJourneyCard](/components/module-feature-home/#customerjourneycard)

**Used by:** [HomeLazyColumn](/components/module-feature-home/#homelazycolumn)

**Material 3:** ✅ Yes

**Migration plan:**

- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## CustomerJourneyCard

**File:** [`feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourney.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourney.kt#L73) (line 73)

**`@Preview`:** 👁️ `PreviewCard` (CustomerJourney.kt)

| Light | Dark |
|---|---|
| ![CustomerJourneyCard, light theme](images/CustomerJourneyCard.png) | ![CustomerJourneyCard, dark theme](images/CustomerJourneyCard-dark.png) |

**Responsibilities:** One tip card on Home with a call-to-action and a dismiss button.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [CustomerJourney](/components/module-feature-home/#customerjourney)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
