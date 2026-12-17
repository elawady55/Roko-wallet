---
title: "shared/ui/common"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [AccountModal](#accountmodal) | ✅ Yes | 👁️ Yes | — |
| [AddOrEditTagModal](#addoredittagmodal) | 🟡 Partly | — | — |
| [AddTagButton](#addtagbutton) | ✅ Yes | — | ✓ |
| [AmountModal](#amountmodal) | 🟡 Partly | 👁️ Yes | — |
| [AmountCurrency (common)](#amountcurrency-common) | ✅ Yes | — | ✓ |
| [AmountInput](#amountinput) | ✅ Yes | — | — |
| [AmountKeyboard](#amountkeyboard) | 🟡 Partly | — | — |
| [CircleNumberButton](#circlenumberbutton) | ✅ Yes | — | ✓ |
| [KeypadCircleButton](#keypadcirclebutton) | 🟡 Partly | — | ✓ |
| [BalanceRowMedium](#balancerowmedium) | ✅ Yes | 👁️ Yes | ✓ |
| [BalanceRowMini](#balancerowmini) | ✅ Yes | 👁️ Yes | ✓ |
| [BalanceRow](#balancerow) | 🟡 Partly | 👁️ Yes | ✓ |
| [CalculatorModal](#calculatormodal) | 🟡 Partly | 👁️ Yes | — |
| [CategoryModal](#categorymodal) | ✅ Yes | 👁️ Yes | — |
| [IconNameRow](#iconnamerow) | 🟡 Partly | — | ✓ |
| [ChooseIconModal](#chooseiconmodal) | 🟡 Partly | 👁️ Yes | — |
| [ChoosePeriodModal](#chooseperiodmodal) | 🟡 Partly | 👁️ Yes | — |
| [CurrencyModal](#currencymodal) | ✅ Yes | — | — |
| [CurrencyPicker](#currencypicker) | 🟡 Partly | 👁️ Yes | ✓ |
| [IncomeExpensesCards](#incomeexpensescards) | 🟡 Partly | — | ✓ |
| [IntervalPickerRow](#intervalpickerrow) | ✅ Yes | 👁️ Yes | ✓ |
| [ItemStatisticToolbar](#itemstatistictoolbar) | 🟡 Partly | — | ✓ |
| [IvyColorPicker](#ivycolorpicker) | 🟡 Partly | — | ✓ |
| [ModalAmountSection](#modalamountsection) | ✅ Yes | — | ✓ |
| [PeriodSelector](#periodselector) | 🟡 Partly | 👁️ Yes | ✓ |
| [ReorderButton](#reorderbutton) | ✅ Yes | — | ✓ |
| [ShowTagModal](#showtagmodal) | 🟡 Partly | — | — |
| [Category](#category) | 🟡 Partly | 👁️ Yes | ✓ |
| [ChangeTransactionTypeModal](#changetransactiontypemodal) | 🟡 Partly | 👁️ Yes | — |
| [ChooseCategoryModal](#choosecategorymodal) | 🟡 Partly | 👁️ Yes | — |
| [AddNewButton](#addnewbutton) | ✅ Yes | — | ✓ |
| [Description](#description) | ✅ Yes | 👁️ Yes | ✓ |
| [DueDate](#duedate) | ✅ Yes | 👁️ Yes | ✓ |
| [EditBottomSheet](#editbottomsheet) | 🟡 Partly | 👁️ Yes | ✓ |
| [Title](#title) | 🟡 Partly | 👁️ Yes | ✓ |
| [Toolbar](#toolbar) | 🟡 Partly | — | ✓ |
| [TransactionDateTime](#transactiondatetime) | 🟡 Partly | 👁️ Yes | ✓ |
| [HistoryDateDivider](#historydatedivider) | 🟡 Partly | 👁️ Yes | ✓ |
| [TransactionCard](#transactioncard) | 🟡 Partly | 👁️ Yes | ✓ |
| [CategoryBadgeDisplay](#categorybadgedisplay) | 🟡 Partly | — | — |
| [TypeAmountCurrency](#typeamountcurrency) | 🟡 Partly | — | ✓ |
| [SectionDivider](#sectiondivider) | 🟡 Partly | 👁️ Yes | ✓ |

## AccountModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AccountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AccountModal.kt#L54) (line 54)

**`@Preview`:** 👁️ `Preview` (AccountModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to create or edit an account (name, balance, currency, color, icon).

**Depends on:** [AmountModal](/components/module-shared-ui-common/#amountmodal), [CheckboxWithText](/components/module-shared-ui-core/#checkboxwithtext), [CurrencyModal](/components/module-shared-ui-common/#currencymodal), [IconNameRow](/components/module-shared-ui-common/#iconnamerow), [IvyColorPicker](/components/module-shared-ui-common/#ivycolorpicker), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [MainScreen](/components/module-feature-main/#mainscreen), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ✅ Yes — uses `Surface`

Built from Material 3 components and theme tokens; no migration needed.

## AddOrEditTagModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AddOrEditTagModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AddOrEditTagModal.kt#L47) (line 47)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to create, rename or delete a tag.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [IvyTextField](/components/module-shared-ui-core/#ivytextfield), [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton), [ModalTitle](/components/module-shared-ui-core/#modaltitle)

**Used by:** [ShowTagModal](/components/module-shared-ui-common/#showtagmodal)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## AddTagButton

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AddTagButton.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AddTagButton.kt#L16) (line 16)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AddTagButton, light theme](images/AddTagButton.png) | ![AddTagButton, dark theme](images/AddTagButton-dark.png) |

**Responsibilities:** Button on the transaction editor showing selected tags or 'Add tags'.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [TagFilter](/components/module-feature-reports/#tagfilter)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## AmountModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L58) (line 58)

**`@Preview`:** 👁️ `Preview` (AmountModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to enter an amount, with calculator access.

**Depends on:** [AmountCurrency (common)](/components/module-shared-ui-common/#amountcurrency-common), [AmountInput](/components/module-shared-ui-common/#amountinput), [CalculatorModal](/components/module-shared-ui-common/#calculatormodal), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [KeypadCircleButton](/components/module-shared-ui-common/#keypadcirclebutton)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [BudgetModal](/components/module-feature-budgets/#budgetmodal), [BufferModal](/components/module-feature-home/#buffermodal), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hardcoded `fontSize`.** Use a `MaterialTheme.typography` style (e.g. `displaySmall`, `headlineMedium`) instead of a fixed size.

## AmountCurrency (common)

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L168) (line 168)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AmountCurrency, light theme](images/AmountCurrency-common.png) | ![AmountCurrency, dark theme](images/AmountCurrency-common-dark.png) |

**Responsibilities:** Large amount with its currency code, shown at the top of the amount modal.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AmountModal](/components/module-shared-ui-common/#amountmodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## AmountInput

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L199) (line 199)

**`@Preview`:** none

_No image: Uses `AmountKeyboard`, which reads a Hilt entry point from the composition, so it only renders inside the running app._

**Responsibilities:** Amount display plus numeric keypad used by the amount modal.

**Depends on:** [AmountKeyboard](/components/module-shared-ui-common/#amountkeyboard)

**Used by:** [AmountModal](/components/module-shared-ui-common/#amountmodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## AmountKeyboard

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L284) (line 284)

**`@Preview`:** none

_No image: Uses `AmountKeyboard`, which reads a Hilt entry point from the composition, so it only renders inside the running app._

**Responsibilities:** Numeric keypad (digits, decimal point, backspace) with optional extra keys; layout follows the user's keyboard setting.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [CircleNumberButton](/components/module-shared-ui-common/#circlenumberbutton), [KeypadCircleButton](/components/module-shared-ui-common/#keypadcirclebutton)

**Used by:** [AmountInput](/components/module-shared-ui-common/#amountinput), [CalculatorModal](/components/module-shared-ui-common/#calculatormodal)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Reads a Hilt entry point inside the composable.** Pass the keyboard layout in as a parameter so previews and tests can render it.

## CircleNumberButton

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L410) (line 410)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![CircleNumberButton, light theme](images/CircleNumberButton.png) | ![CircleNumberButton, dark theme](images/CircleNumberButton-dark.png) |

**Responsibilities:** One digit key of the amount keypad.

**Depends on:** [KeypadCircleButton](/components/module-shared-ui-common/#keypadcirclebutton)

**Used by:** [AmountKeyboard](/components/module-shared-ui-common/#amountkeyboard)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## KeypadCircleButton

**File:** [`shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/AmountModal.kt#L431) (line 431)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![KeypadCircleButton, light theme](images/KeypadCircleButton.png) | ![KeypadCircleButton, dark theme](images/KeypadCircleButton-dark.png) |

**Responsibilities:** Round keypad button with text (digit or operator).

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AmountKeyboard](/components/module-shared-ui-common/#amountkeyboard), [AmountModal](/components/module-shared-ui-common/#amountmodal), [CalculatorModal](/components/module-shared-ui-common/#calculatormodal), [CircleNumberButton](/components/module-shared-ui-common/#circlenumberbutton)

**Material 3:** 🟡 Partly — uses `Surface`

**Migration plan:**

- **Hardcoded `fontSize`.** Use a `MaterialTheme.typography` style (e.g. `displaySmall`, `headlineMedium`) instead of a fixed size.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## BalanceRowMedium

**File:** [`shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt#L25) (line 25)

**`@Preview`:** 👁️ `Preview_Medium` (BalanceRow.kt)

| Light | Dark |
|---|---|
| ![BalanceRowMedium, light theme](images/BalanceRowMedium.png) | ![BalanceRowMedium, dark theme](images/BalanceRowMedium-dark.png) |

**Responsibilities:** Medium-size balance (amount + currency).

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow)

**Used by:** [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BalanceRowMini

**File:** [`shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt#L53) (line 53)

**`@Preview`:** 👁️ `Preview_Mini` (BalanceRow.kt)

| Light | Dark |
|---|---|
| ![BalanceRowMini, light theme](images/BalanceRowMini.png) | ![BalanceRowMini, dark theme](images/BalanceRowMini-dark.png) |

**Responsibilities:** Small balance (amount + currency).

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow)

**Used by:** [AccountsTab](/components/module-feature-accounts/#accountstab), [HomeHeader](/components/module-feature-home/#homeheader), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BalanceRow

**File:** [`shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/BalanceRow.kt#L83) (line 83)

**`@Preview`:** 👁️ `Preview_Default` (BalanceRow.kt)

| Light | Dark |
|---|---|
| ![BalanceRow, light theme](images/BalanceRow.png) | ![BalanceRow, dark theme](images/BalanceRow-dark.png) |

**Responsibilities:** Large balance with separate integer/decimal parts and currency; can hide the amount.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AccountsTab](/components/module-feature-accounts/#accountstab), [BalanceRowMedium](/components/module-shared-ui-common/#balancerowmedium), [BalanceRowMini](/components/module-shared-ui-common/#balancerowmini), [BalanceScreen](/components/module-feature-balance/#balancescreen), [CashFlowInfo](/components/module-feature-home/#cashflowinfo), [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [LoansScreen](/components/module-feature-loans/#loansscreen), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [ReportScreen](/components/module-feature-reports/#reportscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded `fontSize`.** Use a `MaterialTheme.typography` style (e.g. `displaySmall`, `headlineMedium`) instead of a fixed size.

## CalculatorModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/CalculatorModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/CalculatorModal.kt#L34) (line 34)

**`@Preview`:** 👁️ `Preview` (CalculatorModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet calculator that returns the result as an amount.

**Depends on:** [AmountKeyboard](/components/module-shared-ui-common/#amountkeyboard), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [KeypadCircleButton](/components/module-shared-ui-common/#keypadcirclebutton)

**Used by:** [AmountModal](/components/module-shared-ui-common/#amountmodal)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## CategoryModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/CategoryModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/CategoryModal.kt#L59) (line 59)

**`@Preview`:** 👁️ `PreviewCategoryModal` (CategoryModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to create or edit a category (name, color, icon).

**Depends on:** [ChooseIconModal](/components/module-shared-ui-common/#chooseiconmodal), [IconNameRow](/components/module-shared-ui-common/#iconnamerow), [IvyColorPicker](/components/module-shared-ui-common/#ivycolorpicker), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet)

**Used by:** [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## IconNameRow

**File:** [`shared/ui/common/src/main/java/com/ivy/common/CategoryModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/CategoryModal.kt#L156) (line 156)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IconNameRow, light theme](images/IconNameRow.png) | ![IconNameRow, dark theme](images/IconNameRow-dark.png) |

**Responsibilities:** Row with an item's icon (tap to change) and its name text field.

**Depends on:** [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [IvyTextField](/components/module-shared-ui-core/#ivytextfield)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [LoanModal](/components/module-feature-loans/#loanmodal)

**Material 3:** 🟡 Partly — uses `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## ChooseIconModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/ChooseIconModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/ChooseIconModal.kt#L49) (line 49)

**`@Preview`:** 👁️ `Preview` (ChooseIconModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet grid to pick an icon for an account or category.

**Depends on:** [ItemIconS](/components/module-shared-ui-core/#itemicons)

**Used by:** [CategoryModal](/components/module-shared-ui-common/#categorymodal), [LoanModal](/components/module-feature-loans/#loanmodal)

**Material 3:** 🟡 Partly — uses `Button`, `HorizontalDivider`, `ModalBottomSheet`, `Surface`, `TextButton`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## ChoosePeriodModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/ChoosePeriodModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/ChoosePeriodModal.kt#L90) (line 90)

**`@Preview`:** 👁️ `Preview_MonthSelected` (ChoosePeriodModal.kt), `Preview_LastN` (ChoosePeriodModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to choose the period: a month, a date range or the last N days/weeks/months.

**Depends on:** [IntervalPickerRow](/components/module-shared-ui-common/#intervalpickerrow)

**Used by:** [BalanceScreen](/components/module-feature-balance/#balancescreen), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [HomeUi](/components/module-feature-home/#homeui), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly — uses `Button`, `FilterChip`, `HorizontalDivider`, `Icon`, `IconButton`, `ModalBottomSheet`, `OutlinedCard`, `TextButton`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## CurrencyModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/CurrencyModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/CurrencyModal.kt#L37) (line 37)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet wrapping CurrencyPicker to choose a currency.

**Depends on:** [CurrencyPicker](/components/module-shared-ui-common/#currencypicker)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [HomeUi](/components/module-feature-home/#homeui), [LoanModal](/components/module-feature-loans/#loanmodal), [SettingsScreen](/components/module-feature-settings/#settingsscreen)

**Material 3:** ✅ Yes — uses `Button`, `ModalBottomSheet`, `TextButton`

Built from Material 3 components and theme tokens; no migration needed.

## CurrencyPicker

**File:** [`shared/ui/common/src/main/java/com/ivy/common/CurrencyPicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/CurrencyPicker.kt#L52) (line 52)

**`@Preview`:** 👁️ `Preview` (CurrencyPicker.kt)

| Light | Dark |
|---|---|
| ![CurrencyPicker, light theme](images/CurrencyPicker.png) | ![CurrencyPicker, dark theme](images/CurrencyPicker-dark.png) |

**Responsibilities:** Searchable list of currencies with the selected one highlighted.

**Depends on:** [IvySearchField](/components/module-shared-ui-core/#ivysearchfield)

**Used by:** [CurrencyModal](/components/module-shared-ui-common/#currencymodal), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency)

**Material 3:** 🟡 Partly — uses `Card`, `Icon`, `ListItem`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## IncomeExpensesCards

**File:** [`shared/ui/common/src/main/java/com/ivy/common/IncomeExpenseCards.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/IncomeExpenseCards.kt#L36) (line 36)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IncomeExpensesCards, light theme](images/IncomeExpensesCards.png) | ![IncomeExpensesCards, dark theme](images/IncomeExpensesCards-dark.png) |

**Responsibilities:** Two cards with income and expenses for a period, optionally with add buttons.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [ReportScreen](/components/module-feature-reports/#reportscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly — uses `Card`

**Migration plan:**

- **Hardcoded `fontSize`.** Use a `MaterialTheme.typography` style (e.g. `displaySmall`, `headlineMedium`) instead of a fixed size.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## IntervalPickerRow

**File:** [`shared/ui/common/src/main/java/com/ivy/common/IntervalPickerRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/IntervalPickerRow.kt#L36) (line 36)

**`@Preview`:** 👁️ `Preview` (IntervalPickerRow.kt)

| Light | Dark |
|---|---|
| ![IntervalPickerRow, light theme](images/IntervalPickerRow.png) | ![IntervalPickerRow, dark theme](images/IntervalPickerRow-dark.png) |

**Responsibilities:** Number field plus interval type (day/week/month/year) selector for repeat rules.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [RecurringRuleModal](/components/module-feature-planned-payments/#recurringrulemodal)

**Material 3:** ✅ Yes — uses `OutlinedTextField`, `SegmentedButton`, `SingleChoiceSegmentedButtonRow`

Built from Material 3 components and theme tokens; no migration needed.

## ItemStatisticToolbar

**File:** [`shared/ui/common/src/main/java/com/ivy/common/ItemStatisticToolbar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/ItemStatisticToolbar.kt#L24) (line 24)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ItemStatisticToolbar, light theme](images/ItemStatisticToolbar.png) | ![ItemStatisticToolbar, dark theme](images/ItemStatisticToolbar-dark.png) |

**Responsibilities:** Toolbar on account/category detail with edit and delete buttons.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## IvyColorPicker

**File:** [`shared/ui/common/src/main/java/com/ivy/common/IvyColorPicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/IvyColorPicker.kt#L32) (line 32)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IvyColorPicker, light theme](images/IvyColorPicker.png) | ![IvyColorPicker, dark theme](images/IvyColorPicker-dark.png) |

**Responsibilities:** Horizontal list of color swatches to pick an item color.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [LoanModal](/components/module-feature-loans/#loanmodal)

**Material 3:** 🟡 Partly — uses `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## ModalAmountSection

**File:** [`shared/ui/common/src/main/java/com/ivy/common/IvyModalDomainComponents.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/IvyModalDomainComponents.kt#L22) (line 22)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalAmountSection, light theme](images/ModalAmountSection.png) | ![ModalAmountSection, dark theme](images/ModalAmountSection-dark.png) |

**Responsibilities:** Labelled amount block inside a modal; tap to open the amount modal.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [BudgetModal](/components/module-feature-budgets/#budgetmodal), [BufferModal](/components/module-feature-home/#buffermodal), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal)

**Material 3:** ✅ Yes — uses `HorizontalDivider`, `Surface`

Built from Material 3 components and theme tokens; no migration needed.

## PeriodSelector

**File:** [`shared/ui/common/src/main/java/com/ivy/common/PeriodSelector.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/PeriodSelector.kt#L35) (line 35)

**`@Preview`:** 👁️ `Preview` (PeriodSelector.kt)

| Light | Dark |
|---|---|
| ![PeriodSelector, light theme](images/PeriodSelector.png) | ![PeriodSelector, dark theme](images/PeriodSelector-dark.png) |

**Responsibilities:** Previous/next arrows with the current period name, tap to choose another period.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [BalanceScreen](/components/module-feature-balance/#balancescreen)

**Material 3:** 🟡 Partly — uses `Icon`, `IconButton`, `OutlinedCard`, `TextButton`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## ReorderButton

**File:** [`shared/ui/common/src/main/java/com/ivy/common/ReorderModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/ReorderModal.kt#L164) (line 164)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ReorderButton, light theme](images/ReorderButton.png) | ![ReorderButton, dark theme](images/ReorderButton-dark.png) |

**Responsibilities:** Icon button that opens a reorder mode for a list.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AccountsTab](/components/module-feature-accounts/#accountstab), [BudgetScreen](/components/module-feature-budgets/#budgetscreen), [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [LoansScreen](/components/module-feature-loans/#loansscreen)

**Material 3:** ✅ Yes — uses `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## ShowTagModal

**File:** [`shared/ui/common/src/main/java/com/ivy/common/ShowTagModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/common/ShowTagModal.kt#L60) (line 60)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to search, select, add and edit tags for a transaction or filter.

**Depends on:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [IvySearchField](/components/module-shared-ui-core/#ivysearchfield), [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton), [ModalTitle](/components/module-shared-ui-core/#modaltitle), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [FilterOverlay](/components/module-feature-reports/#filteroverlay)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## Category

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/Category.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/Category.kt#L19) (line 19)

**`@Preview`:** 👁️ `PreviewChooseCategoryModal` (ChooseCategoryModal.kt)

| Light | Dark |
|---|---|
| ![Category, light theme](images/Category.png) | ![Category, dark theme](images/Category-dark.png) |

**Responsibilities:** Transaction editor field showing the chosen category, or a button to choose one.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).

## ChangeTransactionTypeModal

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/ChangeTransactionTypeModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/ChangeTransactionTypeModal.kt#L40) (line 40)

**`@Preview`:** 👁️ `Preview` (ChangeTransactionTypeModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to switch a transaction between income, expense and transfer.

**Depends on:** [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [ModalSet](/components/module-shared-ui-core/#modalset), [ModalTitle](/components/module-shared-ui-core/#modaltitle)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ChooseCategoryModal

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/ChooseCategoryModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/ChooseCategoryModal.kt#L57) (line 57)

**`@Preview`:** 👁️ `PreviewChooseCategoryModal` (ChooseCategoryModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet grid of categories to pick from, with 'add new'.

**Depends on:** [AddNewButton](/components/module-shared-ui-common/#addnewbutton), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Surface`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## AddNewButton

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/ChooseCategoryModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/ChooseCategoryModal.kt#L242) (line 242)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AddNewButton, light theme](images/AddNewButton.png) | ![AddNewButton, dark theme](images/AddNewButton-dark.png) |

**Responsibilities:** 'Add new' button used in category and suggestion lists.

**Depends on:** [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## Description

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/Description.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/Description.kt#L21) (line 21)

**`@Preview`:** 👁️ `PreviewDescription_Empty` (Description.kt), `PreviewDescription_withText` (Description.kt)

| Light | Dark |
|---|---|
| ![Description, light theme](images/Description.png) | ![Description, dark theme](images/Description-dark.png) |

**Responsibilities:** Transaction editor field for the description (add or show/edit).

**Depends on:** [AddPrimaryAttributeButton](/components/module-shared-ui-core/#addprimaryattributebutton), [PrimaryAttributeColumn](/components/module-shared-ui-core/#primaryattributecolumn)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## DueDate

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/DueDate.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/DueDate.kt#L28) (line 28)

**`@Preview`:** 👁️ `Preview_OneTime` (DueDate.kt)

| Light | Dark |
|---|---|
| ![DueDate, light theme](images/DueDate.png) | ![DueDate, dark theme](images/DueDate-dark.png) |

**Responsibilities:** Transaction editor field showing the due date of a planned transaction.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** ✅ Yes — uses `Icon`, `Surface`

Built from Material 3 components and theme tokens; no migration needed.

## EditBottomSheet

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/EditBottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/EditBottomSheet.kt#L94) (line 94)

**`@Preview`:** 👁️ `Preview` (EditBottomSheet.kt), `Preview_Transfer` (EditBottomSheet.kt)

| Light | Dark |
|---|---|
| ![EditBottomSheet, light theme](images/EditBottomSheet.png) | ![EditBottomSheet, dark theme](images/EditBottomSheet-dark.png) |

**Responsibilities:** Draggable bottom sheet of the transaction editor: account chips, amount and the save button.

**Depends on:** [AmountModal](/components/module-shared-ui-common/#amountmodal), [BalanceRow](/components/module-shared-ui-common/#balancerow), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton), [SelectableChip](/components/module-shared-ui-core/#selectablechip)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## Title

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/Title.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/Title.kt#L38) (line 38)

**`@Preview`:** 👁️ `PreviewTitleWithSuggestions` (Title.kt)

| Light | Dark |
|---|---|
| ![Title, light theme](images/Title.png) | ![Title, dark theme](images/Title-dark.png) |

**Responsibilities:** Transaction title text field with title suggestions.

**Depends on:** [IvyTextField](/components/module-shared-ui-core/#ivytextfield)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## Toolbar

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/Toolbar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/Toolbar.kt#L32) (line 32)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![Toolbar, light theme](images/Toolbar.png) | ![Toolbar, dark theme](images/Toolbar-dark.png) |

**Responsibilities:** Transaction editor top bar: back, change type, duplicate and delete.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## TransactionDateTime

**File:** [`shared/ui/common/src/main/java/com/ivy/transactioneditor/TransactionDateTime.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactioneditor/TransactionDateTime.kt#L31) (line 31)

**`@Preview`:** 👁️ `Preview` (TransactionDateTime.kt)

| Light | Dark |
|---|---|
| ![TransactionDateTime, light theme](images/TransactionDateTime.png) | ![TransactionDateTime, dark theme](images/TransactionDateTime-dark.png) |

**Responsibilities:** Transaction editor row with the date and time, each tappable to change.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## HistoryDateDivider

**File:** [`shared/ui/common/src/main/java/com/ivy/transactionlist/HistoryDateDivider.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactionlist/HistoryDateDivider.kt#L28) (line 28)

**`@Preview`:** 👁️ `Preview_Today` (HistoryDateDivider.kt), `Preview_Yesterday` (HistoryDateDivider.kt), `Preview_OneYear_Ago` (HistoryDateDivider.kt)

| Light | Dark |
|---|---|
| ![HistoryDateDivider, light theme](images/HistoryDateDivider.png) | ![HistoryDateDivider, dark theme](images/HistoryDateDivider-dark.png) |

**Responsibilities:** Date header in the transaction history with that day's income/expenses.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## TransactionCard

**File:** [`shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt#L93) (line 93)

**`@Preview`:** 👁️ `PreviewUpcomingExpense` (TransactionCard.kt), `PreviewUpcomingExpenseBadgeSecondRow` (TransactionCard.kt), `PreviewOverdueExpense` (TransactionCard.kt), `PreviewNormalExpense` (TransactionCard.kt), `PreviewIncome` (TransactionCard.kt), `PreviewTransfer` (TransactionCard.kt), `PreviewTransfer_differentCurrency` (TransactionCard.kt)

| Light | Dark |
|---|---|
| ![TransactionCard, light theme](images/TransactionCard.png) | ![TransactionCard, dark theme](images/TransactionCard-dark.png) |

**Responsibilities:** Card for one transaction: category and account badges, title, amount, and pay/skip buttons for planned ones.

**Depends on:** [CategoryBadgeDisplay](/components/module-shared-ui-common/#categorybadgedisplay), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton), [TypeAmountCurrency](/components/module-shared-ui-common/#typeamountcurrency)

**Material 3:** 🟡 Partly — uses `Card`, `Icon`, `Surface`

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## CategoryBadgeDisplay

**File:** [`shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt#L365) (line 365)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Category badge on a transaction card; opens the category's transactions.

**Depends on:** [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon)

**Used by:** [TransactionCard](/components/module-shared-ui-common/#transactioncard)

**Material 3:** 🟡 Partly — uses `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## TypeAmountCurrency

**File:** [`shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionCard.kt#L556) (line 556)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![TypeAmountCurrency, light theme](images/TypeAmountCurrency.png) | ![TypeAmountCurrency, dark theme](images/TypeAmountCurrency-dark.png) |

**Responsibilities:** Icon for the transaction type plus the amount and currency, colored by type.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [PlannedPaymentCard](/components/module-feature-planned-payments/#plannedpaymentcard), [TransactionCard](/components/module-shared-ui-common/#transactioncard)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## SectionDivider

**File:** [`shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionSectionDivider.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/common/src/main/java/com/ivy/transactionlist/TransactionSectionDivider.kt#L35) (line 35)

**`@Preview`:** 👁️ `Preview_Income_Expenses` (TransactionSectionDivider.kt), `Preview_Expenses` (TransactionSectionDivider.kt), `Preview_Income` (TransactionSectionDivider.kt)

| Light | Dark |
|---|---|
| ![SectionDivider, light theme](images/SectionDivider.png) | ![SectionDivider, dark theme](images/SectionDivider-dark.png) |

**Responsibilities:** Collapsible section header (e.g. Upcoming/Overdue) with its income/expenses.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
