---
title: "app"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [IvyNavGraph](#ivynavgraph) | ➖ Not applicable | — | — |
| [AppLockedScreen](#applockedscreen) | 🟡 Partly | 👁️ Yes | — |

## IvyNavGraph

**File:** [`app/src/main/java/com/ivy/IvyNavGraph.kt`](https://github.com/elawady55/Roko-wallet/blob/main/app/src/main/java/com/ivy/IvyNavGraph.kt#L59) (line 59)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Maps the current Screen from the navigation back stack to the composable that draws it.

**Depends on:** [AttributionsScreenImpl](/components/module-feature-attributions/#attributionsscreenimpl), [BalanceScreen](/components/module-feature-balance/#balancescreen), [BudgetScreen](/components/module-feature-budgets/#budgetscreen), [CSVScreen](/components/module-feature-import-data/#csvscreen), [CategoriesScreen](/components/module-feature-categories/#categoriesscreen), [ContributorsScreenImpl](/components/module-feature-contributors/#contributorsscreenimpl), [DisclaimerScreenImpl](/components/module-feature-disclaimer/#disclaimerscreenimpl), [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [ExchangeRatesScreen](/components/module-feature-exchange-rates/#exchangeratesscreen), [FeaturesScreenImpl](/components/module-feature-features/#featuresscreenimpl), [ImportCSVScreen](/components/module-feature-import-data/#importcsvscreen), [LoanDetailsScreen](/components/module-feature-loans/#loandetailsscreen), [LoansScreen](/components/module-feature-loans/#loansscreen), [MainScreen](/components/module-feature-main/#mainscreen), [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen), [PieChartStatisticScreen](/components/module-feature-piechart/#piechartstatisticscreen), [PlannedPaymentsScreen](/components/module-feature-planned-payments/#plannedpaymentsscreen), [PollScreen](/components/module-feature-poll-impl/#pollscreen), [ReleasesScreenImpl](/components/module-feature-releases/#releasesscreenimpl), [ReportScreen](/components/module-feature-reports/#reportscreen), [SearchScreen](/components/module-feature-search/#searchscreen), [SettingsScreen](/components/module-feature-settings/#settingsscreen), [TransactionsScreen](/components/module-feature-transactions/#transactionsscreen)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## AppLockedScreen

**File:** [`app/src/main/java/com/ivy/wallet/ui/applocked/AppLockedScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/app/src/main/java/com/ivy/wallet/ui/applocked/AppLockedScreen.kt#L41) (line 41)

**`@Preview`:** 👁️ `Preview_Locked` (AppLockedScreen.kt)

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Lock screen shown when app lock is on; asks for OS biometrics or lets the user continue without authentication.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
