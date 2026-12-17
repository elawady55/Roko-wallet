---
title: "feature/loans"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [DateTimeRow](#datetimerow) | ✅ Yes | — | ✓ |
| [LoanModal](#loanmodal) | ✅ Yes | 👁️ Yes | — |
| [LoanProgressBar](#loanprogressbar) | 🟡 Partly | — | ✓ |
| [LoanRecordModal](#loanrecordmodal) | 🟡 Partly | 👁️ Yes | — |
| [LoanBottomBar](#loanbottombar) | ❌ No | 👁️ Yes | ✓ |
| [LoansScreen](#loansscreen) | 🟡 Partly | — | ✓ |
| [LoanScreenUiTest](#loanscreenuitest) | ➖ Not applicable | — | ✓ |
| [LoanDetailsScreen](#loandetailsscreen) | ✅ Yes | — | ✓ |
| [LoanDetailScreenUiTest](#loandetailscreenuitest) | ➖ Not applicable | — | ✓ |

## DateTimeRow

**File:** [`feature/loans/src/main/java/com/ivy/loans/DateTimeRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/DateTimeRow.kt#L17) (line 17)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DateTimeRow, light theme](images/DateTimeRow.png) | ![DateTimeRow, dark theme](images/DateTimeRow-dark.png) |

**Responsibilities:** Row showing a loan record's date and time, each tappable to edit.

**Depends on:** [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## LoanModal

**File:** [`feature/loans/src/main/java/com/ivy/loans/LoanModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/LoanModal.kt#L81) (line 81)

**`@Preview`:** 👁️ `Preview` (LoanModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to create or edit a loan (name, type, amount, currency, color, icon, account).

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AmountModal](/components/module-shared-ui-common/#amountmodal), [CheckboxWithText](/components/module-shared-ui-core/#checkboxwithtext), [ChooseIconModal](/components/module-shared-ui-common/#chooseiconmodal), [CurrencyModal](/components/module-shared-ui-common/#currencymodal), [DateTimeRow](/components/module-feature-loans/#datetimerow), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [IconNameRow](/components/module-shared-ui-common/#iconnamerow), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [IvyColorPicker](/components/module-shared-ui-common/#ivycolorpicker), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton), [SelectableChip](/components/module-shared-ui-core/#selectablechip)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [LoansScreen](/components/module-feature-loans/#loansscreen)

**Material 3:** ✅ Yes — uses `OutlinedTextField`, `SegmentedButton`, `SingleChoiceSegmentedButtonRow`

Built from Material 3 components and theme tokens; no migration needed.

## LoanProgressBar

**File:** [`feature/loans/src/main/java/com/ivy/loans/LoanProgressBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/LoanProgressBar.kt#L12) (line 12)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LoanProgressBar, light theme](images/LoanProgressBar.png) | ![LoanProgressBar, dark theme](images/LoanProgressBar-dark.png) |

**Responsibilities:** Progress bar showing how much of a loan has been paid back.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [LoansScreen](/components/module-feature-loans/#loansscreen)

**Material 3:** 🟡 Partly — uses `LinearProgressIndicator`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## LoanRecordModal

**File:** [`feature/loans/src/main/java/com/ivy/loans/LoanRecordModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/LoanRecordModal.kt#L76) (line 76)

**`@Preview`:** 👁️ `Preview` (LoanRecordModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to add or edit a loan payment record.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AmountModal](/components/module-shared-ui-common/#amountmodal), [CheckboxWithText](/components/module-shared-ui-core/#checkboxwithtext), [DateTimeRow](/components/module-feature-loans/#datetimerow), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet), [ModalAmountSection](/components/module-shared-ui-common/#modalamountsection), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton), [SelectableChip](/components/module-shared-ui-core/#selectablechip)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen)

**Material 3:** 🟡 Partly — uses `FilterChip`, `Icon`, `IconButton`, `OutlinedTextField`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## LoanBottomBar

**File:** [`feature/loans/src/main/java/com/ivy/loans/loan/LoanBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loan/LoanBottomBar.kt#L51) (line 51)

**`@Preview`:** 👁️ `PreviewTabularBottomBar` (LoanBottomBar.kt)

| Light | Dark |
|---|---|
| ![LoanBottomBar, light theme](images/LoanBottomBar.png) | ![LoanBottomBar, dark theme](images/LoanBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the Loans screen: back, tabs (pending/completed) and 'Add loan'.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [LoansScreen](/components/module-feature-loans/#loansscreen)

**Material 3:** ❌ No — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## LoansScreen

**File:** [`feature/loans/src/main/java/com/ivy/loans/loan/LoansScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loan/LoansScreen.kt#L69) (line 69)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LoansScreen, light theme](../../../../../feature/loans/src/test/snapshots/images/com.ivy.loans_LoanScreenPaparazziTest_snapshot_loanScreen_composable%5BLight%5D.png) | ![LoansScreen, dark theme](../../../../../feature/loans/src/test/snapshots/images/com.ivy.loans_LoanScreenPaparazziTest_snapshot_loanScreen_composable%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Loans screen: list of loans with their progress.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [LoanBottomBar](/components/module-feature-loans/#loanbottombar), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanProgressBar](/components/module-feature-loans/#loanprogressbar), [ReorderButton](/components/module-shared-ui-common/#reorderbutton)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## LoanScreenUiTest

**File:** [`feature/loans/src/main/java/com/ivy/loans/loan/LoansScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loan/LoansScreen.kt#L498) (line 498)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LoanScreenUiTest, light theme](../../../../../feature/loans/src/test/snapshots/images/com.ivy.loans_LoanScreenPaparazziTest_snapshot_loanScreen_composable%5BLight%5D.png) | ![LoanScreenUiTest, dark theme](../../../../../feature/loans/src/test/snapshots/images/com.ivy.loans_LoanScreenPaparazziTest_snapshot_loanScreen_composable%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Loans screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## LoanDetailsScreen

**File:** [`feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsScreen.kt#L92) (line 92)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LoanDetailsScreen, light theme](images/LoanDetailsScreen.png) | ![LoanDetailsScreen, dark theme](images/LoanDetailsScreen-dark.png) |

**Responsibilities:** Loan details: amounts, progress, records and edit/delete actions.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [ItemStatisticToolbar](/components/module-shared-ui-common/#itemstatistictoolbar), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanProgressBar](/components/module-feature-loans/#loanprogressbar), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [ProgressDialog](/components/module-shared-ui-core/#progressdialog), [StatusBarDarkText](/components/module-shared-ui-core/#statusbardarktext), [TypeAmountCurrency](/components/module-shared-ui-common/#typeamountcurrency)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes — uses `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## LoanDetailScreenUiTest

**File:** [`feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsScreen.kt#L980) (line 980)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LoanDetailScreenUiTest, light theme](images/LoanDetailsScreen.png) | ![LoanDetailScreenUiTest, dark theme](images/LoanDetailsScreen-dark.png) |

**Responsibilities:** Screenshot-test hook for the Loan details screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
