---
title: "feature/budgets"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [BudgetBattery](#budgetbattery) | ✅ Yes | — | ✓ |
| [BudgetBottomBar](#budgetbottombar) | ✅ Yes | 👁️ Yes | ✓ |
| [BudgetModal](#budgetmodal) | 🟡 Partly | 👁️ Yes | — |
| [BudgetScreen](#budgetscreen) | ✅ Yes | — | — |

## BudgetBattery

**File:** [`feature/budgets/src/main/java/com/ivy/budgets/BudgetBattery.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/budgets/src/main/java/com/ivy/budgets/BudgetBattery.kt#L14) (line 14)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BudgetBattery, light theme](images/BudgetBattery.png) | ![BudgetBattery, dark theme](images/BudgetBattery-dark.png) |

**Responsibilities:** Budget usage meter (spent vs budget) shown on a budget card; wraps SpendingMeter.

**Depends on:** [SpendingMeter](/components/module-shared-ui-core/#spendingmeter)

**Used by:** [BudgetScreen](/components/module-feature-budgets/#budgetscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BudgetBottomBar

**File:** [`feature/budgets/src/main/java/com/ivy/budgets/BudgetBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/budgets/src/main/java/com/ivy/budgets/BudgetBottomBar.kt#L18) (line 18)

**`@Preview`:** 👁️ `PreviewBottomBar` (BudgetBottomBar.kt)

| Light | Dark |
|---|---|
| ![BudgetBottomBar, light theme](images/BudgetBottomBar.png) | ![BudgetBottomBar, dark theme](images/BudgetBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the Budgets screen: back button and 'Add budget' action.

**Depends on:** [BackActionsBar](/components/module-shared-ui-core/#backactionsbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [BudgetScreen](/components/module-feature-budgets/#budgetscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BudgetModal

**File:** [`feature/budgets/src/main/java/com/ivy/budgets/BudgetModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/budgets/src/main/java/com/ivy/budgets/BudgetModal.kt#L69) (line 69)

**`@Preview`:** 👁️ `Preview_create` (BudgetModal.kt), `Preview_edit` (BudgetModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet for creating or editing a budget (name, amount, categories, accounts) and deleting it.

**Depends on:** [AmountModal](/components/module-shared-ui-common/#amountmodal), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection), [SelectableChip](/components/module-shared-ui-core/#selectablechip)

**Used by:** [BudgetScreen](/components/module-feature-budgets/#budgetscreen)

**Material 3:** 🟡 Partly — uses `Icon`, `IconButton`, `OutlinedTextField`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## BudgetScreen

**File:** [`feature/budgets/src/main/java/com/ivy/budgets/BudgetScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/budgets/src/main/java/com/ivy/budgets/BudgetScreen.kt#L44) (line 44)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Budgets screen: list of budgets for the period with their usage.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [BudgetBattery](/components/module-feature-budgets/#budgetbattery), [BudgetBottomBar](/components/module-feature-budgets/#budgetbottombar), [BudgetModal](/components/module-feature-budgets/#budgetmodal), [ReorderButton](/components/module-shared-ui-common/#reorderbutton)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes — uses `Icon`

Built from Material 3 components and theme tokens; no migration needed.
