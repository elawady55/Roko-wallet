---
title: "feature/transactions"
sidebar:
  order: 1
---

| Component | Material 3 | Image |
|---|---|---|
| [TransactionsScreen](#transactionsscreen) 👁️ | 🟡 Partly | ✓ |

## TransactionsScreen

**File:** [`feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt#L104) (line 104) 👁️

| Light | Dark |
|---|---|
| ![TransactionsScreen, light theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BLight%5D.png) | ![TransactionsScreen, dark theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Account/category detail screen: header with stats and the filtered transaction history.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [BalanceRow](/components/module-shared-ui-common/#balancerow), [BalanceRowMedium](/components/module-shared-ui-common/#balancerowmedium), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [DeleteConfirmationDialog](/components/module-shared-ui-core/#deleteconfirmationdialog), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [IncomeExpensesCards](/components/module-shared-ui-common/#incomeexpensescards), [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [ItemStatisticToolbar](/components/module-shared-ui-common/#itemstatistictoolbar), `StatusBarDarkText`

**Used by:** `IvyNavGraph`

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
