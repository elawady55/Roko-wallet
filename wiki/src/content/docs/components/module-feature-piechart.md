---
title: "feature/piechart"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [PieChart](#piechart) | 🟡 Partly | 👁️ Yes | ✓ |
| [PieChartStatisticBottomBar](#piechartstatisticbottombar) | 🟡 Partly | 👁️ Yes | ✓ |
| [PieChartStatisticScreen](#piechartstatisticscreen) | ❌ No | — | ✓ |

## PieChart

**File:** [`feature/piechart/src/main/java/com/ivy/piechart/PieChart.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/piechart/src/main/java/com/ivy/piechart/PieChart.kt#L56) (line 56)

**`@Preview`:** 👁️ `Preview` (PieChart.kt)

| Light | Dark |
|---|---|
| ![PieChart, light theme](images/PieChart.png) | ![PieChart, dark theme](images/PieChart-dark.png) |

**Responsibilities:** Pie chart of amounts per category, with the selected slice highlighted.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## PieChartStatisticBottomBar

**File:** [`feature/piechart/src/main/java/com/ivy/piechart/PieChartStatisticBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/piechart/src/main/java/com/ivy/piechart/PieChartStatisticBottomBar.kt#L30) (line 30)

**`@Preview`:** 👁️ `PreviewBottomBar` (PieChartStatisticBottomBar.kt)

| Light | Dark |
|---|---|
| ![PieChartStatisticBottomBar, light theme](images/PieChartStatisticBottomBar.png) | ![PieChartStatisticBottomBar, dark theme](images/PieChartStatisticBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the pie chart screen: back and add transaction.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## PieChartStatisticScreen

**File:** [`feature/piechart/src/main/java/com/ivy/piechart/PieChartStatisticScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/piechart/src/main/java/com/ivy/piechart/PieChartStatisticScreen.kt#L90) (line 90)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PieChartStatisticScreen, light theme](images/PieChartStatisticScreen.png) | ![PieChartStatisticScreen, dark theme](images/PieChartStatisticScreen-dark.png) |

**Responsibilities:** Category statistics screen: pie chart and per-category list for the period.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [BalanceRow](/components/module-shared-ui-common/#balancerow), [BalanceRowMini](/components/module-shared-ui-common/#balancerowmini), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconM](/components/module-shared-ui-core/#itemiconm), [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [PieChart](/components/module-feature-piechart/#piechart), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ❌ No

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
