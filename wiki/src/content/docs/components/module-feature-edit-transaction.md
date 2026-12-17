---
title: "feature/edit-transaction"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [CustomExchangeRateCard](#customexchangeratecard) | 🟡 Partly | 👁️ Yes | ✓ |
| [EditTransactionScreen](#edittransactionscreen) | ✅ Yes | 👁️ Yes | — |
| [EditTransactionScreenUiTest](#edittransactionscreenuitest) | ➖ Not applicable | — | — |

## CustomExchangeRateCard

**File:** [`feature/edit-transaction/src/main/java/com/ivy/transaction/CustomExchangeRateCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/edit-transaction/src/main/java/com/ivy/transaction/CustomExchangeRateCard.kt#L32) (line 32)

**`@Preview`:** 👁️ `Preview_OneTime` (CustomExchangeRateCard.kt)

| Light | Dark |
|---|---|
| ![CustomExchangeRateCard, light theme](images/CustomExchangeRateCard.png) | ![CustomExchangeRateCard, dark theme](images/CustomExchangeRateCard-dark.png) |

**Responsibilities:** Card in the transaction editor showing (and letting the user edit) the exchange rate between two currencies.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Card`, `Icon`, `IconButton`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## EditTransactionScreen

**File:** [`feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionScreen.kt#L90) (line 90)

**`@Preview`:** 👁️ `Preview` (EditTransactionScreen.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Transaction editor screen: title, category, description, date, tags, amount and account.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AddPrimaryAttributeButton](/components/module-shared-ui-core/#addprimaryattributebutton), [AddTagButton](/components/module-shared-ui-common/#addtagbutton), [AmountModal](/components/module-shared-ui-common/#amountmodal), [Category](/components/module-shared-ui-common/#category), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal), [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal), [CustomExchangeRateCard](/components/module-feature-edit-transaction/#customexchangeratecard), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [Description](/components/module-shared-ui-common/#description), [DueDate](/components/module-shared-ui-common/#duedate), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [ModalAdd](/components/module-shared-ui-core/#modaladd), [ModalCheck](/components/module-shared-ui-core/#modalcheck), [ModalSave](/components/module-shared-ui-core/#modalsave), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [ProgressDialog](/components/module-shared-ui-core/#progressdialog), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [TextInputSheet](/components/module-shared-ui-core/#textinputsheet), [Title](/components/module-shared-ui-common/#title), [Toolbar](/components/module-shared-ui-common/#toolbar), [TransactionDateTime](/components/module-shared-ui-common/#transactiondatetime)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## EditTransactionScreenUiTest

**File:** [`feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionScreen.kt#L702) (line 702)

**`@Preview`:** none

_No image: Uses `AmountKeyboard`, which reads a Hilt entry point from the composition, so it only renders inside the running app._

**Responsibilities:** Screenshot-test hook for the transaction editor.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
