---
title: "widget/balance"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [WalletBalanceWidgetContent](#walletbalancewidgetcontent) | ➖ Not applicable | — | — |
| [WidgetClickableItem](#widgetclickableitem) | ➖ Not applicable | — | — |
| [BalanceSection](#balancesection) | ➖ Not applicable | — | — |
| [IncomeExpenseSection](#incomeexpensesection) | ➖ Not applicable | — | — |
| [ButtonsSection](#buttonssection) | ➖ Not applicable | — | — |

## WalletBalanceWidgetContent

**File:** [`widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt#L33) (line 33)

**`@Preview`:** none

_No image: Glance widget; Paparazzi can't render Glance._

**Responsibilities:** Home-screen widget (Glance): balance, income/expenses and add buttons.

**Depends on:** [BalanceSection](/components/module-widget-balance/#balancesection), [ButtonsSection](/components/module-widget-balance/#buttonssection), [IncomeExpenseSection](/components/module-widget-balance/#incomeexpensesection)

**Material 3:** ➖ Not applicable

Not a visual component: it is a Glance widget, which uses Glance's own components. Migration plan: theme it with `GlanceTheme` and the app's M3 color scheme (`ColorProviders`).

## WidgetClickableItem

**File:** [`widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt#L76) (line 76)

**`@Preview`:** none

_No image: Glance widget; Paparazzi can't render Glance._

**Responsibilities:** Clickable image button in the balance widget.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [ButtonsSection](/components/module-widget-balance/#buttonssection)

**Material 3:** ➖ Not applicable

Not a visual component: it is a Glance widget, which uses Glance's own components. Migration plan: theme it with `GlanceTheme` and the app's M3 color scheme (`ColorProviders`).

## BalanceSection

**File:** [`widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt#L95) (line 95)

**`@Preview`:** none

_No image: Glance widget; Paparazzi can't render Glance._

**Responsibilities:** Balance part of the widget.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [WalletBalanceWidgetContent](/components/module-widget-balance/#walletbalancewidgetcontent)

**Material 3:** ➖ Not applicable

Not a visual component: it is a Glance widget, which uses Glance's own components. Migration plan: theme it with `GlanceTheme` and the app's M3 color scheme (`ColorProviders`).

## IncomeExpenseSection

**File:** [`widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt#L123) (line 123)

**`@Preview`:** none

_No image: Glance widget; Paparazzi can't render Glance._

**Responsibilities:** Income and expense part of the widget.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [WalletBalanceWidgetContent](/components/module-widget-balance/#walletbalancewidgetcontent)

**Material 3:** ➖ Not applicable

Not a visual component: it is a Glance widget, which uses Glance's own components. Migration plan: theme it with `GlanceTheme` and the app's M3 color scheme (`ColorProviders`).

## ButtonsSection

**File:** [`widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/widget/balance/src/main/java/com/ivy/widget/balance/WalletBalanceWidgetContent.kt#L176) (line 176)

**`@Preview`:** none

_No image: Glance widget; Paparazzi can't render Glance._

**Responsibilities:** Row of add income/expense/transfer buttons in the widget.

**Depends on:** [WidgetClickableItem](/components/module-widget-balance/#widgetclickableitem)

**Used by:** [WalletBalanceWidgetContent](/components/module-widget-balance/#walletbalancewidgetcontent)

**Material 3:** ➖ Not applicable

Not a visual component: it is a Glance widget, which uses Glance's own components. Migration plan: theme it with `GlanceTheme` and the app's M3 color scheme (`ColorProviders`).
