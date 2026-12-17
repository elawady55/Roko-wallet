---
title: "Used components"
sidebar:
  order: 0
---

All 218 non-private composables in the app, one page per module. Each entry has its file, an image, its responsibilities, the app components it depends on and is used by, and whether it follows Material 3, with a migration plan if it doesn't.

See the [component graph](/components/graph/) for what depends on what.

## Summary

| Material 3 | Components |
|---|---|
| ✅ Yes — only M3 components and theme tokens | 101 |
| 🟡 Partly — M3 tokens, but some hand-built styling | 79 |
| ❌ No — mostly hand-built styling | 6 |
| ➖ Not applicable — no UI of its own, test hook or Glance widget | 32 |

| `@Preview` | Components |
|---|---|
| 👁️ Has a `@Preview` | 61 |
| No `@Preview` | 157 |
| No `@Preview`, among the 186 visual components | 125 |

A component counts as previewed when a `@Preview` function in its own file or package calls it. Components marked 👁️ show it in the module tables and in their entry.

149 components have images, in the light and dark theme side by side. Images are rendered with Paparazzi (Pixel 6 Pro) from the component's preview, its screenshot-test hook, or a sample call with static data, and cropped to the component.

## How the status is decided

The status comes from reading each component's source, including the private composables it calls. A component counts as following Material 3 when it is built from `androidx.compose.material3` components and reads colors, type and shapes from `MaterialTheme`. These patterns count against it:

- clickable `Row`/`Box` layouts instead of M3 buttons, cards, list items or chips
- gradient fills
- hardcoded `fontSize`, `RoundedCornerShape`/`CircleShape` and borders
- colors from `IvyTheme.extraColors`, which are outside the M3 color scheme

Custom drawing is noted but is acceptable where M3 has nothing similar, like the pie chart.

## Findings

- **Bottom sheets can't be previewed.** Every modal built on `IvyBottomSheet`, `IvyFormSheet`, `TextInputSheet` or `ModalBottomSheet` renders blank in Paparazzi and Android Studio previews, because the M3 sheet starts hidden and animates in.
- **`AmountKeyboard` reads a Hilt entry point inside the composable** (`shared/ui/common/.../AmountModal.kt`). That crashes every preview and screenshot that contains it: `AmountInput`, `AmountModal`, `CalculatorModal`, the transaction editor and `LoanRecordModal`.
- **Several composables cast `LocalContext` to `RootScreen`** (import instructions, settings, the Home more menu, customer journey cards, the archived privacy step). They can only render inside `RootActivity`.
- **`IvyTheme.extraColors`** (green, red, orange, …) is the most common reason a component is only partly M3. Moving those colors into M3 custom color roles would fix many components at once.

## Modules

| Module | Components | ✅ | 🟡 | ❌ | ➖ | 👁️ `@Preview` |
|---|---|---|---|---|---|---|
| [shared/ui/core](/components/module-shared-ui-core/) | 43 | 29 | 10 | 1 | 3 | 0 |
| [shared/ui/common](/components/module-shared-ui-common/) | 42 | 15 | 27 | 0 | 0 | 23 |
| [shared/ui/navigation](/components/module-shared-ui-navigation/) | 2 | 0 | 0 | 0 | 2 | 0 |
| [app](/components/module-app/) | 2 | 0 | 1 | 0 | 1 | 1 |
| [feature/accounts](/components/module-feature-accounts/) | 4 | 0 | 2 | 0 | 2 | 0 |
| [feature/attributions](/components/module-feature-attributions/) | 2 | 0 | 1 | 0 | 1 | 0 |
| [feature/balance](/components/module-feature-balance/) | 2 | 0 | 1 | 0 | 1 | 0 |
| [feature/budgets](/components/module-feature-budgets/) | 4 | 3 | 1 | 0 | 0 | 2 |
| [feature/categories](/components/module-feature-categories/) | 8 | 1 | 3 | 0 | 4 | 1 |
| [feature/contributors](/components/module-feature-contributors/) | 2 | 1 | 0 | 0 | 1 | 0 |
| [feature/disclaimer](/components/module-feature-disclaimer/) | 6 | 5 | 1 | 0 | 0 | 0 |
| [feature/edit-transaction](/components/module-feature-edit-transaction/) | 3 | 1 | 1 | 0 | 1 | 2 |
| [feature/exchange-rates](/components/module-feature-exchange-rates/) | 5 | 2 | 2 | 0 | 1 | 3 |
| [feature/features](/components/module-feature-features/) | 1 | 1 | 0 | 0 | 0 | 0 |
| [feature/home](/components/module-feature-home/) | 11 | 7 | 2 | 1 | 1 | 3 |
| [feature/import-data](/components/module-feature-import-data/) | 25 | 16 | 7 | 0 | 2 | 4 |
| [feature/loans](/components/module-feature-loans/) | 9 | 3 | 3 | 1 | 2 | 3 |
| [feature/main](/components/module-feature-main/) | 2 | 1 | 1 | 0 | 0 | 0 |
| [feature/onboarding](/components/module-feature-onboarding/) | 11 | 3 | 7 | 1 | 0 | 9 |
| [feature/piechart](/components/module-feature-piechart/) | 3 | 0 | 2 | 1 | 0 | 2 |
| [feature/planned-payments](/components/module-feature-planned-payments/) | 7 | 5 | 2 | 0 | 0 | 5 |
| [feature/poll/impl](/components/module-feature-poll-impl/) | 5 | 4 | 1 | 0 | 0 | 0 |
| [feature/releases](/components/module-feature-releases/) | 1 | 1 | 0 | 0 | 0 | 0 |
| [feature/reports](/components/module-feature-reports/) | 6 | 2 | 2 | 0 | 2 | 1 |
| [feature/search](/components/module-feature-search/) | 2 | 1 | 0 | 0 | 1 | 0 |
| [feature/settings](/components/module-feature-settings/) | 3 | 0 | 1 | 1 | 1 | 1 |
| [feature/transactions](/components/module-feature-transactions/) | 2 | 0 | 1 | 0 | 1 | 1 |
| [widget/balance](/components/module-widget-balance/) | 5 | 0 | 0 | 0 | 5 | 0 |

## Components with a `@Preview`

- 👁️ [AppLockedScreen](/components/module-app/#applockedscreen)
- 👁️ [BudgetBottomBar](/components/module-feature-budgets/#budgetbottombar)
- 👁️ [BudgetModal](/components/module-feature-budgets/#budgetmodal)
- 👁️ [CategoriesBottomBar](/components/module-feature-categories/#categoriesbottombar)
- 👁️ [CustomExchangeRateCard](/components/module-feature-edit-transaction/#customexchangeratecard)
- 👁️ [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen)
- 👁️ [ExchangeRatesBottomBar](/components/module-feature-exchange-rates/#exchangeratesbottombar)
- 👁️ [RateItem](/components/module-feature-exchange-rates/#rateitem)
- 👁️ [AddRateModal](/components/module-feature-exchange-rates/#addratemodal)
- 👁️ [MoreMenu](/components/module-feature-home/#moremenu)
- 👁️ [HomeUi](/components/module-feature-home/#homeui)
- 👁️ [CustomerJourneyCard](/components/module-feature-home/#customerjourneycard)
- 👁️ [ImportFrom](/components/module-feature-import-data/#importfrom)
- 👁️ [ImportProcessing](/components/module-feature-import-data/#importprocessing)
- 👁️ [ImportResultUI](/components/module-feature-import-data/#importresultui)
- 👁️ [ImportInstructions](/components/module-feature-import-data/#importinstructions)
- 👁️ [LoanModal](/components/module-feature-loans/#loanmodal)
- 👁️ [LoanRecordModal](/components/module-feature-loans/#loanrecordmodal)
- 👁️ [LoanBottomBar](/components/module-feature-loans/#loanbottombar)
- 👁️ [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar)
- 👁️ [Suggestions](/components/module-feature-onboarding/#suggestions)
- 👁️ [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts)
- 👁️ [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories)
- 👁️ [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency)
- 👁️ [OnboardingSplashLogin](/components/module-feature-onboarding/#onboardingsplashlogin)
- 👁️ [OnboardingType](/components/module-feature-onboarding/#onboardingtype)
- 👁️ [OnboardingPrivacyTC](/components/module-feature-onboarding/#onboardingprivacytc)
- 👁️ [OnboardingSetName](/components/module-feature-onboarding/#onboardingsetname)
- 👁️ [PieChart](/components/module-feature-piechart/#piechart)
- 👁️ [PieChartStatisticBottomBar](/components/module-feature-piechart/#piechartstatisticbottombar)
- 👁️ [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen)
- 👁️ [RecurringRule](/components/module-feature-planned-payments/#recurringrule)
- 👁️ [RecurringRuleModal](/components/module-feature-planned-payments/#recurringrulemodal)
- 👁️ [PlannedPaymentCard](/components/module-feature-planned-payments/#plannedpaymentcard)
- 👁️ [PlannedPaymentsBottomBar](/components/module-feature-planned-payments/#plannedpaymentsbottombar)
- 👁️ [FilterOverlay](/components/module-feature-reports/#filteroverlay)
- 👁️ [ChooseStartDateOfMonthModal](/components/module-feature-settings/#choosestartdateofmonthmodal)
- 👁️ [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)
- 👁️ [AccountModal](/components/module-shared-ui-common/#accountmodal)
- 👁️ [AmountModal](/components/module-shared-ui-common/#amountmodal)
- 👁️ [BalanceRowMedium](/components/module-shared-ui-common/#balancerowmedium)
- 👁️ [BalanceRowMini](/components/module-shared-ui-common/#balancerowmini)
- 👁️ [BalanceRow](/components/module-shared-ui-common/#balancerow)
- 👁️ [CalculatorModal](/components/module-shared-ui-common/#calculatormodal)
- 👁️ [CategoryModal](/components/module-shared-ui-common/#categorymodal)
- 👁️ [ChooseIconModal](/components/module-shared-ui-common/#chooseiconmodal)
- 👁️ [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal)
- 👁️ [CurrencyPicker](/components/module-shared-ui-common/#currencypicker)
- 👁️ [IntervalPickerRow](/components/module-shared-ui-common/#intervalpickerrow)
- 👁️ [PeriodSelector](/components/module-shared-ui-common/#periodselector)
- 👁️ [Category](/components/module-shared-ui-common/#category)
- 👁️ [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal)
- 👁️ [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal)
- 👁️ [Description](/components/module-shared-ui-common/#description)
- 👁️ [DueDate](/components/module-shared-ui-common/#duedate)
- 👁️ [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet)
- 👁️ [Title](/components/module-shared-ui-common/#title)
- 👁️ [TransactionDateTime](/components/module-shared-ui-common/#transactiondatetime)
- 👁️ [HistoryDateDivider](/components/module-shared-ui-common/#historydatedivider)
- 👁️ [TransactionCard](/components/module-shared-ui-common/#transactioncard)
- 👁️ [SectionDivider](/components/module-shared-ui-common/#sectiondivider)
