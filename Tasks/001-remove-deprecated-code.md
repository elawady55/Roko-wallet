# Remove all deprecated declarations

Status: in-progress

Remove every `@Deprecated` declaration from the codebase, replacing its usages first.

Scanned 2026-12-08: 622 declarations in 195 files. Line numbers are those of the annotation at scan time.

## Cautions

- **Database:** the deprecated `isSynced`, `isDeleted` and `lastSyncedTime` fields in `shared/data/core/.../db/entity` are Room columns, and `UserEntity` / `SettingsEntity` are tables. Removing them changes the schema: it needs a version bump, a migration and an instrumented test, and must keep users' data (including backup import compatibility).
- **Large items:** types such as the legacy `Transaction`, `Account`, `Category`, `Theme` and `SharedPrefs` are used widely. Each is its own migration.
- Work one module or type at a time, building and testing after each. Start with unused or small items.
- Not included: calls to deprecated library or Android APIs (compiler warnings).

## feature/budgets (2)

`com/ivy/budgets/BudgetModal.kt`

- [ ] `BudgetModalData` (class), line 55
- [ ] `BoxWithConstraintsScope.BudgetModal` (fun), line 67

## feature/home (1)

`com/ivy/home/customerjourney/CustomerJourneyCardsProvider.kt`

- [ ] `CustomerJourneyCardsProvider` (class), line 28

## feature/main (1)

`com/ivy/main/MainBottomBar.kt`

- [ ] `BoxWithConstraintsScope.BottomBar` (fun), line 75

## feature/reports (6)

`com/ivy/reports/ReportScreenEvent.kt`

- [ ] `SkipTransactionsLegacy` (class), line 19
- [ ] `SkipTransactionLegacy` (class), line 23
- [ ] `OnPayOrGetLegacy` (class), line 27

`com/ivy/reports/ReportViewModel.kt`

- [ ] `payOrGetLegacy` (fun), line 578
- [ ] `skipTransactionLegacy` (fun), line 612
- [ ] `skipTransactionsLegacy` (fun), line 637

## shared/base (13)

`com/ivy/base/legacy/DateTimeUtil.kt`

- [ ] `ZonedDateTime.format` (fun), line 10
- [ ] `Long.epochMilliToDateTime` (fun), line 15
- [ ] `LocalDateTime.toEpochMilli` (fun), line 19

`com/ivy/base/legacy/FileUtil.kt`

- [x] `saveFile` (fun), line 13

`com/ivy/base/legacy/GlobalUtils.kt`

- [ ] `appContext` (var), line 9
- [ ] `stringRes` (fun), line 12
- [ ] `refreshWidget` (fun), line 21

`com/ivy/base/legacy/LegacyTag.kt`

- [ ] `LegacyTag` (class), line 7

`com/ivy/base/legacy/SharedPrefs.kt`

- [ ] `SharedPrefs` (class), line 7

`com/ivy/base/legacy/Theme.kt`

- [ ] `Theme` (class), line 5

`com/ivy/base/legacy/Transaction.kt`

- [ ] `Transaction` (class), line 16

`com/ivy/base/legacy/TransactionHistoryItem.kt`

- [ ] `TransactionHistoryItem` (interface), line 5

`com/ivy/base/time/TimeConversionExt.kt`

- [ ] `Instant.convertToLocal` (fun), line 7

## shared/data/core (28)

`com/ivy/data/datastore/DatastoreKeys.kt`

- [ ] `GITHUB_OWNER` (val), line 9
- [ ] `GITHUB_REPO` (val), line 12
- [ ] `GITHUB_PAT` (val), line 15
- [ ] `GITHUB_LAST_BACKUP_EPOCH_SEC` (val), line 18

`com/ivy/data/db/dao/read/TransactionDao.kt`

- [ ] `findAll_LIMIT_1` (fun), line 16

`com/ivy/data/db/dao/read/UserDao.kt`

- [ ] `UserDao` (interface), line 10

`com/ivy/data/db/entity/AccountEntity.kt`

- [ ] `isSynced` (val), line 29
- [ ] `isDeleted` (val), line 32

`com/ivy/data/db/entity/BudgetEntity.kt`

- [ ] `isSynced` (val), line 26
- [ ] `isDeleted` (val), line 29

`com/ivy/data/db/entity/CategoryEntity.kt`

- [ ] `isSynced` (val), line 25
- [ ] `isDeleted` (val), line 28

`com/ivy/data/db/entity/LoanEntity.kt`

- [ ] `isSynced` (val), line 37
- [ ] `isDeleted` (val), line 40

`com/ivy/data/db/entity/LoanRecordEntity.kt`

- [ ] `isSynced` (val), line 42
- [ ] `isDeleted` (val), line 45

`com/ivy/data/db/entity/PlannedPaymentRuleEntity.kt`

- [ ] `isSynced` (val), line 44
- [ ] `isDeleted` (val), line 47

`com/ivy/data/db/entity/SettingsEntity.kt`

- [ ] `SettingsEntity` (class), line 13
- [ ] `isSynced` (val), line 27
- [ ] `isDeleted` (val), line 30

`com/ivy/data/db/entity/TagAssociationEntity.kt`

- [ ] `lastSyncedTime` (val), line 24
- [ ] `isDeleted` (val), line 29

`com/ivy/data/db/entity/TagEntity.kt`

- [ ] `isDeleted` (val), line 38
- [ ] `lastSyncedTime` (val), line 42

`com/ivy/data/db/entity/TransactionEntity.kt`

- [ ] `isSynced` (val), line 60
- [ ] `isDeleted` (val), line 63

`com/ivy/data/db/entity/UserEntity.kt`

- [ ] `UserEntity` (class), line 15

## shared/ui/navigation (5)

`com/ivy/navigation/Navigation.kt`

- [ ] `modalBackHandling` (val), line 18
- [ ] `onBackPressed` (val), line 21
- [ ] `ModalBackHandler` (class), line 28
- [ ] `lastModalBackHandlerId` (fun), line 34
- [ ] `onBackPressed` (fun), line 56

## temp/legacy-code (395)

`com/ivy/legacy/IvyComposeApp.kt`

- [ ] `ivyWalletCtx` (fun), line 27
- [ ] `rootView` (fun), line 31
- [ ] `rootActivity` (fun), line 35
- [ ] `IvyWalletComponentPreview` (fun), line 42
- [ ] `IvyWalletPreview` (fun), line 62
- [ ] `appDesign` (fun), line 79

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
- [x] `timePicker` (fun), line 131
- [ ] `isPremium` (var), line 141
- [x] `googleSignIn` (var), line 145
- [ ] `createNewFile` (var), line 148
- [ ] `openFile` (var), line 151
- [ ] `reset` (fun), line 155

`com/ivy/legacy/LogoutLogic.kt`

- [ ] `LogoutLogic` (class), line 26

`com/ivy/legacy/data/DueSection.kt`

- [ ] `LegacyDueSection` (class), line 8
- [x] `DueSection` (class), line 16

`com/ivy/legacy/data/datastore/IvyDataStore.kt`

- [ ] `IvyDataStore` (class), line 14
- [ ] `Context.dataStore` (val), line 19
- [ ] `insert` (fun), line 22
- [ ] `insert` (fun), line 29
- [ ] `remove` (fun), line 39
- [ ] `get` (fun), line 46

`com/ivy/legacy/data/model/FromToTimeRange.kt`

- [ ] `Iterable<Transaction>.filterUpcomingLegacy` (fun), line 68
- [ ] `Iterable<Transaction>.filterOverdueLegacy` (fun), line 89

`com/ivy/legacy/datamodel/Account.kt`

- [ ] `Account` (class), line 17

`com/ivy/legacy/datamodel/Budget.kt`

- [ ] `Budget` (class), line 7

`com/ivy/legacy/datamodel/Category.kt`

- [ ] `Category` (class), line 7

`com/ivy/legacy/datamodel/ExchangeRate.kt`

- [ ] `ExchangeRate` (class), line 6

`com/ivy/legacy/datamodel/Loan.kt`

- [ ] `Loan` (class), line 10

`com/ivy/legacy/datamodel/LoanRecord.kt`

- [ ] `LoanRecord` (class), line 9

`com/ivy/legacy/datamodel/PlannedPaymentRule.kt`

- [ ] `PlannedPaymentRule` (class), line 10

`com/ivy/legacy/datamodel/Settings.kt`

- [ ] `Settings` (class), line 9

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

- [x] `A.asParamTo2` (fun), line 20
- [ ] `(() -> B).then2` (fun), line 27
- [ ] `((A) -> B).then2` (fun), line 33
- [x] `((A) -> Option<B>).thenMaybe2` (fun), line 39
- [x] `((A) -> Option<Unit>).fixUnit2` (fun), line 48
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
- [x] `tryOp` (fun), line 19
- [x] `tryOpWithParam` (fun), line 30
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

`com/ivy/legacy/frp/view/FRPComposable.kt`

- [x] `BoxWithConstraintsScope.FRP` (fun), line 11

`com/ivy/legacy/frp/viewmodel/FRPViewModel.kt`

- [x] `FRPViewModel<S, E>` (class), line 10

`com/ivy/legacy/frp/viewmodel/ViewmodelUtils.kt`

- [x] `MutableStateFlow<T>.readOnly` (fun), line 6

`com/ivy/legacy/legacy/ui/IvyColorPicker.kt`

- [ ] `IvyColor` (class), line 43
- [ ] `ColumnScope.IvyColorPicker` (fun), line 49

`com/ivy/legacy/legacy/ui/theme/IvyColors.kt`

- [ ] `White` (val), line 17
- [ ] `Black` (val), line 20
- [ ] `Ivy` (val), line 24
- [ ] `Blue` (val), line 27
- [ ] `Green` (val), line 30
- [ ] `Orange` (val), line 33
- [ ] `Red` (val), line 36
- [ ] `Red3` (val), line 39
- [ ] `IvyLight` (val), line 43
- [ ] `GreenLight` (val), line 46
- [ ] `OrangeLight` (val), line 49
- [ ] `RedLight` (val), line 52
- [ ] `Red3Light` (val), line 55
- [ ] `IvyDark` (val), line 59
- [ ] `Purple1Dark` (val), line 62
- [ ] `GreenDark` (val), line 67
- [ ] `OrangeDark` (val), line 70
- [ ] `MediumBlack` (val), line 74
- [ ] `Gray` (val), line 77
- [ ] `MediumWhite` (val), line 80
- [ ] `Transparent` (val), line 83
- [ ] `GradientRed` (val), line 86
- [ ] `GradientGreen` (val), line 91
- [ ] `GradientOrangeRevert` (val), line 94
- [ ] `GradientIvy` (val), line 97
- [ ] `Modifier.gradientCutBackgroundTop` (fun), line 100
- [ ] `Modifier.gradientCutBackgroundBottom` (fun), line 119
- [ ] `pureBlur` (fun), line 134
- [ ] `mediumBlur` (fun), line 138
- [ ] `gradientExpenses` (fun), line 142
- [ ] `Gradient` (class), line 146
- [ ] `from` (fun), line 152
- [ ] `from` (fun), line 156
- [ ] `solid` (fun), line 162
- [ ] `black` (fun), line 165
- [ ] `asHorizontalBrush` (fun), line 170
- [ ] `asVerticalBrush` (fun), line 173
- [ ] `findContrastTextColor` (fun), line 177
- [ ] `isDarkColor` (fun), line 182
- [ ] `isDarkColor` (fun), line 187
- [ ] `Color.dynamicContrast` (fun), line 192
- [ ] `Color.lighten` (fun), line 226
- [ ] `Color.darken` (fun), line 234
- [ ] `Color.toHSVSpec` (fun), line 242
- [ ] `HSVSpec` (class), line 250
- [ ] `Color.hsv` (fun), line 257
- [ ] `Int.toComposeColor` (fun), line 277

`com/ivy/legacy/legacy/ui/theme/components/AddPrimaryAttributeButton.kt`

- [ ] `AddPrimaryAttributeButton` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/components/BackBottomBar.kt`

- [ ] `BoxWithConstraintsScope.BackBottomBar` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/BalanceRow.kt`

- [ ] `BalanceRowMedium` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/components/BudgetBattery.kt`

- [ ] `BudgetBattery` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/components/BufferBattery.kt`

- [ ] `BufferBattery` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/ChangeTransactionTypeModal.kt`

- [ ] `BoxWithConstraintsScope.ChangeTransactionTypeModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/components/CircleButtons.kt`

- [ ] `CloseButton` (fun), line 23
- [ ] `CircleButton` (fun), line 37
- [ ] `CircleButtonFilled` (fun), line 61
- [ ] `CircleButtonFilledGradient` (fun), line 84
- [ ] `BackButton` (fun), line 107

`com/ivy/legacy/legacy/ui/theme/components/CurrencyPicker.kt`

- [ ] `CurrencyPicker` (fun), line 64
- [ ] `SearchInput` (fun), line 139

`com/ivy/legacy/legacy/ui/theme/components/CustomExchangeRateCard.kt`

- [ ] `CustomExchangeRateCard` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/DateTimeRow.kt`

- [x] `getTrueDate` (fun), line 59

`com/ivy/legacy/legacy/ui/theme/components/DeleteButton.kt`

- [ ] `DeleteButton` (fun), line 12

`com/ivy/legacy/legacy/ui/theme/components/GradientCut.kt`

- [ ] `BoxWithConstraintsScope.GradientCutBottom` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/IntervalPickerRow.kt`

- [ ] `IntervalPickerRow` (fun), line 41

`com/ivy/legacy/legacy/ui/theme/components/ItemIcon.kt`

- [x] `ItemIconL` (fun), line 23
- [ ] `ItemIconMDefaultIcon` (fun), line 43
- [ ] `ItemIconM` (fun), line 66
- [ ] `ItemIconSDefaultIcon` (fun), line 86
- [ ] `ItemIconS` (fun), line 109
- [ ] `ItemIcon` (fun), line 129
- [ ] `getCustomIconIdS` (fun), line 184
- [ ] `getCustomIconId` (fun), line 199
- [ ] `IconInfo` (class), line 246
- [ ] `IconStyle` (class), line 254
- [ ] `fallbackToNewIconFormat` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/components/IvyBasicTextField.kt`

- [ ] `IvyBasicTextField` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyBorderButton.kt`

- [ ] `IvyBorderButton` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyButton.kt`

- [ ] `IvyButton` (fun), line 37

`com/ivy/legacy/legacy/ui/theme/components/IvyCheckbox.kt`

- [ ] `IvyCheckbox` (fun), line 28
- [ ] `IvyCheckboxWithText` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/components/IvyChecklistTextField.kt`

- [x] `IvyChecklistTextField` (fun), line 36

`com/ivy/legacy/legacy/ui/theme/components/IvyCircleButton.kt`

- [ ] `IvyCircleButton` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/IvyComponents.kt`

- [ ] `ActionsRow` (fun), line 15

`com/ivy/legacy/legacy/ui/theme/components/IvyDescriptionTextField.kt`

- [ ] `IvyDescriptionTextField` (fun), line 32

`com/ivy/legacy/legacy/ui/theme/components/IvyDivider.kt`

- [ ] `IvyDividerLine` (fun), line 14
- [ ] `IvyDividerLineRounded` (fun), line 27

`com/ivy/legacy/legacy/ui/theme/components/IvyDividerDot.kt`

- [ ] `IvyDividerDot` (fun), line 14

`com/ivy/legacy/legacy/ui/theme/components/IvyIcon.kt`

- [ ] `IvyIcon` (fun), line 11

`com/ivy/legacy/legacy/ui/theme/components/IvyNameTextFieldValue.kt`

- [ ] `IvyNameTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyNumberTextField.kt`

- [ ] `IvyNumberTextField` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedButton.kt`

- [ ] `IvyOutlinedButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedTextField.kt`

- [ ] `IvyOutlinedTextField` (fun), line 33

`com/ivy/legacy/legacy/ui/theme/components/IvySwitch.kt`

- [ ] `IvySwitch` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/components/IvyTitleTextField.kt`

- [ ] `ColumnScope.IvyTitleTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyToolbar.kt`

- [ ] `BackButtonType` (class), line 13
- [ ] `IvyToolbar` (fun), line 18

`com/ivy/legacy/legacy/ui/theme/components/ListItem.kt`

- [ ] `ListItem` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/OnboardingComponents.kt`

- [ ] `OnboardingButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/ProgressBar.kt`

- [ ] `ProgressBar` (fun), line 19

`com/ivy/legacy/legacy/ui/theme/components/ReorderModal.kt`

- [ ] `BoxScope.ReorderModalSingleType` (fun), line 36
- [ ] `BoxScope.ReorderModal` (fun), line 78
- [ ] `Adapter<T>` (class), line 180

`com/ivy/legacy/legacy/ui/theme/components/WrapContentRow.kt`

- [ ] `WrapContentRow` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/charts/linechart/IvyLineChart.kt`

- [x] `Value` (class), line 43
- [x] `Function` (class), line 49
- [x] `TapEvent` (class), line 64
- [x] `FunctionPoint` (class), line 70
- [x] `yValues` (fun), line 77
- [x] `DrawScope.drawTappedPoint` (fun), line 95
- [x] `DrawScope.drawFunctions` (fun), line 133
- [x] `DrawScope.drawFunction` (fun), line 167
- [x] `calculateXCoordinate` (fun), line 252
- [x] `IvyLineChart` (fun), line 288
- [x] `IvyChart` (fun), line 331

`com/ivy/legacy/legacy/ui/theme/modal/AddKeywordModal.kt`

- [ ] `BoxWithConstraintsScope.AddKeywordModal` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/modal/BufferModal.kt`

- [ ] `BufferModalData` (class), line 17
- [ ] `BoxWithConstraintsScope.BufferModal` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/modal/ChooseIconModal.kt`

- [ ] `ICON_PICKER_ICONS_PER_ROW` (val), line 49
- [ ] `BoxWithConstraintsScope.ChooseIconModal` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/modal/ChoosePeriodModal.kt`

- [ ] `ChoosePeriodModalData` (class), line 66
- [ ] `BoxWithConstraintsScope.ChoosePeriodModal` (fun), line 73
- [ ] `MonthYear` (class), line 240

`com/ivy/legacy/legacy/ui/theme/modal/ChooseStartDateOfMonthModal.kt`

- [ ] `BoxWithConstraintsScope.ChooseStartDateOfMonthModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/CurrencyModal.kt`

- [ ] `BoxWithConstraintsScope.CurrencyModal` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/modal/DeleteModal.kt`

- [ ] `BoxWithConstraintsScope.DeleteModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/IvyModal.kt`

- [ ] `DURATION_BACKGROUND_BLUR_ANIM` (val), line 64
- [ ] `DURATION_MODAL_ANIM` (val), line 67
- [ ] `BoxScope.IvyModal` (fun), line 70
- [ ] `ModalBackHandling` (fun), line 198
- [ ] `AddModalBackHandling` (fun), line 214
- [ ] `ModalActionsRow` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalComponents.kt`

- [ ] `ModalDynamicPrimaryAction` (fun), line 23
- [ ] `ModalSet` (fun), line 65
- [ ] `ModalCheck` (fun), line 81
- [ ] `ModalAddSave` (fun), line 98
- [ ] `ModalSave` (fun), line 118
- [ ] `ModalAdd` (fun), line 134
- [ ] `ModalNegativeButton` (fun), line 150
- [ ] `ModalPositiveButton` (fun), line 167
- [ ] `ModalDelete` (fun), line 186
- [ ] `ModalTitle` (fun), line 205
- [ ] `ModalSkip` (fun), line 220

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalDomainComponents.kt`

- [ ] `ModalAmountSection` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/modal/LoanModal.kt`

- [ ] `LoanModalData` (class), line 76
- [ ] `BoxWithConstraintsScope.LoanModal` (fun), line 88

`com/ivy/legacy/legacy/ui/theme/modal/LoanRecordModal.kt`

- [ ] `LoanRecordModalData` (class), line 65
- [ ] `BoxWithConstraintsScope.LoanRecordModal` (fun), line 78

`com/ivy/legacy/legacy/ui/theme/modal/MonthPickerModal.kt`

- [x] `BoxWithConstraintsScope.MonthPickerModal` (fun), line 43

`com/ivy/legacy/legacy/ui/theme/modal/NameModal.kt`

- [ ] `BoxWithConstraintsScope.NameModal` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/modal/ProgressModal.kt`

- [ ] `BoxWithConstraintsScope.ProgressModal` (fun), line 21

`com/ivy/legacy/legacy/ui/theme/modal/RecurringRuleModal.kt`

- [ ] `RecurringRuleModalData` (class), line 65
- [ ] `BoxWithConstraintsScope.RecurringRuleModal` (fun), line 74

`com/ivy/legacy/legacy/ui/theme/modal/edit/AccountModal.kt`

- [ ] `AccountModalData` (class), line 53
- [ ] `BoxWithConstraintsScope.AccountModal` (fun), line 64

`com/ivy/legacy/legacy/ui/theme/modal/edit/AmountModal.kt`

- [ ] `BoxWithConstraintsScope.AmountModal` (fun), line 65

`com/ivy/legacy/legacy/ui/theme/modal/edit/CalculatorModal.kt`

- [ ] `BoxWithConstraintsScope.CalculatorModal` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/modal/edit/CategoryModal.kt`

- [ ] `CategoryModalData` (class), line 59
- [ ] `BoxWithConstraintsScope.CategoryModal` (fun), line 66

`com/ivy/legacy/legacy/ui/theme/modal/edit/ChooseCategoryModal.kt`

- [ ] `BoxWithConstraintsScope.ChooseCategoryModal` (fun), line 58
- [ ] `AddNewButton` (fun), line 263
- [ ] `AddNewCategory` (class), line 284

`com/ivy/legacy/legacy/ui/theme/modal/edit/DescriptionModal.kt`

- [ ] `BoxWithConstraintsScope.DescriptionModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/wallet/AmountCurrency.kt`

- [ ] `AmountCurrencyB2Row` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/wallet/PeriodSelector.kt`

- [ ] `PeriodSelector` (fun), line 35

`com/ivy/legacy/notification/TransactionReminderLogic.kt`

- [ ] `TransactionReminderLogic` (class), line 14

`com/ivy/legacy/ui/SearchInput.kt`

- [ ] `SearchInput` (fun), line 25

`com/ivy/legacy/ui/component/IncomeExpenseCards.kt`

- [ ] `IncomeExpensesCards` (fun), line 40

`com/ivy/legacy/ui/component/ItemStatisticToolbar.kt`

- [ ] `ItemStatisticToolbar` (fun), line 22

`com/ivy/legacy/ui/component/edit/PrimaryAttributeColumn.kt`

- [ ] `PrimaryAttributeColumn` (fun), line 31

`com/ivy/legacy/ui/component/edit/TransactionDateTime.kt`

- [ ] `TransactionDateTime` (fun), line 32

`com/ivy/legacy/ui/component/edit/core/Category.kt`

- [ ] `Category` (fun), line 20

`com/ivy/legacy/ui/component/edit/core/Description.kt`

- [ ] `Description` (fun), line 22

`com/ivy/legacy/ui/component/edit/core/DueDate.kt`

- [ ] `DueDate` (fun), line 30

`com/ivy/legacy/ui/component/edit/core/EditBottomSheet.kt`

- [ ] `SWIPE_UP_EXPANDED_THRESHOLD` (val), line 94
- [ ] `BoxWithConstraintsScope.EditBottomSheet` (fun), line 98

`com/ivy/legacy/ui/component/edit/core/Title.kt`

- [ ] `ColumnScope.Title` (fun), line 38

`com/ivy/legacy/ui/component/edit/core/Toolbar.kt`

- [ ] `Toolbar` (fun), line 32

`com/ivy/legacy/ui/component/transaction/HistoryDateDivider.kt`

- [ ] `HistoryDateDivider` (fun), line 30

`com/ivy/legacy/ui/component/transaction/TransactionCard.kt`

- [ ] `TransactionCard` (fun), line 95

`com/ivy/legacy/ui/component/transaction/TransactionSectionDivider.kt`

- [ ] `SectionDivider` (fun), line 35

`com/ivy/legacy/ui/component/transaction/Transactions.kt`

- [ ] `LazyListScope.transactions` (fun), line 40

`com/ivy/legacy/ui/component/transaction/TransactionsDividerLine.kt`

- [ ] `TransactionsDividerLine` (fun), line 12

`com/ivy/legacy/ui/component/transaction/Utils.kt`

- [ ] `category` (fun), line 9
- [ ] `account` (fun), line 19

`com/ivy/legacy/utils/ComposeExt.kt`

- [ ] `windowInsets` (fun), line 24
- [ ] `statusBarInset` (fun), line 31
- [ ] `navigationBarInset` (fun), line 38
- [ ] `navigationBarInsets` (fun), line 44
- [ ] `keyboardOnlyWindowInsets` (fun), line 51
- [ ] `densityScope` (fun), line 60
- [ ] `onScreenStart` (fun), line 66
- [ ] `Modifier.consumeClicks` (fun), line 84
- [ ] `Modifier.clickableNoIndication` (fun), line 90
- [ ] `Modifier.drawColoredShadow` (fun), line 103
- [ ] `selectEndTextFieldValue` (fun), line 136
- [ ] `Dp.toDensityPx` (fun), line 142
- [ ] `Int.toDensityDp` (fun), line 146
- [ ] `Float.toDensityDp` (fun), line 150
- [ ] `openUrl` (fun), line 154

`com/ivy/legacy/utils/DateExt.kt`

- [x] `timeNowLocal` (fun), line 20
- [x] `dateNowLocal` (fun), line 23
- [ ] `timeNowUTC` (fun), line 26
- [x] `timeUTC` (fun), line 30
- [ ] `dateNowUTC` (fun), line 34
- [x] `startOfDayNowUTC` (fun), line 38
- [ ] `LocalDateTime.formatNicely` (fun), line 45
- [x] `LocalDateTime.formatNicelyWithTime` (fun), line 88
- [x] `LocalDateTime.formatLocalTime` (fun), line 129
- [x] `LocalDate.formatDateOnly` (fun), line 136
- [x] `LocalDate.formatDateOnlyWithYear` (fun), line 139
- [x] `LocalDate.formatDateWeekDayLong` (fun), line 143
- [ ] `LocalDate.formatNicely` (fun), line 147
- [x] `LocalDateTime.convertUTCtoLocal` (fun), line 206
- [x] `LocalDateTime.convertUTCto` (fun), line 211
- [x] `LocalTime.convertLocalToUTC` (fun), line 216
- [x] `LocalTime.convertUTCToLocal` (fun), line 222
- [ ] `LocalDateTime.convertLocalToUTC` (fun), line 228

`com/ivy/legacy/utils/UIExt.kt`

- [ ] `keyboardVisibleState` (fun), line 26
- [ ] `View.addKeyboardListener` (fun), line 44
- [ ] `isKeyboardOpen` (fun), line 65
- [ ] `convertDpToPixel` (fun), line 76
- [ ] `convertDpToPixel` (fun), line 81
- [ ] `setStatusBarDarkTextCompat` (fun), line 86
- [ ] `setStatusBarDarkTextCompat` (fun), line 96
- [ ] `WindowInsetsController.setStatusBarDarkText` (fun), line 106
- [ ] `setStatusBarDarkTextOld` (fun), line 115
- [ ] `lerp` (fun), line 125
- [ ] `lerp` (fun), line 130
- [ ] `lerp` (fun), line 135
- [ ] `colorLerp` (fun), line 140
- [ ] `hideKeyboard` (fun), line 145

`com/ivy/legacy/utils/UiText.kt`

- [x] `UiText` (interface), line 8
- [x] `DynamicString` (class), line 11
- [x] `StringResource` (class), line 15
- [x] `asString` (fun), line 22

## temp/old-design (171)

`com/ivy/design/IvyColorPicker.kt`

- [ ] `IVY_COLOR_PICKER_COLORS_FREE` (val), line 55
- [ ] `IVY_COLOR_PICKER_COLORS_PREMIUM` (val), line 63

`com/ivy/design/IvyContext.kt`

- [ ] `IvyContext` (class), line 8
- [ ] `theme` (var), line 10
- [ ] `screenWidth` (var), line 14
- [ ] `screenHeight` (var), line 20
- [ ] `switchTheme` (fun), line 26

`com/ivy/design/api/IvyDesign.kt`

- [ ] `IvyDesign` (interface), line 9
- [ ] `context` (fun), line 11
- [ ] `typography` (fun), line 14
- [ ] `colors` (fun), line 17
- [ ] `shapes` (fun), line 20

`com/ivy/design/api/IvyUI.kt`

- [ ] `LocalTimeConverter` (val), line 22
- [ ] `LocalTimeProvider` (val), line 26
- [ ] `LocalTimeFormatter` (val), line 30
- [ ] `IvyUI` (fun), line 34
- [ ] `ivyContext` (fun), line 86

`com/ivy/design/api/systems/IvyWalletDesign.kt`

- [ ] `IvyWalletDesign` (class), line 16
- [ ] `typography` (fun), line 23
- [ ] `colors` (fun), line 115
- [ ] `shapes` (fun), line 198

`com/ivy/design/l0_system/Colors.kt`

- [ ] `White` (val), line 11
- [ ] `Black` (val), line 14
- [ ] `Ivy` (val), line 18
- [ ] `Purple` (val), line 21
- [ ] `Purple1` (val), line 24
- [ ] `Purple2` (val), line 27
- [ ] `Blue` (val), line 30
- [ ] `Blue2` (val), line 33
- [ ] `Blue3` (val), line 36
- [ ] `Green` (val), line 39
- [ ] `Green2` (val), line 42
- [ ] `Green3` (val), line 45
- [ ] `Green4` (val), line 48
- [ ] `Yellow` (val), line 51
- [ ] `Orange` (val), line 54
- [ ] `Orange2` (val), line 57
- [ ] `Orange3` (val), line 60
- [ ] `Red` (val), line 63
- [ ] `Red2` (val), line 66
- [ ] `Red3` (val), line 69
- [ ] `IvyLight` (val), line 73
- [ ] `Purple1Light` (val), line 76
- [ ] `Purple2Light` (val), line 79
- [ ] `BlueLight` (val), line 82
- [ ] `Blue2Light` (val), line 85
- [ ] `Blue3Light` (val), line 88
- [ ] `GreenLight` (val), line 91
- [ ] `Green2Light` (val), line 94
- [ ] `Green3Light` (val), line 97
- [ ] `Green4Light` (val), line 100
- [ ] `YellowLight` (val), line 103
- [ ] `OrangeLight` (val), line 106
- [ ] `Orange2Light` (val), line 109
- [ ] `Orange3Light` (val), line 112
- [ ] `RedLight` (val), line 115
- [ ] `Red2Light` (val), line 118
- [ ] `Red3Light` (val), line 121
- [ ] `IvyDark` (val), line 125
- [ ] `Purple1Dark` (val), line 128
- [ ] `Purple2Dark` (val), line 131
- [ ] `BlueDark` (val), line 134
- [ ] `Blue2Dark` (val), line 137
- [ ] `Blue3Dark` (val), line 140
- [ ] `GreenDark` (val), line 143
- [ ] `Green2Dark` (val), line 146
- [ ] `Green3Dark` (val), line 149
- [ ] `Green4Dark` (val), line 152
- [ ] `YellowDark` (val), line 155
- [ ] `OrangeDark` (val), line 158
- [ ] `Orange2Dark` (val), line 161
- [ ] `Orange3Dark` (val), line 164
- [ ] `RedDark` (val), line 167
- [ ] `Red2Dark` (val), line 170
- [ ] `Red3Dark` (val), line 173
- [ ] `TrueBlack` (val), line 177
- [ ] `MediumBlack` (val), line 180
- [ ] `Gray` (val), line 183
- [ ] `MediumWhite` (val), line 186
- [ ] `Transparent` (val), line 189
- [ ] `GradientGreen` (val), line 192
- [ ] `Gradient` (class), line 195
- [ ] `from` (fun), line 202
- [ ] `solid` (fun), line 208
- [ ] `black` (fun), line 211
- [ ] `asHorizontalBrush` (fun), line 216
- [ ] `findContrastTextColor` (fun), line 220
- [ ] `isDarkColor` (fun), line 225
- [ ] `isDarkColor` (fun), line 230
- [ ] `Color.asBrush` (fun), line 235
- [ ] `Color.dynamicContrast` (fun), line 240
- [ ] `Color.lighten` (fun), line 271
- [ ] `Color.darken` (fun), line 279
- [ ] `Color.toHSVSpec` (fun), line 287
- [ ] `HSVSpec` (class), line 295
- [ ] `Color.hsv` (fun), line 302
- [ ] `Int.toComposeColor` (fun), line 322

`com/ivy/design/l0_system/IvyColors.kt`

- [ ] `IvyColors` (interface), line 5

`com/ivy/design/l0_system/IvyShapes.kt`

- [ ] `IvyShapes` (class), line 7

`com/ivy/design/l0_system/IvyTheme.kt`

- [ ] `LocalIvyColors` (val), line 18
- [ ] `LocalIvyTypography` (val), line 21
- [ ] `LocalIvyShapes` (val), line 24
- [ ] `UI` (object), line 27
- [ ] `IvyTheme` (fun), line 45

`com/ivy/design/l0_system/IvyTypography.kt`

- [ ] `IvyTypography` (interface), line 5

`com/ivy/design/l0_system/TypographyExt.kt`

- [ ] `TextStyle.colorAs` (fun), line 9
- [ ] `TextStyle.style` (fun), line 12

`com/ivy/design/l1_buildingBlocks/ColumnRoot.kt`

- [ ] `ColumnRoot` (fun), line 14

`com/ivy/design/l1_buildingBlocks/Dividers.kt`

- [x] `DividerH` (fun), line 16
- [x] `DividerV` (fun), line 44
- [ ] `RowScope.DividerW` (fun), line 72
- [ ] `Divider` (fun), line 89
- [x] `DividerSize` (class), line 102
- [x] `Fixed` (class), line 104
- [x] `FillMax` (class), line 107

`com/ivy/design/l1_buildingBlocks/IvyIcon.kt`

- [ ] `IvyIcon` (fun), line 20
- [ ] `IvyIconScaled` (fun), line 36
- [ ] `IconScale` (class), line 73

`com/ivy/design/l1_buildingBlocks/IvyText.kt`

- [ ] `IvyText` (fun), line 11

`com/ivy/design/l1_buildingBlocks/Shapes.kt`

- [ ] `Shape` (fun), line 17
- [x] `ShapeOutlined` (fun), line 35

`com/ivy/design/l1_buildingBlocks/Spacers.kt`

- [ ] `SpacerVer` (fun), line 8
- [ ] `SpacerHor` (fun), line 16
- [ ] `RowScope.SpacerWeight` (fun), line 24

`com/ivy/design/l1_buildingBlocks/data/Background.kt`

- [ ] `Background` (class), line 16
- [ ] `Solid` (class), line 18
- [ ] `Outlined` (class), line 35
- [ ] `None` (object), line 55
- [ ] `Modifier.background` (fun), line 59
- [ ] `Modifier.clipBackground` (fun), line 81

`com/ivy/design/l1_buildingBlocks/data/IvyPadding.kt`

- [ ] `IvyPadding` (class), line 5

`com/ivy/design/l2_components/Button.kt`

- [ ] `Button` (fun), line 23

`com/ivy/design/l2_components/ButtonWithIcon.kt`

- [ ] `Button` (fun), line 32
- [ ] `Mode` (class), line 93

`com/ivy/design/l2_components/Checkbox.kt`

- [ ] `Checkbox` (fun), line 27
- [x] `CheckboxWithText` (fun), line 49

`com/ivy/design/l2_components/IconButton.kt`

- [ ] `IconButton` (fun), line 21

`com/ivy/design/l2_components/InputField.kt`

- [x] `InputField` (fun), line 34
- [x] `EditText.selectTextEnd` (fun), line 221
- [x] `IvyInputType` (class), line 226
- [x] `IvyImeAction` (class), line 240
- [x] `InputFieldFocus` (class), line 246

`com/ivy/design/l2_components/Switch.kt`

- [ ] `Switch` (fun), line 24

`com/ivy/design/l3_ivyComponents/ScreenTitle.kt`

- [x] `ScreenTitleLarge` (fun), line 16
- [x] `ScreenTitle` (fun), line 31
- [x] `ScreenTitle` (fun), line 46

`com/ivy/design/utils/Android.kt`

- [x] `postDelayed` (fun), line 6

`com/ivy/design/utils/Animation.kt`

- [ ] `springBounce` (fun), line 5

`com/ivy/design/utils/Compose.kt`

- [ ] `densityScope` (fun), line 15
- [ ] `Modifier.thenIf` (fun), line 21
- [ ] `Modifier.thenWhen` (fun), line 34
- [ ] `Modifier.clickableNoIndication` (fun), line 44
- [ ] `onEvent` (fun), line 57
- [ ] `Int.toDensityDp` (fun), line 73

`com/ivy/design/utils/Insets.kt`

- [ ] `windowInsets` (fun), line 8
- [ ] `navigationBarInsets` (fun), line 15
- [ ] `keyboardOnlyWindowInsets` (fun), line 22

`com/ivy/design/utils/Keyboard.kt`

- [x] `View.showKeyboard` (fun), line 13
- [ ] `hideKeyboard` (fun), line 19
- [ ] `keyboardVisibleState` (fun), line 32
- [ ] `View.addKeyboardListener` (fun), line 50
- [ ] `isKeyboardOpen` (fun), line 71

`com/ivy/design/utils/Padding.kt`

- [ ] `Modifier.ivyPadding` (fun), line 9
- [ ] `padding` (fun), line 19
- [ ] `padding` (fun), line 34
- [ ] `padding` (fun), line 47

`com/ivy/design/utils/Preview.kt`

- [ ] `IvyComponentPreview` (fun), line 24
- [ ] `IvyPreview` (fun), line 47
- [ ] `defaultDesign` (fun), line 71

`com/ivy/design/utils/View.kt`

- [x] `Float.dpToPx` (fun), line 7
- [x] `Int.dpToPx` (fun), line 12

## Notes

### 2026-12-08: unused UI code (current focus: UI, nothing touching the database)

- Removed 29 declarations (622 → 593). They are ticked in the list above.
- Deleted files: `FRPComposable.kt`, `MonthPickerModal.kt`, `IvyLineChart.kt`, `UiText.kt`, `InputField.kt`.
- Removed from other files: `getTrueDate`, `ItemIconL`, `timePicker`, `ShapeOutlined`, `CheckboxWithText`, `ScreenTitleLarge`, `View.showKeyboard`, and their previews.
- Verified: `assembleDebug` and `testDebugUnitTest` pass. Not run: detekt, lint, screenshot comparison, on-device check.
- Second pass: 16 more unused declarations removed (577 left), build and unit tests pass.
- User decision: do all non-database items in stages. Compile (`assembleDebug`) between batches and run unit tests only at the end. Use CodeGraph to check callers.
- Third pass: 7 more removed (570 left); compiles, unit tests not run yet.
- Removed `saveFile` and `DueSection` (568 left); compiles. The three `*Legacy` report events are in use by `ReportScreen.kt`.
- Date helpers, first batch: 7 removed (561 left), call sites use `formatLocal` with the same patterns; compiles.
- Removed `timeNowLocal` and `dateNowLocal` (559 left), callers use `java.time` directly; compiles.
- User decision: replace `timeNowUTC` / `dateNowUTC` by injecting `TimeProvider` (keep UTC: `utcNow().atZone(ZoneOffset.UTC)`). The six feature ViewModels are done and compile. Remaining callers: `FromToTimeRange`, `Month`, `TimePeriod`, `CSVImporter`, `ChoosePeriodModal`, `TransactionCard`, `PieChart`, `DateExt`, and previews. The two helpers stay unticked until those are moved.
- Left: more unused declarations may exist (only names with at most two occurrences were checked). Deprecated UI still in use needs a Material3 replacement per caller.
