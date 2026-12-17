---
title: "shared/ui/core"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [IvyMaterial3Theme](#ivymaterial3theme) | ✅ Yes | — | — |
| [IvyAppContent](#ivyappcontent) | ➖ Not applicable | — | — |
| [StatusBarDarkText](#statusbardarktext) | ➖ Not applicable | — | — |
| [AmountCurrency (core)](#amountcurrency-core) | ✅ Yes | — | ✓ |
| [AddPrimaryAttributeButton](#addprimaryattributebutton) | ✅ Yes | — | ✓ |
| [PrimaryAttributeColumn](#primaryattributecolumn) | ✅ Yes | — | ✓ |
| [BackActionsBar](#backactionsbar) | ✅ Yes | — | ✓ |
| [BackButton](#backbutton) | ✅ Yes | — | ✓ |
| [BottomFade](#bottomfade) | 🟡 Partly | — | — |
| [IvyBottomSheet](#ivybottomsheet) | ✅ Yes | — | — |
| [ModalDynamicPrimaryAction](#modaldynamicprimaryaction) | ✅ Yes | — | ✓ |
| [ModalSet](#modalset) | ✅ Yes | — | ✓ |
| [ModalCheck](#modalcheck) | ✅ Yes | — | ✓ |
| [ModalSave](#modalsave) | ✅ Yes | — | ✓ |
| [ModalAdd](#modaladd) | ✅ Yes | — | ✓ |
| [ModalNegativeButton](#modalnegativebutton) | 🟡 Partly | — | ✓ |
| [ModalPositiveButton](#modalpositivebutton) | 🟡 Partly | — | ✓ |
| [ModalDelete](#modaldelete) | ❌ No | — | ✓ |
| [ModalTitle](#modaltitle) | ✅ Yes | — | ✓ |
| [ModalSkip](#modalskip) | ✅ Yes | — | ✓ |
| [PrimaryButton](#primarybutton) | ✅ Yes | — | ✓ |
| [SecondaryButton](#secondarybutton) | ✅ Yes | — | ✓ |
| [CircleIconButton](#circleiconbutton) | 🟡 Partly | — | ✓ |
| [CheckboxWithText](#checkboxwithtext) | 🟡 Partly | — | ✓ |
| [SelectableChip](#selectablechip) | 🟡 Partly | — | ✓ |
| [DeleteDialog](#deletedialog) | 🟡 Partly | — | ✓ |
| [DeleteConfirmationDialog](#deleteconfirmationdialog) | 🟡 Partly | — | ✓ |
| [ProgressDialog](#progressdialog) | ✅ Yes | — | ✓ |
| [ItemIconM](#itemiconm) | ✅ Yes | — | ✓ |
| [ItemIconS](#itemicons) | ✅ Yes | — | ✓ |
| [ItemIconMDefaultIcon](#itemiconmdefaulticon) | ✅ Yes | — | ✓ |
| [ItemIconSDefaultIcon](#itemiconsdefaulticon) | ✅ Yes | — | ✓ |
| [IvyFormSheet](#ivyformsheet) | ✅ Yes | — | — |
| [IvyTopBar](#ivytopbar) | ✅ Yes | — | ✓ |
| [OpenSourceCard](#opensourcecard) | ✅ Yes | — | ✓ |
| [SpendingMeter](#spendingmeter) | 🟡 Partly | — | ✓ |
| [IvyTextField](#ivytextfield) | ✅ Yes | — | ✓ |
| [IvySearchField](#ivysearchfield) | ✅ Yes | — | ✓ |
| [TextInputSheet](#textinputsheet) | 🟡 Partly | — | — |
| [DatePicker](#datepicker) | ✅ Yes | — | ✓ |
| [TimePicker](#timepicker) | ✅ Yes | — | ✓ |
| [ConfirmButton](#confirmbutton) | ✅ Yes | — | ✓ |
| [Content](#content) | ➖ Not applicable | — | — |

## IvyMaterial3Theme

**File:** [`shared/ui/core/src/main/java/com/ivy/design/system/IvyMaterial3Theme.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/design/system/IvyMaterial3Theme.kt#L15) (line 15)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** The app's Material 3 theme: picks the color scheme for the theme variant and provides typography, shapes and extra colors.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [IvyAppContent](/components/module-shared-ui-core/#ivyappcontent)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## IvyAppContent

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/IvyAppContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/IvyAppContent.kt#L35) (line 35)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Root wrapper: provides time helpers and screen size, applies the theme and a background surface.

**Depends on:** [IvyMaterial3Theme](/components/module-shared-ui-core/#ivymaterial3theme)

**Material 3:** ➖ Not applicable — uses `Surface`

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## StatusBarDarkText

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/StatusBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/StatusBar.kt#L10) (line 10)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Side effect that switches the status bar icons between light and dark.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## AmountCurrency (core)

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/AmountCurrency.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/AmountCurrency.kt#L20) (line 20)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AmountCurrency, light theme](images/AmountCurrency-core.png) | ![AmountCurrency, dark theme](images/AmountCurrency-core-dark.png) |

**Responsibilities:** Formatted amount with its currency code; can shorten big numbers.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddedSpent](/components/module-feature-categories/#addedspent), [BudgetScreen](/components/module-feature-budgets/#budgetscreen), [CashFlowInfo](/components/module-feature-home/#cashflowinfo), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [IncomeExpensesRow](/components/module-feature-accounts/#incomeexpensesrow), [MoreMenu](/components/module-feature-home/#moremenu), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [TypeAmountCurrency](/components/module-shared-ui-common/#typeamountcurrency)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## AddPrimaryAttributeButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/AttributeCards.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/AttributeCards.kt#L28) (line 28)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AddPrimaryAttributeButton, light theme](images/AddPrimaryAttributeButton.png) | ![AddPrimaryAttributeButton, dark theme](images/AddPrimaryAttributeButton-dark.png) |

**Responsibilities:** Full-width button with an icon to add an optional attribute (description, recurring rule…).

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [Description](/components/module-shared-ui-common/#description), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [RecurringRule](/components/module-feature-planned-payments/#recurringrule)

**Material 3:** ✅ Yes — uses `Icon`, `Surface`

Built from Material 3 components and theme tokens; no migration needed.

## PrimaryAttributeColumn

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/AttributeCards.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/AttributeCards.kt#L58) (line 58)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PrimaryAttributeColumn, light theme](images/PrimaryAttributeColumn.png) | ![PrimaryAttributeColumn, dark theme](images/PrimaryAttributeColumn-dark.png) |

**Responsibilities:** Card showing an attribute's title and content, tap to edit.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [Description](/components/module-shared-ui-common/#description)

**Material 3:** ✅ Yes — uses `Icon`, `OutlinedCard`

Built from Material 3 components and theme tokens; no migration needed.

## BackActionsBar

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BackActionsBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BackActionsBar.kt#L22) (line 22)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BackActionsBar, light theme](images/BackActionsBar.png) | ![BackActionsBar, dark theme](images/BackActionsBar-dark.png) |

**Responsibilities:** Bottom bar with a back button on the left and a primary action on the right.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [BudgetBottomBar](/components/module-feature-budgets/#budgetbottombar), [CategoriesBottomBar](/components/module-feature-categories/#categoriesbottombar), [ExchangeRatesBottomBar](/components/module-feature-exchange-rates/#exchangeratesbottombar)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## BackButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BackButton.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BackButton.kt#L10) (line 10)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BackButton, light theme](images/BackButton.png) | ![BackButton, dark theme](images/BackButton-dark.png) |

**Responsibilities:** Standard back icon button.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [PollUi](/components/module-feature-poll-impl/#pollui)

**Material 3:** ✅ Yes — uses `Icon`, `IconButton`

Built from Material 3 components and theme tokens; no migration needed.

## BottomFade

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomFade.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomFade.kt#L16) (line 16)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Gradient fade at the bottom of a scrolling screen, under the bottom bar.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [FilterOverlay](/components/module-feature-reports/#filteroverlay), [ImportFrom](/components/module-feature-import-data/#importfrom), [ImportInstructions](/components/module-feature-import-data/#importinstructions), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).

## IvyBottomSheet

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L41) (line 41)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** The app's modal bottom sheet: scrollable content, a close button and a primary action row.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [BufferModal](/components/module-feature-home/#buffermodal), [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [SortModal](/components/module-feature-categories/#sortmodal)

**Material 3:** ✅ Yes — uses `ModalBottomSheet`

Built from Material 3 components and theme tokens; no migration needed.

## ModalDynamicPrimaryAction

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L96) (line 96)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalDynamicPrimaryAction, light theme](images/ModalDynamicPrimaryAction.png) | ![ModalDynamicPrimaryAction, dark theme](images/ModalDynamicPrimaryAction-dark.png) |

**Responsibilities:** Modal primary action that shows Save, Add or Delete depending on the form state.

**Depends on:** [ModalAdd](/components/module-shared-ui-core/#modaladd), [ModalDelete](/components/module-shared-ui-core/#modaldelete), [ModalSave](/components/module-shared-ui-core/#modalsave)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalSet

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L123) (line 123)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalSet, light theme](images/ModalSet.png) | ![ModalSet, dark theme](images/ModalSet-dark.png) |

**Responsibilities:** 'Set' primary action button for modals.

**Depends on:** [ModalCheck](/components/module-shared-ui-core/#modalcheck)

**Used by:** [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal), [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [SortModal](/components/module-feature-categories/#sortmodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalCheck

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L133) (line 133)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalCheck, light theme](images/ModalCheck.png) | ![ModalCheck, dark theme](images/ModalCheck-dark.png) |

**Responsibilities:** Primary action button with a check icon and custom label.

**Depends on:** [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [ModalSet](/components/module-shared-ui-core/#modalset)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalSave

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L163) (line 163)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalSave, light theme](images/ModalSave.png) | ![ModalSave, dark theme](images/ModalSave-dark.png) |

**Responsibilities:** 'Save' primary action button for modals.

**Depends on:** [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton)

**Used by:** [BufferModal](/components/module-feature-home/#buffermodal), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [ModalDynamicPrimaryAction](/components/module-shared-ui-core/#modaldynamicprimaryaction)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalAdd

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L178) (line 178)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalAdd, light theme](images/ModalAdd.png) | ![ModalAdd, dark theme](images/ModalAdd-dark.png) |

**Responsibilities:** 'Add' primary action button for modals.

**Depends on:** [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton)

**Used by:** [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [ModalDynamicPrimaryAction](/components/module-shared-ui-core/#modaldynamicprimaryaction)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalNegativeButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L194) (line 194)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalNegativeButton, light theme](images/ModalNegativeButton.png) | ![ModalNegativeButton, dark theme](images/ModalNegativeButton-dark.png) |

**Responsibilities:** Negative (red) modal action button with an icon.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ModalPositiveButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L214) (line 214)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalPositiveButton, light theme](images/ModalPositiveButton.png) | ![ModalPositiveButton, dark theme](images/ModalPositiveButton-dark.png) |

**Responsibilities:** Positive (green) modal action button with an icon.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [ModalAdd](/components/module-shared-ui-core/#modaladd), [ModalCheck](/components/module-shared-ui-core/#modalcheck), [ModalSave](/components/module-shared-ui-core/#modalsave), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ModalDelete

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L236) (line 236)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalDelete, light theme](images/ModalDelete.png) | ![ModalDelete, dark theme](images/ModalDelete-dark.png) |

**Responsibilities:** Round delete icon button for modals.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton)

**Used by:** [ModalDynamicPrimaryAction](/components/module-shared-ui-core/#modaldynamicprimaryaction)

**Material 3:** ❌ No

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ModalTitle

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L256) (line 256)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalTitle, light theme](images/ModalTitle.png) | ![ModalTitle, dark theme](images/ModalTitle-dark.png) |

**Responsibilities:** Title text for modals.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [SortModal](/components/module-feature-categories/#sortmodal)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ModalSkip

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/BottomSheet.kt#L271) (line 271)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ModalSkip, light theme](images/ModalSkip.png) | ![ModalSkip, dark theme](images/ModalSkip-dark.png) |

**Responsibilities:** 'Skip' text button for modals.

**Depends on:** [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## PrimaryButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt#L38) (line 38)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PrimaryButton, light theme](images/PrimaryButton.png) | ![PrimaryButton, dark theme](images/PrimaryButton-dark.png) |

**Responsibilities:** Filled primary button with optional start/end icons.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddTagButton](/components/module-shared-ui-common/#addtagbutton), [AppLockedScreen](/components/module-app/#applockedscreen), [BudgetBottomBar](/components/module-feature-budgets/#budgetbottombar), [CategoriesBottomBar](/components/module-feature-categories/#categoriesbottombar), [Category](/components/module-shared-ui-common/#category), [CustomerJourneyCard](/components/module-feature-home/#customerjourneycard), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [ExchangeRatesBottomBar](/components/module-feature-exchange-rates/#exchangeratesbottombar), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [ImportResultUI](/components/module-feature-import-data/#importresultui), [IncomeExpensesCards](/components/module-shared-ui-common/#incomeexpensescards), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [ModalNegativeButton](/components/module-shared-ui-core/#modalnegativebutton), [ModalPositiveButton](/components/module-shared-ui-core/#modalpositivebutton), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency), [OnboardingSetName](/components/module-feature-onboarding/#onboardingsetname), [OnboardingType](/components/module-feature-onboarding/#onboardingtype), [PieChartStatisticBottomBar](/components/module-feature-piechart/#piechartstatisticbottombar), [PlannedPaymentCard](/components/module-feature-planned-payments/#plannedpaymentcard), [ReportScreen](/components/module-feature-reports/#reportscreen), [TransactionCard](/components/module-shared-ui-common/#transactioncard), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep)

**Material 3:** ✅ Yes — uses `Button`, `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## SecondaryButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt#L65) (line 65)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![SecondaryButton, light theme](images/SecondaryButton.png) | ![SecondaryButton, dark theme](images/SecondaryButton-dark.png) |

**Responsibilities:** Outlined secondary button with optional start/end icons.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddNewButton](/components/module-shared-ui-common/#addnewbutton), [AddTagButton](/components/module-shared-ui-common/#addtagbutton), [Category](/components/module-shared-ui-common/#category), [DateTimeRow](/components/module-feature-loans/#datetimerow), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [HomeHeader](/components/module-feature-home/#homeheader), [ItemStatisticToolbar](/components/module-shared-ui-common/#itemstatistictoolbar), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [ModalSkip](/components/module-shared-ui-core/#modalskip), [OnboardingType](/components/module-feature-onboarding/#onboardingtype), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [PlannedPaymentsBottomBar](/components/module-feature-planned-payments/#plannedpaymentsbottombar), [ReportScreen](/components/module-feature-reports/#reportscreen), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [TagFilter](/components/module-feature-reports/#tagfilter), [Toolbar](/components/module-shared-ui-common/#toolbar), [TransactionCard](/components/module-shared-ui-common/#transactioncard)

**Material 3:** ✅ Yes — uses `Icon`, `OutlinedButton`

Built from Material 3 components and theme tokens; no migration needed.

## CircleIconButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt#L128) (line 128)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![CircleIconButton, light theme](images/CircleIconButton.png) | ![CircleIconButton, dark theme](images/CircleIconButton-dark.png) |

**Responsibilities:** Round icon button with optional border and container color.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [AmountKeyboard](/components/module-shared-ui-common/#amountkeyboard), [BackActionsBar](/components/module-shared-ui-core/#backactionsbar), [BalanceScreen](/components/module-feature-balance/#balancescreen), [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [ImportResultUI](/components/module-feature-import-data/#importresultui), [ItemStatisticToolbar](/components/module-shared-ui-common/#itemstatistictoolbar), [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [LoanBottomBar](/components/module-feature-loans/#loanbottombar), [LoansScreen](/components/module-feature-loans/#loansscreen), [ModalDelete](/components/module-shared-ui-core/#modaldelete), [MoreMenu](/components/module-feature-home/#moremenu), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency), [OnboardingType](/components/module-feature-onboarding/#onboardingtype), [PieChartStatisticBottomBar](/components/module-feature-piechart/#piechartstatisticbottombar), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [PlannedPaymentsBottomBar](/components/module-feature-planned-payments/#plannedpaymentsbottombar), [RateItem](/components/module-feature-exchange-rates/#rateitem), [ReportScreen](/components/module-feature-reports/#reportscreen), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [Toolbar](/components/module-shared-ui-common/#toolbar)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## CheckboxWithText

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt#L159) (line 159)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![CheckboxWithText, light theme](images/CheckboxWithText.png) | ![CheckboxWithText, dark theme](images/CheckboxWithText-dark.png) |

**Responsibilities:** Checkbox with a clickable label.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [ReportScreen](/components/module-feature-reports/#reportscreen)

**Material 3:** 🟡 Partly — uses `Checkbox`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## SelectableChip

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Buttons.kt#L182) (line 182)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![SelectableChip, light theme](images/SelectableChip.png) | ![SelectableChip, dark theme](images/SelectableChip-dark.png) |

**Responsibilities:** Filter chip that shows a selected color, with an optional leading icon.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [BudgetModal](/components/module-feature-budgets/#budgetmodal), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal)

**Material 3:** 🟡 Partly — uses `FilterChip`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## DeleteDialog

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt#L32) (line 32)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DeleteDialog, light theme](images/DeleteDialog.png) | ![DeleteDialog, dark theme](images/DeleteDialog-dark.png) |

**Responsibilities:** Confirmation dialog for deleting something.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [BudgetModal](/components/module-feature-budgets/#budgetmodal), [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [HomeUi](/components/module-feature-home/#homeui), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [SettingsScreen](/components/module-feature-settings/#settingsscreen), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly — uses `AlertDialog`, `TextButton`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## DeleteConfirmationDialog

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt#L69) (line 69)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DeleteConfirmationDialog, light theme](images/DeleteConfirmationDialog.png) | ![DeleteConfirmationDialog, dark theme](images/DeleteConfirmationDialog-dark.png) |

**Responsibilities:** Delete dialog that requires typing a name before deleting.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** 🟡 Partly — uses `AlertDialog`, `OutlinedTextField`, `TextButton`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ProgressDialog

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/Dialogs.kt#L124) (line 124)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ProgressDialog, light theme](images/ProgressDialog.png) | ![ProgressDialog, dark theme](images/ProgressDialog-dark.png) |

**Responsibilities:** Non-dismissable dialog with a title and a progress bar.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [SettingsScreen](/components/module-feature-settings/#settingsscreen)

**Material 3:** ✅ Yes — uses `AlertDialog`, `LinearProgressIndicator`

Built from Material 3 components and theme tokens; no migration needed.

## ItemIconM

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt#L66) (line 66)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ItemIconM, light theme](images/ItemIconM.png) | ![ItemIconM, dark theme](images/ItemIconM-dark.png) |

**Responsibilities:** Medium icon for an account/category from its icon name.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ItemIconS

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt#L78) (line 78)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ItemIconS, light theme](images/ItemIconS.png) | ![ItemIconS, dark theme](images/ItemIconS-dark.png) |

**Responsibilities:** Small icon for an account/category from its icon name.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [ChooseIconModal](/components/module-shared-ui-common/#chooseiconmodal), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ItemIconMDefaultIcon

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt#L90) (line 90)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ItemIconMDefaultIcon, light theme](images/ItemIconMDefaultIcon.png) | ![ItemIconMDefaultIcon, dark theme](images/ItemIconMDefaultIcon-dark.png) |

**Responsibilities:** Medium item icon with a fallback when the icon name is missing.

**Depends on:** [ItemIconM](/components/module-shared-ui-core/#itemiconm)

**Used by:** [IconNameRow](/components/module-shared-ui-common/#iconnamerow), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ✅ Yes — uses `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## ItemIconSDefaultIcon

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/ItemIcon.kt#L103) (line 103)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ItemIconSDefaultIcon, light theme](images/ItemIconSDefaultIcon.png) | ![ItemIconSDefaultIcon, dark theme](images/ItemIconSDefaultIcon-dark.png) |

**Responsibilities:** Small item icon with a fallback when the icon name is missing.

**Depends on:** [ItemIconS](/components/module-shared-ui-core/#itemicons)

**Used by:** [AccountsTab](/components/module-feature-accounts/#accountstab), [BudgetModal](/components/module-feature-budgets/#budgetmodal), [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [CategoryBadgeDisplay](/components/module-shared-ui-common/#categorybadgedisplay), [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [LoansScreen](/components/module-feature-loans/#loansscreen), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [TransactionCard](/components/module-shared-ui-common/#transactioncard)

**Material 3:** ✅ Yes — uses `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## IvyFormSheet

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/IvyFormSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/IvyFormSheet.kt#L39) (line 39)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Modal bottom sheet for forms: optional title, scrollable content, cancel and confirm buttons.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AmountModal](/components/module-shared-ui-common/#amountmodal), [BudgetModal](/components/module-feature-budgets/#budgetmodal), [CalculatorModal](/components/module-shared-ui-common/#calculatormodal), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal), [LoanModal](/components/module-feature-loans/#loanmodal), [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal), [RecurringRuleModal](/components/module-feature-planned-payments/#recurringrulemodal)

**Material 3:** ✅ Yes — uses `Button`, `ModalBottomSheet`, `TextButton`

Built from Material 3 components and theme tokens; no migration needed.

## IvyTopBar

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/IvyTopBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/IvyTopBar.kt#L19) (line 19)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IvyTopBar, light theme](images/IvyTopBar.png) | ![IvyTopBar, dark theme](images/IvyTopBar-dark.png) |

**Responsibilities:** Top app bar with a back (or close) button and optional actions.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar), [ReportScreen](/components/module-feature-reports/#reportscreen), [SettingsScreen](/components/module-feature-settings/#settingsscreen)

**Material 3:** ✅ Yes — uses `Icon`, `IconButton`, `TopAppBar`

Built from Material 3 components and theme tokens; no migration needed.

## OpenSourceCard

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/OpenSourceCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/OpenSourceCard.kt#L26) (line 26)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![OpenSourceCard, light theme](../../../../../shared/ui/core/src/test/snapshots/images/com.ivy.ui.component_OpenSourceCardPaparazziTest_default_state%5BLight%5D.png) | ![OpenSourceCard, dark theme](../../../../../shared/ui/core/src/test/snapshots/images/com.ivy.ui.component_OpenSourceCardPaparazziTest_default_state%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Card telling the user the app is open source, with a link.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Material 3:** ✅ Yes — uses `ElevatedCard`, `Icon`

Built from Material 3 components and theme tokens; no migration needed.

## SpendingMeter

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/SpendingMeter.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/SpendingMeter.kt#L35) (line 35)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![SpendingMeter, light theme](images/SpendingMeter.png) | ![SpendingMeter, dark theme](images/SpendingMeter-dark.png) |

**Responsibilities:** Meter showing how much of a limit is used, turning red when exceeded.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [BudgetBattery](/components/module-feature-budgets/#budgetbattery), [BufferBattery](/components/module-feature-home/#bufferbattery)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Custom drawing.** Fine where M3 has no equivalent (charts); for meters consider `LinearProgressIndicator`. Read colors from `colorScheme`.

## IvyTextField

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/TextFields.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/TextFields.kt#L37) (line 37)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IvyTextField, light theme](images/IvyTextField.png) | ![IvyTextField, dark theme](images/IvyTextField-dark.png) |

**Responsibilities:** The app's text field: M3 TextField with the app's colors and hint.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [AddOrEditTagModal](/components/module-shared-ui-common/#addoredittagmodal), [AddRateModal](/components/module-feature-exchange-rates/#addratemodal), [IconNameRow](/components/module-shared-ui-common/#iconnamerow), [OnboardingSetName](/components/module-feature-onboarding/#onboardingsetname), [Title](/components/module-shared-ui-common/#title)

**Material 3:** ✅ Yes — uses `TextField`

Built from Material 3 components and theme tokens; no migration needed.

## IvySearchField

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/TextFields.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/TextFields.kt#L92) (line 92)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IvySearchField, light theme](images/IvySearchField.png) | ![IvySearchField, dark theme](images/IvySearchField-dark.png) |

**Responsibilities:** Search text field with a search icon and a clear button.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [CurrencyPicker](/components/module-shared-ui-common/#currencypicker), [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen), [SearchScreen](/components/module-feature-search/#searchscreen), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal)

**Material 3:** ✅ Yes — uses `Icon`, `IconButton`, `TextField`

Built from Material 3 components and theme tokens; no migration needed.

## TextInputSheet

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/component/TextInputSheet.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/component/TextInputSheet.kt#L49) (line 49)

**`@Preview`:** none

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet with one text field to edit a value (e.g. description), with save and optional delete.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [SettingsScreen](/components/module-feature-settings/#settingsscreen)

**Material 3:** 🟡 Partly — uses `Button`, `ModalBottomSheet`, `OutlinedTextField`, `TextButton`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## DatePicker

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt#L51) (line 51)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DatePicker, light theme](images/DatePicker.png) | ![DatePicker, dark theme](images/DatePicker-dark.png) |

**Responsibilities:** Material 3 date picker dialog used by DateTimePicker.pickDate.

**Depends on:** [ConfirmButton](/components/module-shared-ui-core/#confirmbutton)

**Material 3:** ✅ Yes — uses `DatePicker`, `DatePickerDialog`

Built from Material 3 components and theme tokens; no migration needed.

## TimePicker

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt#L103) (line 103)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![TimePicker, light theme](images/TimePicker.png) | ![TimePicker, dark theme](images/TimePicker-dark.png) |

**Responsibilities:** Material 3 time picker dialog used by DateTimePicker.pickTime.

**Depends on:** [ConfirmButton](/components/module-shared-ui-core/#confirmbutton)

**Material 3:** ✅ Yes — uses `DatePickerDialog`, `TimePicker`

Built from Material 3 components and theme tokens; no migration needed.

## ConfirmButton

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/time/impl/AndroidDateTimePicker.kt#L143) (line 143)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ConfirmButton, light theme](images/ConfirmButton.png) | ![ConfirmButton, dark theme](images/ConfirmButton-dark.png) |

**Responsibilities:** 'Select' button of the date and time picker dialogs.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DatePicker](/components/module-shared-ui-core/#datepicker), [TimePicker](/components/module-shared-ui-core/#timepicker)

**Material 3:** ✅ Yes — uses `Button`

Built from Material 3 components and theme tokens; no migration needed.

## Content

**File:** [`shared/ui/core/src/main/java/com/ivy/ui/time/impl/DateTimePicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/time/impl/DateTimePicker.kt#L11) (line 11)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Hosts the currently requested date or time picker dialog (DateTimePicker interface).

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
