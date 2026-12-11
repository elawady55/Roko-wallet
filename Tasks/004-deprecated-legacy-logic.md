# Replace deprecated legacy logic and utilities

Status: done

Legacy actions, `frp` helpers, `IvyWalletCtx`, navigation and utilities.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## feature/home

`com/ivy/home/customerjourney/CustomerJourneyCardsProvider.kt`

- [x] `CustomerJourneyCardsProvider` (class), line 28

## feature/reports

`com/ivy/reports/ReportScreenEvent.kt`

- [x] `SkipTransactionsLegacy` (class), line 19
- [x] `SkipTransactionLegacy` (class), line 23
- [x] `OnPayOrGetLegacy` (class), line 27

`com/ivy/reports/ReportViewModel.kt`

- [x] `payOrGetLegacy` (fun), line 578
- [x] `skipTransactionLegacy` (fun), line 612
- [x] `skipTransactionsLegacy` (fun), line 637

## shared/base

`com/ivy/base/legacy/GlobalUtils.kt`

- [x] `appContext` (var), line 9
- [x] `stringRes` (fun), line 12
- [x] `refreshWidget` (fun), line 21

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

- [x] `LogoutLogic` (class), line 26

`com/ivy/legacy/domain/action/account/AccountByIdAct.kt`

- [x] `UUID.compose` (fun), line 14

`com/ivy/legacy/domain/action/category/CategoryIncomeWithAccountFiltersAct.kt`

- [x] `LegacyCategoryIncomeWithAccountFiltersAct` (class), line 45

`com/ivy/legacy/domain/action/transaction/CalcTrnsIncomeExpenseAct.kt`

- [x] `LegacyCalcTrnsIncomeExpenseAct` (class), line 51

`com/ivy/legacy/domain/action/transaction/TrnsWithDateDivsAct.kt`

- [x] `LegacyTrnsWithDateDivsAct` (class), line 42

`com/ivy/legacy/domain/deprecated/logic/PlannedPaymentsLogic.kt`

- [x] `PlannedPaymentsLogic` (class), line 25
- [x] `payOrGetLegacy` (fun), line 160
- [x] `payOrGetLegacy` (fun), line 277

`com/ivy/legacy/domain/deprecated/logic/PreloadDataLogic.kt`

- [x] `PreloadDataLogic` (class), line 49

`com/ivy/legacy/domain/deprecated/logic/SmartTitleSuggestionsLogic.kt`

- [x] `SmartTitleSuggestionsLogic` (class), line 13
- [x] `List<Transaction>.extractUniqueTitles` (fun), line 93
- [x] `Set<String>.sortedByMostUsedFirst` (fun), line 104

`com/ivy/legacy/domain/deprecated/logic/WalletAccountLogic.kt`

- [x] `WalletAccountLogic` (class), line 26

`com/ivy/legacy/domain/deprecated/logic/WalletCategoryLogic.kt`

- [x] `WalletCategoryLogic` (class), line 26
- [x] `upcomingByCategoryLegacy` (fun), line 278
- [x] `upcomingUnspecifiedLegacy` (fun), line 305
- [x] `overdueByCategoryLegacy` (fun), line 372
- [x] `overdueUnspecifiedLegacy` (fun), line 400

`com/ivy/legacy/domain/deprecated/logic/currency/ExchangeRatesLogic.kt`

- [x] `ExchangeRatesLogic` (class), line 13
- [x] `Iterable<Transaction>.sumInBaseCurrency` (fun), line 120
- [x] `Iterable<PlannedPaymentRule>.sumByDoublePlannedInBaseCurrency` (fun), line 138

`com/ivy/legacy/domain/pure/exchange/ExchangeTrns.kt`

- [x] `exchangeInBaseCurrency` (fun), line 45
- [x] `exchangeInCurrency` (fun), line 119
- [x] `LegacyExchangeTrns` (object), line 139

`com/ivy/legacy/domain/pure/transaction/FoldTransactions.kt`

- [x] `LegacyFoldTransactions` (object), line 93
- [x] `sumTransactionsSuspendInternal` (fun), line 107
- [x] `sumTrns` (fun), line 130

`com/ivy/legacy/domain/pure/transaction/TrnDateDividers.kt`

- [x] `List<Transaction>.withDateDividers` (fun), line 36
- [x] `LegacyTrnDateDividers` (object), line 114
- [x] `List<com.ivy.base.legacy.Transaction>.withDateDividers` (fun), line 116

`com/ivy/legacy/domain/pure/transaction/TrnFunctions.kt`

- [x] `LegacyTrnFunctions` (object), line 58

`com/ivy/legacy/domain/pure/transaction/WalletValueFunctions.kt`

- [x] `WalletValueFunctionsLegacy` (object), line 99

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

- [x] `TransactionReminderLogic` (class), line 14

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
- 2026-12-11: Decision with the user: do all of the remaining part too, including the items that existed only for legacy `Transaction`.
- 2026-12-11: Finished.
  - `GlobalUtils` deleted. Composables use `stringResource`; display helpers that ran only in composition (`IntervalType.forDisplay`, `LastNTimeRange.forDisplay`, `TimePeriod.toDisplayShort/Long`, `Loan.humanReadableType`, `formatNicely`, `closeDay`, `determineBudgetType`) are now `@Composable`. VMs/actions that build strings inject `ResourceProvider` (fixed its vararg bug: `getString(resId, args)` passed the array instead of spreading it). The reminder worker uses its own context. Customer journey cards hold `@StringRes` ids. `refreshWidget` → `WalletBalanceWidgetReceiver.updateBroadcast(context)`.
  - Behavior changes: month names now come from `java.time` (`Month.getDisplayName`, standalone, first letter capitalized) instead of the 12 `R.string.january…` strings; translations may differ slightly. The expired "vote" customer journey card (shown only before 2025-07-28) was removed. Removed 14 now-unused strings (months, two auth log messages) from all 18 translations.
  - Legacy `Transaction` items: payment pay/skip goes through `payOrGet` with the domain model (callers convert with `toDomain(mapper)`, which now keeps tags). Reports events carry `TransactionId`s and load the domain transaction from the repository. Transactions, Categories, Pie chart and category history compute with the domain model (`CalcTrnsIncomeExpenseAct`, `CategoryIncomeWithAccountFiltersAct`, `TrnsWithDateDivsAct`); `TrnsWithRangeAndAccFiltersAct` now returns domain transactions from the repository. UI still shows legacy `Transaction` (task 006). Deleted every `Legacy*` act/object, the legacy `exchangeIn*` overloads, `WalletValueFunctionsLegacy`, both `withDateDividers`, the `*Legacy` functions in `WalletCategoryLogic`/`PlannedPaymentsLogic` and the Reports `*Legacy` events. `AllTrnsAct` (pass-through) replaced by `TransactionRepository.findAll()`.
  - Bugs fixed while moving pay/skip: `settleNow()` dropped the "paid for" date (now kept in `metadata.paidForDateTime`, as the legacy path did); `payOrGet(list)` filtered settled instead of unsettled transactions and discarded the settled copies.
  - Logic classes no longer deprecated: `ExchangeRatesLogic` (sum helpers are now members, base currency from `CurrencyRepository`), `PlannedPaymentsLogic` and `WalletCategoryLogic` (base currency from `CurrencyRepository`, due transactions from `TransactionRepository`), `SmartTitleSuggestionsLogic` (works on entities, no legacy model), `PreloadDataLogic`, `WalletAccountLogic`, `LogoutLogic`, `TransactionReminderLogic`, `CustomerJourneyCardsProvider`. They still use some read DAOs where no repository exists (planned payment rules, exchange rate lookup, title queries).
  - detekt: added `LocalSystemPickers`/`LocalPeriodState`/`LocalMainTabState` to `CompositionLocalAllowlist`; suppressed `DataClassTypedIDs` on `ReportScreenEvent` (false positive on `TransactionId`). Compose stability baseline: added the 8 helpers that became `@Composable` (value-returning, never restartable), removed `ivyWalletCtx` and `AddModalBackHandling`.
  - Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug` (no baseline changes needed), `./gradlew detekt` (run on its own; with tests in the same invocation Gradle reports an unrelated task-dependency problem), `:shared:data:core:compileDebugAndroidTestKotlin`.
  - Not clean / not run: `lintRelease` reports 1998 errors, almost all `RestrictedApi` in Room-generated code (`*_Impl.kt`); not checked against the previous commit. `scripts/composeStability.sh` still fails: besides the CRLF issue noted in task 3, it lists 5 composables from task 3 not in the baseline (`IvyTheme.<get-extraColors>`, `IvyTheme.<get-variant>`, `colorScheme`, `extraColors`, `AndroidDateTimePicker.Content`). Not run: `LegacySharedPrefsMigrationTest` and other instrumented tests (no device), and a manual check on a device (back handling, settings surviving the DataStore migration, month names, pay/skip planned payments).

- 2026-12-11: Follow-up (user request): one date picker everywhere. `SystemPickers.datePicker` (Choose period custom range, due date, recurring rule) now opens the same Material3 dialog as the transaction date (`AndroidDateTimePicker`) instead of the View-based `MaterialDatePicker`. `minDate`/`maxDate` are now real limits (`SelectableDates`: the range end can't be before the start and vice versa); before, they were only returned as the result when the dialog was cancelled. Fixed a day shift in `AndroidDateTimePicker`: Material3 uses UTC-midnight millis but they were converted with the device zone, so west of UTC the previous day could be shown and picked. Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug`, `detekt`. Not checked on a device.
