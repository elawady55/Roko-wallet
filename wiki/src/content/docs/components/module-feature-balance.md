---
title: "feature/balance"
sidebar:
  order: 1
---

| Component | Material 3 | Image |
|---|---|---|
| [BalanceScreen](#balancescreen) 👁️ | 🟡 Partly | ✓ |

## BalanceScreen

**File:** [`feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt#L53) (line 53) 👁️

| Light | Dark |
|---|---|
| ![BalanceScreen, light theme](images/BalanceScreen.png) | ![BalanceScreen, dark theme](images/BalanceScreen-dark.png) |

**Responsibilities:** Balance screen: current balance and the planned balance at the end of the period.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [PeriodSelector](/components/module-shared-ui-common/#periodselector)

**Used by:** `IvyNavGraph`

**Material 3:** 🟡 Partly — uses `HorizontalDivider`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
