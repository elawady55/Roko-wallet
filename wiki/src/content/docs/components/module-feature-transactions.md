---
title: "feature/transactions"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [TransactionsScreen](#transactionsscreen) | 🟡 Partly | 👁️ Yes | ✓ |
| [TransactionsUiTest](#transactionsuitest) | ➖ Not applicable | — | ✓ |

## TransactionsScreen

**File:** [`feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt#L104) (line 104)

**`@Preview`:** 👁️ `Preview_empty` (TransactionsScreen.kt), `Preview_crypto` (TransactionsScreen.kt), `Preview_empty_upcoming` (TransactionsScreen.kt)

| Light | Dark |
|---|---|
| ![TransactionsScreen, light theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BLight%5D.png) | ![TransactionsScreen, dark theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Account/category detail screen: header with stats and the filtered transaction history.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [BalanceRow](/components/module-shared-ui-common/#balancerow), [BalanceRowMedium](/components/module-shared-ui-common/#balancerowmedium), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [DeleteConfirmationDialog](/components/module-shared-ui-core/#deleteconfirmationdialog), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [IncomeExpensesCards](/components/module-shared-ui-common/#incomeexpensescards), [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [ItemStatisticToolbar](/components/module-shared-ui-common/#itemstatistictoolbar), [StatusBarDarkText](/components/module-shared-ui-core/#statusbardarktext)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## TransactionsUiTest

**File:** [`feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt#L978) (line 978)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![TransactionsUiTest, light theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BLight%5D.png) | ![TransactionsUiTest, dark theme](../../../../../feature/transactions/src/test/snapshots/images/com.ivy.transactions_TransactionsPaparazziTest_snapshot_Transactions_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Transactions screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
