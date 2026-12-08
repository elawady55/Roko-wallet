# Replace deprecated legacy logic and utilities

Status: todo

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

- [ ] `SharedPrefs` (class), line 7

## shared/ui/navigation

`com/ivy/navigation/Navigation.kt`

- [ ] `modalBackHandling` (val), line 18
- [ ] `onBackPressed` (val), line 21
- [ ] `ModalBackHandler` (class), line 28
- [ ] `lastModalBackHandlerId` (fun), line 34
- [ ] `onBackPressed` (fun), line 56

## temp/legacy-code

`com/ivy/legacy/IvyWalletCtx.kt`

- [ ] `IvyWalletCtx` (class), line 18
- [ ] `startDayOfMonth` (var), line 22
- [ ] `setStartDayOfMonth` (fun), line 26
- [ ] `categoryMap` (val), line 32
- [ ] `accountMap` (val), line 35
- [ ] `dataBackupCompleted` (var), line 39
- [ ] `initStartDayOfMonthInMemory` (fun), line 42
- [ ] `selectedPeriod` (var), line 48
- [ ] `selectedPeriodInitialized` (var), line 54
- [ ] `initSelectedPeriodInMemory` (fun), line 57
- [ ] `updateSelectedPeriodInMemory` (fun), line 72
- [ ] `transactionsListState` (var), line 77
- [ ] `categoriesListState` (var), line 80
- [ ] `accountsListState` (var), line 83
- [ ] `loanListState` (var), line 86
- [ ] `mainTab` (var), line 89
- [ ] `selectMainTab` (fun), line 93
- [ ] `moreMenuExpanded` (var), line 98
- [ ] `setMoreMenuExpanded` (fun), line 102
- [ ] `onShowDatePicker` (var), line 109
- [ ] `datePicker` (fun), line 121
- [ ] `isPremium` (var), line 141
- [ ] `createNewFile` (var), line 148
- [ ] `openFile` (var), line 151
- [ ] `reset` (fun), line 155

`com/ivy/legacy/LogoutLogic.kt`

- [ ] `LogoutLogic` (class), line 26

`com/ivy/legacy/domain/action/account/AccountByIdAct.kt`

- [ ] `UUID.compose` (fun), line 14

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

- [ ] `A.asParamTo` (fun), line 28
- [ ] `A.asParamTo` (fun), line 34
- [ ] `(() -> B).then` (fun), line 49
- [ ] `(() -> B).then` (fun), line 56
- [ ] `((A) -> B).then` (fun), line 72
- [ ] `(suspend () -> B).then` (fun), line 96
- [ ] `(suspend () -> B).then` (fun), line 103
- [ ] `(suspend (A) -> B).then` (fun), line 120
- [ ] `(suspend (A) -> B).then` (fun), line 130
- [ ] `(Action<A, B>).then` (fun), line 146
- [ ] `(Action<A, B>).then` (fun), line 154
- [ ] `(() -> B).thenInvokeAfter` (fun), line 183
- [ ] `(() -> B).thenInvokeAfter` (fun), line 190
- [ ] `(suspend () -> B).thenInvokeAfter` (fun), line 217
- [ ] `(suspend () -> B).thenInvokeAfter` (fun), line 226
- [ ] `(Action<Unit, B>).thenInvokeAfter` (fun), line 245
- [ ] `(Action<Unit, B>).thenInvokeAfter` (fun), line 254
- [ ] `(() -> C).fixUnit` (fun), line 264
- [ ] `(suspend () -> C).fixUnit` (fun), line 269
- [ ] `((Unit) -> C).fixUnit` (fun), line 274
- [ ] `(suspend (Unit) -> C).fixUnit` (fun), line 279
- [ ] `(Action<A, B>).lambda` (fun), line 285
- [ ] `(Action<Unit, B>).lambda` (fun), line 290
- [ ] `(A).lambda` (fun), line 295

`com/ivy/legacy/frp/Composition2.kt`

- [ ] `(() -> B).then2` (fun), line 27
- [ ] `((A) -> B).then2` (fun), line 33
- [ ] `forward` (fun), line 52

`com/ivy/legacy/frp/CompositionN.kt`

- [ ] `((A, B) -> C).then` (fun), line 7
- [ ] `((A, B) -> C).then` (fun), line 13
- [ ] `(suspend (A, B) -> C).then` (fun), line 19
- [ ] `((A, B, C) -> D).then` (fun), line 26

`com/ivy/legacy/frp/OnScreenStart.kt`

- [ ] `onScreenStart` (fun), line 10

`com/ivy/legacy/frp/Utils.kt`

- [ ] `List<A>.sumOfSuspend` (fun), line 3
- [ ] `Collection<A>.filterSuspend` (fun), line 14

`com/ivy/legacy/frp/action/Action.kt`

- [ ] `Action<in I, out O>` (class), line 8
- [ ] `I.willDo` (fun), line 10

`com/ivy/legacy/frp/action/CompositionFilter.kt`

- [ ] `(suspend (A) -> List<B>).thenFilter` (fun), line 3
- [ ] `(Action<A, List<B>>).thenFilter` (fun), line 12
- [ ] `(suspend () -> List<B>).thenFilter` (fun), line 21

`com/ivy/legacy/frp/action/CompositionMap.kt`

- [ ] `(suspend (A) -> List<B>).thenMap` (fun), line 3
- [ ] `(suspend () -> List<B>).thenMap` (fun), line 14

`com/ivy/legacy/frp/action/CompositionSum.kt`

- [ ] `(suspend (A) -> List<B>).thenSum` (fun), line 5
- [ ] `(Action<A, List<B>>).thenSum` (fun), line 19

`com/ivy/legacy/frp/action/FPAction.kt`

- [ ] `FPAction<I, O>` (class), line 7
- [ ] `I.compose` (fun), line 9
- [ ] `dispatcher` (fun), line 12
- [ ] `I.willDo` (fun), line 15

`com/ivy/legacy/frp/monad/Res.kt`

- [ ] `Res<out E, out T>` (class), line 7
- [ ] `Res<E, T>.map` (fun), line 14
- [ ] `(suspend (A) -> Res<E, T>).mapError` (fun), line 42
- [ ] `(suspend () -> Res<E, T>).mapError` (fun), line 52
- [ ] `(suspend (A) -> Res<E, T>).mapSuccess` (fun), line 64
- [ ] `(suspend () -> Res<E, T>).mapSuccess` (fun), line 74
- [ ] `(suspend () -> Res<E, T>).mapSuccess` (fun), line 84

`com/ivy/legacy/frp/monad/ResComposition.kt`

- [ ] `(Action<A, Res<E, T1>>).thenIfSuccess` (fun), line 6
- [ ] `(Action<A, Res<E, T1>>).thenIfSuccess` (fun), line 17
- [ ] `(suspend (A) -> Res<E, T1>).thenIfSuccess` (fun), line 28
- [ ] `(suspend (A) -> Res<E, T1>).thenIfSuccess` (fun), line 39
- [ ] `(suspend () -> Res<E, T1>).thenIfSuccess` (fun), line 50
- [ ] `(suspend () -> Res<E, T1>).thenIfSuccess` (fun), line 60

`com/ivy/legacy/frp/test/TestIdlingResource.kt`

- [ ] `TestIdlingResource` (object), line 5
- [ ] `increment` (fun), line 9
- [ ] `decrement` (fun), line 13
- [ ] `reset` (fun), line 17
- [ ] `get` (fun), line 22

`com/ivy/legacy/frp/test/TestingContext.kt`

- [ ] `TestingContext` (object), line 3

`com/ivy/legacy/notification/TransactionReminderLogic.kt`

- [ ] `TransactionReminderLogic` (class), line 14

## Notes
