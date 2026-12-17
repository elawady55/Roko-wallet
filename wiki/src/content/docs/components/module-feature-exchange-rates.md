---
title: "feature/exchange-rates"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [ExchangeRatesBottomBar](#exchangeratesbottombar) | ✅ Yes | 👁️ Yes | ✓ |
| [ExchangeRatesScreen](#exchangeratesscreen) | ✅ Yes | — | ✓ |
| [ExchangeRatesScreenUiTest](#exchangeratesscreenuitest) | ➖ Not applicable | — | ✓ |
| [RateItem](#rateitem) | 🟡 Partly | 👁️ Yes | ✓ |
| [AddRateModal](#addratemodal) | 🟡 Partly | 👁️ Yes | — |

## ExchangeRatesBottomBar

**File:** [`feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRateBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRateBottomBar.kt#L18) (line 18)

**`@Preview`:** 👁️ `PreviewBottomBar` (ExchangeRateBottomBar.kt)

| Light | Dark |
|---|---|
| ![ExchangeRatesBottomBar, light theme](images/ExchangeRatesBottomBar.png) | ![ExchangeRatesBottomBar, dark theme](images/ExchangeRatesBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the Exchange rates screen: back button and 'Add rate' action.

**Depends on:** [BackActionsBar](/components/module-shared-ui-core/#backactionsbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ExchangeRatesScreen

**File:** [`feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRatesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRatesScreen.kt#L45) (line 45)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ExchangeRatesScreen, light theme](../../../../../feature/exchange-rates/src/test/snapshots/images/com.ivy.exchangerates_ExchangeRatesScreenPaparazziTest_snapshot_Exchange_Rates_Screen%5BLight%5D.png) | ![ExchangeRatesScreen, dark theme](../../../../../feature/exchange-rates/src/test/snapshots/images/com.ivy.exchangerates_ExchangeRatesScreenPaparazziTest_snapshot_Exchange_Rates_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Exchange rates screen: list of automatic and manual rates with search.

**Depends on:** [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [AmountModal](/components/module-shared-ui-common/#amountmodal), [ExchangeRatesBottomBar](/components/module-feature-exchange-rates/#exchangeratesbottombar), [IvySearchField](/components/module-shared-ui-core/#ivysearchfield), [RateItem](/components/module-feature-exchange-rates/#rateitem)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ExchangeRatesScreenUiTest

**File:** [`feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRatesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRatesScreen.kt#L244) (line 244)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ExchangeRatesScreenUiTest, light theme](../../../../../feature/exchange-rates/src/test/snapshots/images/com.ivy.exchangerates_ExchangeRatesScreenPaparazziTest_snapshot_Exchange_Rates_Screen%5BLight%5D.png) | ![ExchangeRatesScreenUiTest, dark theme](../../../../../feature/exchange-rates/src/test/snapshots/images/com.ivy.exchangerates_ExchangeRatesScreenPaparazziTest_snapshot_Exchange_Rates_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Exchange rates screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## RateItem

**File:** [`feature/exchange-rates/src/main/java/com/ivy/exchangerates/component/RateItem.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/component/RateItem.kt#L29) (line 29)

**`@Preview`:** 👁️ `Preview` (RateItem.kt), `Preview_Delete` (RateItem.kt)

| Light | Dark |
|---|---|
| ![RateItem, light theme](images/RateItem.png) | ![RateItem, dark theme](images/RateItem-dark.png) |

**Responsibilities:** One exchange-rate row (from/to currency and rate) with an optional delete button.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## AddRateModal

**File:** [`feature/exchange-rates/src/main/java/com/ivy/exchangerates/modal/AddRateModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/modal/AddRateModal.kt#L31) (line 31)

**`@Preview`:** 👁️ `Preview` (AddRateModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to add a manual exchange rate.

**Depends on:** [AmountModal](/components/module-shared-ui-common/#amountmodal), [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [IvyTextField](/components/module-shared-ui-core/#ivytextfield), [ModalAdd](/components/module-shared-ui-core/#modaladd), [ModalTitle](/components/module-shared-ui-core/#modaltitle)

**Used by:** [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
