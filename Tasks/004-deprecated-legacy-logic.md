# Replace deprecated legacy logic and utilities

Status: in-progress

Legacy actions, `frp` helpers, `IvyWalletCtx`, navigation and utilities.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## feature/home

`com/ivy/home/customerjourney/CustomerJourneyCardsProvider.kt`

- [ ] `CustomerJourneyCardsProvider` (class), line 28

## feature/reports

`com/ivy/reports/ReportScreenEvent.kt`

- [ ] `SkipTransactionsLegacy` (class), line 19
- [ ] `SkipTransactionLegacy` (class), line 23
- [ ] `OnPayOrGetLegacy` (class), line 27

`com/ivy/reports/ReportViewModel.kt`

- [ ] `payOrGetLegacy` (fun), line 578
- [ ] `skipTransactionLegacy` (fun), line 612
- [ ] `skipTransactionsLegacy` (fun), line 637

## shared/base

`com/ivy/base/legacy/GlobalUtils.kt`

- [ ] `appContext` (var), line 9
- [ ] `stringRes` (fun), line 12
- [ ] `refreshWidget` (fun), line 21

`com/ivy/base/legacy/SharedPrefs.kt`

- [x] `SharedPrefs` (class), line 7

## shared/ui/navigation

`com/ivy/navigation/Navigation.kt`

- [x] `modalBackHandling` (val), line 18
- [x] `onBackPressed` (val), line 21
- [x] `ModalBackHandler` (class), line 28
- [x] `lastModalBackHandlerId` (fun), line 34
- [x] `onBackPressed` (fun), line 56

## temp/legacy-code

`com/ivy/legacy/IvyWalletCtx.kt`

- [x] `IvyWalletCtx` (class), line 18
- [x] `startDayOfMonth` (var), line 22
- [x] `setStartDayOfMonth` (fun), line 26
- [x] `categoryMap` (val), line 32
- [x] `accountMap` (val), line 35
- [x] `dataBackupCompleted` (var), line 39
- [x] `initStartDayOfMonthInMemory` (fun), line 42
- [x] `selectedPeriod` (var), line 48
- [x] `selectedPeriodInitialized` (var), line 54
- [x] `initSelectedPeriodInMemory` (fun), line 57
- [x] `updateSelectedPeriodInMemory` (fun), line 72
- [x] `transactionsListState` (var), line 77
- [x] `categoriesListState` (var), line 80
- [x] `accountsListState` (var), line 83
- [x] `loanListState` (var), line 86
- [x] `mainTab` (var), line 89
- [x] `selectMainTab` (fun), line 93
- [x] `moreMenuExpanded` (var), line 98
- [x] `setMoreMenuExpanded` (fun), line 102
- [x] `onShowDatePicker` (var), line 109
- [x] `datePicker` (fun), line 121
- [x] `isPremium` (var), line 141
- [x] `createNewFile` (var), line 148
- [x] `openFile` (var), line 151
- [x] `reset` (fun), line 155

`com/ivy/legacy/LogoutLogic.kt`

- [ ] `LogoutLogic` (class), line 26

`com/ivy/legacy/domain/action/account/AccountByIdAct.kt`

- [x] `UUID.compose` (fun), line 14

`com/ivy/legacy/domain/action/category/CategoryIncomeWithAccountFiltersAct.kt`

- [ ] `LegacyCategoryIncomeWithAccountFiltersAct` (class), line 45

`com/ivy/legacy/domain/action/transaction/CalcTrnsIncomeExpenseAct.kt`

- [ ] `LegacyCalcTrnsIncomeExpenseAct` (class), line 51

`com/ivy/legacy/domain/action/transaction/TrnsWithDateDivsAct.kt`

- [ ] `LegacyTrnsWithDateDivsAct` (class), line 42

`com/ivy/legacy/domain/deprecated/logic/PlannedPaymentsLogic.kt`

- [ ] `PlannedPaymentsLogic` (class), line 25
- [ ] `payOrGetLegacy` (fun), line 160
- [ ] `payOrGetLegacy` (fun), line 277

`com/ivy/legacy/domain/deprecated/logic/PreloadDataLogic.kt`

- [ ] `PreloadDataLogic` (class), line 49

`com/ivy/legacy/domain/deprecated/logic/SmartTitleSuggestionsLogic.kt`

- [ ] `SmartTitleSuggestionsLogic` (class), line 13
- [ ] `List<Transaction>.extractUniqueTitles` (fun), line 93
- [ ] `Set<String>.sortedByMostUsedFirst` (fun), line 104

`com/ivy/legacy/domain/deprecated/logic/WalletAccountLogic.kt`

- [ ] `WalletAccountLogic` (class), line 26

`com/ivy/legacy/domain/deprecated/logic/WalletCategoryLogic.kt`

- [ ] `WalletCategoryLogic` (class), line 26
- [ ] `upcomingByCategoryLegacy` (fun), line 278
- [ ] `upcomingUnspecifiedLegacy` (fun), line 305
- [ ] `overdueByCategoryLegacy` (fun), line 372
- [ ] `overdueUnspecifiedLegacy` (fun), line 400

`com/ivy/legacy/domain/deprecated/logic/currency/ExchangeRatesLogic.kt`

- [ ] `ExchangeRatesLogic` (class), line 13
- [ ] `Iterable<Transaction>.sumInBaseCurrency` (fun), line 120
- [ ] `Iterable<PlannedPaymentRule>.sumByDoublePlannedInBaseCurrency` (fun), line 138

`com/ivy/legacy/domain/pure/exchange/ExchangeTrns.kt`

- [ ] `exchangeInBaseCurrency` (fun), line 45
- [ ] `exchangeInCurrency` (fun), line 119
- [ ] `LegacyExchangeTrns` (object), line 139

`com/ivy/legacy/domain/pure/transaction/FoldTransactions.kt`

- [ ] `LegacyFoldTransactions` (object), line 93
- [ ] `sumTransactionsSuspendInternal` (fun), line 107
- [ ] `sumTrns` (fun), line 130

`com/ivy/legacy/domain/pure/transaction/TrnDateDividers.kt`

- [ ] `List<Transaction>.withDateDividers` (fun), line 36
- [ ] `LegacyTrnDateDividers` (object), line 114
- [ ] `List<com.ivy.base.legacy.Transaction>.withDateDividers` (fun), line 116

`com/ivy/legacy/domain/pure/transaction/TrnFunctions.kt`

- [ ] `LegacyTrnFunctions` (object), line 58

`com/ivy/legacy/domain/pure/transaction/WalletValueFunctions.kt`

- [ ] `WalletValueFunctionsLegacy` (object), line 99

`com/ivy/legacy/frp/Composition.kt`

- [x] `A.asParamTo` (fun), line 28
- [x] `A.asParamTo` (fun), line 34
- [x] `(() -> B).then` (fun), line 49
- [x] `(() -> B).then` (fun), line 56
- [x] `((A) -> B).then` (fun), line 72
- [x] `(suspend () -> B).then` (fun), line 96
- [x] `(suspend () -> B).then` (fun), line 103
- [x] `(suspend (A) -> B).then` (fun), line 120
- [x] `(suspend (A) -> B).then` (fun), line 130
- [x] `(Action<A, B>).then` (fun), line 146
- [x] `(Action<A, B>).then` (fun), line 154
- [x] `(() -> B).thenInvokeAfter` (fun), line 183
- [x] `(() -> B).thenInvokeAfter` (fun), line 190
- [x] `(suspend () -> B).thenInvokeAfter` (fun), line 217
- [x] `(suspend () -> B).thenInvokeAfter` (fun), line 226
- [x] `(Action<Unit, B>).thenInvokeAfter` (fun), line 245
- [x] `(Action<Unit, B>).thenInvokeAfter` (fun), line 254
- [x] `(() -> C).fixUnit` (fun), line 264
- [x] `(suspend () -> C).fixUnit` (fun), line 269
- [x] `((Unit) -> C).fixUnit` (fun), line 274
- [x] `(suspend (Unit) -> C).fixUnit` (fun), line 279
- [x] `(Action<A, B>).lambda` (fun), line 285
- [x] `(Action<Unit, B>).lambda` (fun), line 290
- [x] `(A).lambda` (fun), line 295

`com/ivy/legacy/frp/Composition2.kt`

- [x] `(() -> B).then2` (fun), line 27
- [x] `((A) -> B).then2` (fun), line 33
- [x] `forward` (fun), line 52

`com/ivy/legacy/frp/CompositionN.kt`

- [x] `((A, B) -> C).then` (fun), line 7
- [x] `((A, B) -> C).then` (fun), line 13
- [x] `(suspend (A, B) -> C).then` (fun), line 19
- [x] `((A, B, C) -> D).then` (fun), line 26

`com/ivy/legacy/frp/OnScreenStart.kt`

- [x] `onScreenStart` (fun), line 10

`com/ivy/legacy/frp/Utils.kt`

- [x] `List<A>.sumOfSuspend` (fun), line 3
- [x] `Collection<A>.filterSuspend` (fun), line 14

`com/ivy/legacy/frp/action/Action.kt`

- [x] `Action<in I, out O>` (class), line 8
- [x] `I.willDo` (fun), line 10

`com/ivy/legacy/frp/action/CompositionFilter.kt`

- [x] `(suspend (A) -> List<B>).thenFilter` (fun), line 3
- [x] `(Action<A, List<B>>).thenFilter` (fun), line 12
- [x] `(suspend () -> List<B>).thenFilter` (fun), line 21

`com/ivy/legacy/frp/action/CompositionMap.kt`

- [x] `(suspend (A) -> List<B>).thenMap` (fun), line 3
- [x] `(suspend () -> List<B>).thenMap` (fun), line 14

`com/ivy/legacy/frp/action/CompositionSum.kt`

- [x] `(suspend (A) -> List<B>).thenSum` (fun), line 5
- [x] `(Action<A, List<B>>).thenSum` (fun), line 19

`com/ivy/legacy/frp/action/FPAction.kt`

- [x] `FPAction<I, O>` (class), line 7
- [x] `I.compose` (fun), line 9
- [x] `dispatcher` (fun), line 12
- [x] `I.willDo` (fun), line 15

`com/ivy/legacy/frp/monad/Res.kt`

- [x] `Res<out E, out T>` (class), line 7
- [x] `Res<E, T>.map` (fun), line 14
- [x] `(suspend (A) -> Res<E, T>).mapError` (fun), line 42
- [x] `(suspend () -> Res<E, T>).mapError` (fun), line 52
- [x] `(suspend (A) -> Res<E, T>).mapSuccess` (fun), line 64
- [x] `(suspend () -> Res<E, T>).mapSuccess` (fun), line 74
- [x] `(suspend () -> Res<E, T>).mapSuccess` (fun), line 84

`com/ivy/legacy/frp/monad/ResComposition.kt`

- [x] `(Action<A, Res<E, T1>>).thenIfSuccess` (fun), line 6
- [x] `(Action<A, Res<E, T1>>).thenIfSuccess` (fun), line 17
- [x] `(suspend (A) -> Res<E, T1>).thenIfSuccess` (fun), line 28
- [x] `(suspend (A) -> Res<E, T1>).thenIfSuccess` (fun), line 39
- [x] `(suspend () -> Res<E, T1>).thenIfSuccess` (fun), line 50
- [x] `(suspend () -> Res<E, T1>).thenIfSuccess` (fun), line 60

`com/ivy/legacy/frp/test/TestIdlingResource.kt`

- [x] `TestIdlingResource` (object), line 5
- [x] `increment` (fun), line 9
- [x] `decrement` (fun), line 13
- [x] `reset` (fun), line 17
- [x] `get` (fun), line 22

`com/ivy/legacy/frp/test/TestingContext.kt`

- [x] `TestingContext` (object), line 3

`com/ivy/legacy/notification/TransactionReminderLogic.kt`

- [ ] `TransactionReminderLogic` (class), line 14

## Notes

- 2026-12-11: Decision with the user: one pass, verified at the end (not phased). Bulk scripts allowed for this task.
- 2026-12-11: Done so far:
  - `frp` framework deleted (`Composition*`, `Utils`, `action/*`, `monad/*`, `test/*`, the deprecated `OnScreenStart`). Kept `Annotations.kt` (`@Pure`/`@SideEffect`, not deprecated). All 38 `FPAction` classes are now plain `@Inject` classes with `suspend operator fun invoke(...)` on `Dispatchers.IO`; their `then` chains are plain sequential code. `ExchangeAct.effect` replaces `::actInput then exchangeAct`. `Res` replaced by Arrow `Either` (`UpdateStartDayOfMonthAct`). `TestIdlingResource`/`TestingContext` calls removed (they did nothing; `inTest` was never set). Rewrote `HomeViewModel`, `HomeTab` (`forward`/`then2`), `PieChartAct`, and the frp bits in Categories, Transactions, Budgets, Reports, Settings.
  - Found while rewriting: `SaveTrnLocallyAct` never saved anything (it returned the save function without calling it) and had no callers; deleted. `UpdateAccCacheAct`/`UpdateCategoriesCacheAct` and `IvyWalletCtx`'s account/category maps deleted (repositories already cache).
  - `SharedPrefs` → `AppPreferences` (`shared/data/core/.../datastore/AppPreferences.kt`, keys in `AppPrefKeys`, same key names). The main DataStore (`ivy_wallet_datastore_v1`) now has a `SharedPreferencesMigration` from `ivy_wallet_prefs`, so existing users keep their settings. Logout already cleared the whole DataStore, so `removeAll()` was dropped. Backup JSON keeps the same `sharedPrefs` field and key names.
  - `IvyWalletCtx` split: `PeriodState` (start day of month + selected period) and `MainTabState` in `temp/legacy-code/.../legacy/state/` (they use legacy `TimePeriod`/`MainTab`, so they can't move out yet), `SystemPickers` (date picker, create/open file) in `shared/ui/core`, `AppIvyContext` (old-design theme/screen size). Composables read them through `LocalPeriodState`/`LocalMainTabState`/`LocalSystemPickers`, provided in `RootActivity` (defaults for previews). List states were never written (always null) → dropped. `moreMenuExpanded` → `rememberSaveable` in `HomeTab`. `dataBackupCompleted` was never read → dropped. `isPremium` was always true → inlined. Unused time picker removed.
  - Navigation: modal back stack, `onBackPressed` map and `onBackPressed()` removed. Modals use `BackHandler(enabled = visible)`. Main (Accounts → Home), Onboarding, Import and Transactions use `BackHandler`. In-screen back buttons go through `OnBackPressedDispatcher`. `RootActivity` falls back to `navigation.back()`.
  - New tests: `AppPreferencesTest` (unit), `LegacySharedPrefsMigrationTest` (instrumented, compiles; not run, no device). `BackupDataUseCaseTest` uses an in-memory DataStore.
  - Verified: `assembleDebug`, all `testDebugUnitTest` pass.
  - Left: `GlobalUtils` (`appContext`, `stringRes` in ~19 files, `refreshWidget`), the `*Logic` classes and `CustomerJourneyCardsProvider`, and the `Legacy*` helpers plus Reports `*Legacy` events (no longer use frp, but still exist because they take legacy `Transaction`, which is task 006). Not run yet: detekt, lint, Paparazzi, device check.

