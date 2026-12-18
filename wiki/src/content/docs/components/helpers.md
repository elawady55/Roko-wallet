---
title: "Helpers"
sidebar:
  order: 2
---

Composables that are not UI components themselves, so they are not on the module pages:

- **Screenshot-test hooks** render a screen with static data for its Paparazzi screenshot test.
- **Infrastructure** draws nothing itself: theme and setup wrappers, effects and navigation plumbing.

## Screenshot-test hooks

| Helper | Module | File |
|---|---|---|
| `AccountsTabCompactUITest` | feature/accounts | [`AccountsTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt#L524) |
| `AccountsTabNonCompactUITest` | feature/accounts | [`AccountsTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt#L514) |
| `AttributionScreenUiTest` | feature/attributions | [`AttributionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/attributions/src/main/java/com/ivy/attributions/AttributionsScreen.kt#L194) |
| `BalanceScreenUiTest` | feature/balance | [`BalanceScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/balance/src/main/java/com/ivy/balance/BalanceScreen.kt#L257) |
| `CategoriesScreenCompactUiTest` | feature/categories | [`CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L905) |
| `CategoriesScreenUiTest` | feature/categories | [`CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L885) |
| `CategoriesScreenWithSearchBarCompactUiTest` | feature/categories | [`CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L915) |
| `CategoriesScreenWithSearchBarUiTest` | feature/categories | [`CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L895) |
| `ContributorScreenUiTest` | feature/contributors | [`ContributorsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/contributors/src/main/java/com/ivy/contributors/ContributorsScreen.kt#L419) |
| `EditTransactionScreenUiTest` | feature/edit-transaction | [`EditTransactionScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionScreen.kt#L702) |
| `ExchangeRatesScreenUiTest` | feature/exchange-rates | [`ExchangeRatesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/exchange-rates/src/main/java/com/ivy/exchangerates/ExchangeRatesScreen.kt#L244) |
| `HomeUiTest` | feature/home | [`HomeTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/home/src/main/java/com/ivy/home/HomeTab.kt#L433) |
| `LoanDetailScreenUiTest` | feature/loans | [`LoanDetailsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsScreen.kt#L980) |
| `LoanScreenUiTest` | feature/loans | [`LoansScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/loans/src/main/java/com/ivy/loans/loan/LoansScreen.kt#L498) |
| `ReportNoFilterUiTest` | feature/reports | [`ReportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt#L542) |
| `ReportUiTest` | feature/reports | [`ReportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt#L534) |
| `SearchUiTest` | feature/search | [`SearchScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/search/src/main/java/com/ivy/search/SearchScreen.kt#L153) |
| `SettingsUiTest` | feature/settings | [`SettingsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/settings/src/main/java/com/ivy/settings/SettingsScreen.kt#L1189) |
| `TransactionsUiTest` | feature/transactions | [`TransactionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/transactions/src/main/java/com/ivy/transactions/TransactionsScreen.kt#L978) |

## Infrastructure

| Helper | Module | What it does | File |
|---|---|---|---|
| `Content` | shared/ui/core | Hosts the date or time picker dialog that DateTimePicker currently shows. | [`DateTimePicker.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/time/impl/DateTimePicker.kt#L11) |
| `ImportSteps` | feature/import-data | Chooses which app's import instructions to show. | [`ImportSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportSteps.kt#L16) |
| `IvyAppContent` | shared/ui/core | Root wrapper: provides the time helpers and screen size, applies the theme and a background. | [`IvyAppContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/IvyAppContent.kt#L35) |
| `IvyMaterial3Theme` | shared/ui/core | Applies the app's Material 3 theme (color scheme, typography, shapes, extra colors). | [`IvyMaterial3Theme.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/design/system/IvyMaterial3Theme.kt#L15) |
| `IvyNavGraph` | app | Maps the current Screen to the composable that draws it. | [`IvyNavGraph.kt`](https://github.com/elawady55/Roko-wallet/blob/main/app/src/main/java/com/ivy/IvyNavGraph.kt#L59) |
| `NavigationRoot` | shared/ui/navigation | Draws the current screen of the app's navigation back stack and handles system back. | [`NavigationRoot.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/navigation/src/main/java/com/ivy/navigation/NavigationRoot.kt#L15) |
| `OnScreenStart` | shared/ui/navigation | Effect that runs a start action when a screen enters composition and a clean-up when it leaves. | [`OnScreenStart.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/navigation/src/main/java/com/ivy/navigation/OnScreenStart.kt#L9) |
| `Spacer8` | feature/import-data | 8dp spacer used by the CSV import screens. | [`CSVScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt#L176) |
| `StatusBarDarkText` | shared/ui/core | Effect that switches the status bar icons between light and dark. | [`StatusBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/core/src/main/java/com/ivy/ui/StatusBar.kt#L10) |
