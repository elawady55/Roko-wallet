---
title: "feature/balance"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [BalanceScreen](#balancescreen) | 🟡 Partly | — | ✓ |
| [BalanceScreenUiTest](#balancescreenuitest) | ➖ Not applicable | — | ✓ |

## BalanceScreen

**File:** [`feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt#L53) (line 53)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BalanceScreen, light theme](images/BalanceScreen.png) | ![BalanceScreen, dark theme](images/BalanceScreen-dark.png) |

**Responsibilities:** Balance screen: current balance and the planned balance at the end of the period.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [PeriodSelector](/components/module-shared-ui-common/#periodselector)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly — uses `HorizontalDivider`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## BalanceScreenUiTest

**File:** [`feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt#L257) (line 257)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BalanceScreenUiTest, light theme](images/BalanceScreen.png) | ![BalanceScreenUiTest, dark theme](images/BalanceScreen-dark.png) |

**Responsibilities:** Screenshot-test hook for the Balance screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
