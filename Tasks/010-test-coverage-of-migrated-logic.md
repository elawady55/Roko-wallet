# Unit-test the non-UI logic touched by the migrations

Status: done

The migrations since `4bb95490` ("add first task") rewrote or moved a lot of code. There were 25 commits up to `f4be988b` on 2026-12-14, plus the uncommitted task 008 work. Make sure they did not break any logic: find every non-UI change in that range that no unit test covers, and cover it.

Non-UI means ViewModel logic, use cases, repositories, mappers, DAOs and migrations, `pure` calculations, formatting/parsing, and time/period math. Composables and Paparazzi-only code are UI.

- [x] List the changed non-UI files and functions: `git diff --stat 4bb95490..HEAD` plus the working tree, filtered to non-UI code
- [x] For each one, find the tests that cover it (existing tests in `src/test`/`src/androidTest`, or a Kover/JaCoCo report if that is easier) and write the list in this file
- [x] Where behavior changed on purpose, compare with the pre-migration code (`git show 4bb95490:<path>`) and write down what changed
- [x] Write the missing tests (JUnit4, Kotest, MockK, Given/When/Then). Where possible, assert the old behavior, so that a regression fails the test
- [x] Fix any regression the tests find, in its own commit, and note it here
- [x] Verify: `testDebugUnitTest` is green; instrumented tests for DAO and migration code on a device

## Notes

## Inventory (2026-12-15)

`4bb95490..working tree`, non-UI `src/main` Kotlin files (files with `@Composable` excluded unless they are ViewModels). 313 changed: 117 differ only in package/imports (pure moves, no test needed), 116 have code changes, 80 were new or renamed (re-matched by file name against `4bb95490`). "lines" = changed non-import lines vs the old version.

Changed and **not referenced by any test** before task 010:

| lines | file |
|---|---|
| 21 | `app/src/main/java/com/ivy/wallet/ActivityResultExt.kt` |
| 1 | `app/src/main/java/com/ivy/wallet/IvyAndroidApp.kt` |
| 35 | `app/src/main/java/com/ivy/wallet/RootViewModel.kt` |
| 9 | `app/src/main/java/com/ivy/wallet/migrations/impl/DisableGitHubAutoBackupMigration.kt` |
| 2 | `feature/accounts/src/main/java/com/ivy/accounts/AccountsEvent.kt` |
| 17 | `feature/accounts/src/main/java/com/ivy/accounts/AccountsViewModel.kt` |
| 20 | `feature/balance/src/main/java/com/ivy/balance/BalanceViewModel.kt` |
| 53 | `feature/budgets/src/main/java/com/ivy/budgets/BudgetViewModel.kt` |
| 4 | `feature/budgets/src/main/java/com/ivy/budgets/model/DisplayBudget.kt` |
| 41 | `feature/categories/src/main/java/com/ivy/categories/CategoriesViewModel.kt` |
| 118 | `feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionViewModel.kt` |
| 6 | `feature/home/src/main/java/com/ivy/home/HomeState.kt` |
| 193 | `feature/home/src/main/java/com/ivy/home/HomeViewModel.kt` |
| 14 | `feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourneyCardModel.kt` |
| 259 | `feature/home/src/main/java/com/ivy/home/customerjourney/CustomerJourneyCardsProvider.kt` |
| 2 | `feature/import-data/src/main/java/com/ivy/importdata/csv/CSVViewModel.kt` |
| 61 | `feature/import-data/src/main/java/com/ivy/importdata/csv/domain/CSVImporterV2.kt` |
| 75 | `feature/import-data/src/main/java/com/ivy/importdata/csvimport/CSVImporter.kt` |
| 4 | `feature/import-data/src/main/java/com/ivy/importdata/csvimport/CSVMapper.kt` |
| 59 | `feature/import-data/src/main/java/com/ivy/importdata/csvimport/ImportViewModel.kt` |
| 6 | `feature/import-data/src/main/java/com/ivy/importdata/csvimport/model/RowMapping.kt` |
| new | `feature/loans/src/main/java/com/ivy/loans/IvyColors.kt` |
| new | `feature/loans/src/main/java/com/ivy/loans/PreviewLoans.kt` |
| 65 | `feature/loans/src/main/java/com/ivy/loans/loan/LoanViewModel.kt` |
| 2 | `feature/loans/src/main/java/com/ivy/loans/loan/data/DisplayLoan.kt` |
| 93 | `feature/loans/src/main/java/com/ivy/loans/loandetails/LoanDetailsViewModel.kt` |
| 29 | `feature/main/src/main/java/com/ivy/main/MainViewModel.kt` |
| 98 | `feature/onboarding/src/main/java/com/ivy/onboarding/viewmodel/OnboardingRouter.kt` |
| 58 | `feature/onboarding/src/main/java/com/ivy/onboarding/viewmodel/OnboardingViewModel.kt` |
| 29 | `feature/piechart/src/main/java/com/ivy/piechart/PieChartStatisticViewModel.kt` |
| 293 | `feature/piechart/src/main/java/com/ivy/piechart/action/PieChartAct.kt` |
| new | `feature/planned-payments/src/main/java/com/ivy/planned/PreviewPlannedPayments.kt` |
| 81 | `feature/planned-payments/src/main/java/com/ivy/planned/edit/EditPlannedViewModel.kt` |
| 21 | `feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsViewModel.kt` |
| 74 | `feature/poll/impl/src/main/java/com/ivy/poll/impl/data/PollRepositoryImpl.kt` |
| 4 | `feature/poll/impl/src/main/java/com/ivy/poll/impl/di/PollModule.kt` |
| 26 | `feature/poll/impl/src/main/java/com/ivy/poll/impl/domain/VoteUseCase.kt` |
| 144 | `feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollViewModel.kt` |
| 14 | `feature/poll/public/src/main/kotlin/com/ivy/poll/data/PollRepository.kt` |
| 17 | `feature/reports/src/main/java/com/ivy/reports/ReportScreenEvent.kt` |
| 8 | `feature/reports/src/main/java/com/ivy/reports/ReportScreenState.kt` |
| 137 | `feature/reports/src/main/java/com/ivy/reports/ReportViewModel.kt` |
| 2 | `feature/search/src/main/java/com/ivy/search/SearchState.kt` |
| 20 | `feature/search/src/main/java/com/ivy/search/SearchViewModel.kt` |
| 111 | `feature/settings/src/main/java/com/ivy/settings/SettingsViewModel.kt` |
| 2 | `feature/transactions/src/main/java/com/ivy/transactions/TransactionsState.kt` |
| 229 | `feature/transactions/src/main/java/com/ivy/transactions/TransactionsViewModel.kt` |
| 4 | `shared/base/src/main/java/com/ivy/base/kotlinxserilzation/KSerializerLocalDateTime.kt` |
| 13 | `shared/base/src/main/java/com/ivy/base/legacy/FileUtil.kt` |
| 2 | `shared/base/src/main/java/com/ivy/base/resource/AndroidResourceProvider.kt` |
| new | `shared/data/core/src/main/java/com/ivy/data/backup/BackupSettings.kt` |
| 2 | `shared/data/core/src/main/java/com/ivy/data/backup/IvyWalletCompleteData.kt` |
| 9 | `shared/data/core/src/main/java/com/ivy/data/datastore/DatastoreKeys.kt` |
| 9 | `shared/data/core/src/main/java/com/ivy/data/db/RoomTypeConverters.kt` |
| 4 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/BudgetDao.kt` |
| 4 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/LoanDao.kt` |
| 9 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/LoanRecordDao.kt` |
| 13 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/PlannedPaymentRuleDao.kt` |
| 8 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/TagAssociationDao.kt` |
| 10 | `shared/data/core/src/main/java/com/ivy/data/db/dao/read/TagDao.kt` |
| 4 | `shared/data/core/src/main/java/com/ivy/data/db/dao/write/WritePlannedPaymentRuleDao.kt` |
| 9 | `shared/data/core/src/main/java/com/ivy/data/db/entity/TagAssociationEntity.kt` |
| 9 | `shared/data/core/src/main/java/com/ivy/data/db/entity/TagEntity.kt` |
| 12 | `shared/data/core/src/main/java/com/ivy/data/di/RoomDbModule.kt` |
| new | `shared/data/core/src/main/java/com/ivy/data/di/SettingsStoreModule.kt` |
| new | `shared/data/core/src/main/java/com/ivy/data/repository/BudgetRepository.kt` |
| new | `shared/data/core/src/main/java/com/ivy/data/repository/LoanRepository.kt` |
| new | `shared/data/core/src/main/java/com/ivy/data/repository/PlannedPaymentRuleRepository.kt` |
| 4 | `shared/data/core/src/main/java/com/ivy/data/repository/mapper/TagMapper.kt` |
| new | `shared/data/model/src/main/kotlin/com/ivy/data/model/PlannedPaymentRule.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/account/AccTrnsAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/account/AccountByIdAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/account/AccountDataAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/account/CalcAccBalanceAct.kt` |
| 25 | `shared/domain/src/main/java/com/ivy/domain/action/account/CalcAccIncomeExpenseAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/category/CategoryIncomeWithAccountFiltersAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/exchange/ExchangeAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/loan/LoanByIdAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/settings/BaseCurrencyAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/settings/CalcBufferDiffAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/CalcTrnsIncomeExpenseAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/DueTrnsAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/HistoryTrnsAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/HistoryWithDateDivsAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/TrnByIdAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/TrnsWithDateDivsAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/transaction/TrnsWithRangeAndAccFiltersAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/viewmodel/home/DueTrnsInfoAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/viewmodel/home/OverdueAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/viewmodel/home/ShouldHideBalanceAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/viewmodel/home/ShouldHideIncomeAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/viewmodel/home/UpcomingAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/wallet/CalcIncomeExpenseAct.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/action/wallet/CalcWalletBalanceAct.kt` |
| 25 | `shared/domain/src/main/java/com/ivy/domain/logic/PlannedPaymentsGenerator.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/logic/PlannedPaymentsLogic.kt` |
| 36 | `shared/domain/src/main/java/com/ivy/domain/logic/SmartTitleSuggestionsLogic.kt` |
| 52 | `shared/domain/src/main/java/com/ivy/domain/logic/WalletAccountLogic.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/logic/WalletCategoryLogic.kt` |
| 78 | `shared/domain/src/main/java/com/ivy/domain/logic/currency/ExchangeRatesLogic.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/model/FromToTimeRange.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/model/HistoryItem.kt` |
| 1 | `shared/domain/src/main/java/com/ivy/domain/model/IncomeExpensePair.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/model/IntervalTypeExt.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/pure/account/AccountFunctions.kt` |
| 4 | `shared/domain/src/main/java/com/ivy/domain/pure/data/ClosedTimeRange.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/pure/exchange/ExchangeTrns.kt` |
| 31 | `shared/domain/src/main/java/com/ivy/domain/pure/transaction/CatValueFunctions.kt` |
| 51 | `shared/domain/src/main/java/com/ivy/domain/pure/transaction/FoldTransactions.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/pure/transaction/TrnDateDividers.kt` |
| new | `shared/domain/src/main/java/com/ivy/domain/pure/transaction/WalletValueFunctions.kt` |
| 38 | `shared/domain/src/main/java/com/ivy/domain/usecase/android/DeviceIdUseCase.kt` |
| 25 | `shared/ui/common/src/main/java/com/ivy/common/LogoutLogic.kt` |
| 33 | `shared/ui/common/src/main/java/com/ivy/common/logic/AccountCreator.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/BudgetCreator.kt` |
| 4 | `shared/ui/common/src/main/java/com/ivy/common/logic/CategoryCreator.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/LoanCreator.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/LoanRecordCreator.kt` |
| 99 | `shared/ui/common/src/main/java/com/ivy/common/logic/PreloadDataLogic.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/StartDayOfMonthAct.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/UpdateStartDayOfMonthAct.kt` |
| 62 | `shared/ui/common/src/main/java/com/ivy/common/logic/loantransactions/LTLoanMapper.kt` |
| 66 | `shared/ui/common/src/main/java/com/ivy/common/logic/loantransactions/LTLoanRecordMapper.kt` |
| 108 | `shared/ui/common/src/main/java/com/ivy/common/logic/loantransactions/LoanTransactionsCore.kt` |
| 8 | `shared/ui/common/src/main/java/com/ivy/common/logic/loantransactions/LoanTransactionsLogic.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/common/logic/model/CreateBudgetData.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/transactionlist/DueSection.kt` |
| new | `shared/ui/common/src/main/java/com/ivy/transactionlist/PreviewTransactions.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/design/system/ShapeExt.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/design/system/colors/ColorUtils.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/design/system/colors/ItemColors.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/AppThemeState.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/MainTabState.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/PreviewData.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/SystemPickers.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/currency/IvyCurrency.kt` |
| 1 | `shared/ui/core/src/main/java/com/ivy/ui/model/AppBaseData.kt` |
| 2 | `shared/ui/core/src/main/java/com/ivy/ui/model/CreateAccountData.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/model/CreateCategoryData.kt` |
| 17 | `shared/ui/core/src/main/java/com/ivy/ui/notification/TransactionReminderLogic.kt` |
| 24 | `shared/ui/core/src/main/java/com/ivy/ui/notification/TransactionReminderWorker.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/period/FromToTimeRangeDisplay.kt` |
| new | `shared/ui/core/src/main/java/com/ivy/ui/period/PeriodState.kt` |
| 25 | `shared/ui/navigation/src/main/java/com/ivy/navigation/Navigation.kt` |
| 2 | `shared/ui/navigation/src/main/java/com/ivy/navigation/Screens.kt` |

Changed and already referenced by a test:

- `feature/disclaimer/src/main/java/com/ivy/disclaimer/DisclaimerViewModel.kt` (DisclaimerScreenPaparazziTest.kt )
- `feature/edit-transaction/src/main/java/com/ivy/transaction/EditTransactionDraft.kt` (ExchangeRatesRepositoryTest.kt AccountMapperPropertyTest.kt )
- `feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollStateEvent.kt` (PollScreenshotTest.kt )
- `shared/base/src/main/java/com/ivy/base/model/Theme.kt` (ThemeTest.kt DataStoreSettingsStoreTest.kt )
- `shared/base/src/main/java/com/ivy/base/time/TimeProviderExt.kt` (TimeProviderExtTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/backup/BackupDataUseCase.kt` (BackupDataUseCaseAndroidTest.kt BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/datastore/AppPreferences.kt` (BackupDataUseCaseAndroidTest.kt LegacySharedPrefsMigrationTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/datastore/SettingsStore.kt` (DataStoreSettingsStoreTest.kt IvyRoomDatabaseMigrationTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/IvyRoomDatabase.kt` (BackupDataUseCaseAndroidTest.kt DataStoreSettingsStoreTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/LegacySettingsTable.kt` (DataStoreSettingsStoreTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeAccountDao.kt` (BackupDataUseCaseTest.kt FakeAccountDaoTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeBudgetDao.kt` (BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeCategoryDao.kt` (BackupDataUseCaseTest.kt FakeCategoryDaoTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeLoanDao.kt` (BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeLoanRecordDao.kt` (BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakePlannedPaymentDao.kt` (BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeSettingsStore.kt` (BackupDataUseCaseAndroidTest.kt BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/fake/FakeTransactionDao.kt` (BackupDataUseCaseTest.kt TransactionRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/read/AccountDao.kt` (AccountRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/read/CategoryDao.kt` (CategoryRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/dao/read/TransactionDao.kt` (TransactionRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/AccountEntity.kt` (ArbAccountEntity.kt FakeAccountDaoTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/BudgetEntity.kt` (BudgetMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/CategoryEntity.kt` (FakeCategoryDaoTest.kt CategoryRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/LoanEntity.kt` (IvyRoomDatabaseMigrationTest.kt LoanMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/LoanRecordEntity.kt` (IvyRoomDatabaseMigrationTest.kt LoanMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/PlannedPaymentRuleEntity.kt` (PlannedPaymentRuleMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/entity/TransactionEntity.kt` (ArbTransactionEntity.kt TransactionMapperPropertyTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/db/migration/Migration130to131_DropSyncColumns.kt` (IvyRoomDatabaseMigrationTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/CurrencyRepository.kt` (BackupDataUseCaseAndroidTest.kt BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/ExchangeRatesRepository.kt` (ExchangeRatesRepositoryTest.kt SyncExchangeRatesUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/SettingsRepository.kt` (SettingsRepositoryTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/TransactionRepository.kt` (TransactionRepositoryTest.kt ExportCsvUseCasePropertyTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/AccountMapper.kt` (BackupDataUseCaseAndroidTest.kt BackupDataUseCaseTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/BudgetMapper.kt` (BudgetMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/CategoryMapper.kt` (CategoryRepositoryTest.kt CategoryMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/LoanMapper.kt` (LoanMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/PlannedPaymentRuleMapper.kt` (PlannedPaymentRuleMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/repository/mapper/TransactionMapper.kt` (TransactionMapperPropertyTest.kt TransactionMapperTest.kt )
- `shared/data/core/src/main/java/com/ivy/data/temp/migration/TempMigrationUtils.kt` (BackupDataUseCaseTest.kt FakeViewModel.kt )
- `shared/data/model/src/main/kotlin/com/ivy/data/model/Budget.kt` (BudgetMapperTest.kt )
- `shared/data/model/src/main/kotlin/com/ivy/data/model/Loan.kt` (IvyRoomDatabaseMigrationTest.kt Migration128to129Test.kt )
- `shared/data/model/src/main/kotlin/com/ivy/data/model/Settings.kt` (SettingsRepositoryTest.kt )
- `shared/data/model/src/main/kotlin/com/ivy/data/model/Transaction.kt` (TransactionMapperPropertyTest.kt TransactionMapperTest.kt )
- `shared/domain/src/main/java/com/ivy/domain/model/FromToTimeRangeExt.kt` (GitHubIssueArgsTest.kt GitHubIssueNumberTest.kt )
- `shared/domain/src/main/java/com/ivy/domain/pure/exchange/Exchange.kt` (SyncExchangeRatesUseCaseTest.kt )
- `shared/domain/src/main/java/com/ivy/domain/pure/transaction/TrnFunctions.kt` (TransactionMapperPropertyTest.kt ArbTransactionsUtil.kt )
- `shared/domain/src/main/java/com/ivy/domain/usecase/csv/ExportCsvUseCase.kt` (ExportCsvUseCasePropertyTest.kt )
- `shared/ui/core/src/main/java/com/ivy/design/system/ThemeVariant.kt` (ThemeColorFilesTest.kt )
- `shared/ui/core/src/main/java/com/ivy/ui/amount/AmountFormatting.kt` (Migration128to129Test.kt ExportCsvUseCasePropertyTest.kt )
- `shared/ui/core/src/main/java/com/ivy/ui/period/Month.kt` (TimePeriodTest.kt )

## Notes

- 2026-12-15 Started. Inventory above (step 1 and 2). Added `TestData` builders in `shared/domain` tests.
- 2026-12-15 **Regression found and fixed (TDD):** `WalletValueFunctions.transferIncome` exchanged the transfer's *sent* amount from the *source* account currency. Before task 4 phase 2 (`2e2e7447`), the app used `WalletValueFunctionsLegacy.transferIncome`, which used the *received* amount (`toAmount`) in the *destination* account currency (base currency when the account is unknown). Cross-currency transfers (100 USD sent, 90 EUR received) were reported wrong as transfer income in reports, pie chart, transactions and category stats. `WalletValueFunctionsTest` failed first, then the fix made it pass.
- 2026-12-15 Reviewed the other variants removed in `2e2e7447` (`LegacyCategoryIncomeWithAccountFiltersAct`, `LegacyTrnDateDividers`, `LegacyExchangeTrns`, `LegacyFoldTransactions`, `LegacyTrnFunctions`, `WalletValueFunctionsLegacy.transferExpenses`). They match the current code, except that `LegacyCategoryIncomeWithAccountFiltersAct` compared `AccountId` with `UUID`, so a non-empty account filter matched nothing. The current version fixes that.
- 2026-12-15 **Pre-existing bug (not from the migration, not changed):** `PlannedPaymentsGenerator` adds each interval to the *previous* generated date, so monthly payments on the 29th–31st drift: Jan 31 → Feb 29 → Mar 29 → … → Mar 28. The code at `4bb95490` does the same. `PlannedPaymentsGeneratorTest` pins the current behavior. Fixing it (adding `n × interval` to the start date) changes generated user data, so it needs a decision.
- 2026-12-15 New tests, all passing:
  - `WalletValueFunctionsTest`, `AccountValueFunctionsTest`, `ExchangeTest`, `TrnFunctionsTest` (includes fold/sum), `TrnDateDividersTest`, `TimeRangeTest` (`FromToTimeRange`, upcoming/overdue filters, `incrementDate`).
  - `BalanceActsTest` (`AccTrnsAct`, `CalcAccBalanceAct`, `CalcAccIncomeExpenseAct`, `CalcWalletBalanceAct`, `CalcIncomeExpenseAct`, `ExchangeAct`, `CalcBufferDiffAct`).
  - `PlannedPaymentsGeneratorTest`, `SmartTitleSuggestionsLogicTest`.

  Each old and new version was compared. Apart from the two items above, the changes are model/plumbing only (FP actions → `invoke`, legacy `Transaction` → domain model).
- 2026-12-15 **Second regression found and fixed (TDD):** the upcoming/overdue filters (`filterUpcoming`/`filterOverdue` in `com.ivy.domain.model`) cut off at the start of the **UTC** day. The legacy filters, which the app's upcoming/overdue *totals* in `WalletCategoryLogic`/`WalletAccountLogic` used until task 4, cut off at the start of the user's **local** day. Outside UTC, a payment due late yesterday (local time) counted as upcoming instead of overdue. The fix uses `timeProvider.localDateNow().atStartOfDay(zone)`. Note: at `4bb95490` the *list* versions (new-model) already used UTC, so lists and totals disagreed before. Both now use local time. Test: `TimeRangeTest` "split at the start of the user's local day".
- 2026-12-15 **Pre-existing bug fixed:** `CSVImporter.import` added failed rows to an immutable `persistentListOf()` and discarded the result, so `ImportResult.failedRows` was always empty and the import screen never listed rows it skipped. Same code at `4bb95490`; `CSVImporterV2` was already correct. Now uses a mutable list. Only reporting changes, not the imported data. Test: `CSVImporterTest`.
- 2026-12-15 Reviewed, no regression; behavior locked in by tests:
  - **Same behavior:** `ExchangeRatesLogic` (a rate ≤ 0 is now rejected by the mapper; missing still counts as 1), the creators (validation moved into domain types such as `NotBlankTrimmedString`/`PositiveDouble`), `PreloadDataLogic` (10 categories preloaded, 25 suggested, as before), `LoanTransactionsCore`/`LTLoanMapper`/`LTLoanRecordMapper`, `PieChartAct`, `WalletAccountLogic.adjustBalance`, `LogoutLogic` (legacy `SharedPrefs` and the user table were migrated away in tasks 6/7; DataStore and all repositories are cleared), `CSVImporter` date shift (same device-offset logic).
  - **Improvements over `4bb95490`:** list `PlannedPaymentsLogic.payOrGet` kept only *settled* transactions and discarded `settleNow()`, so paying several planned payments at once did nothing; it now settles the unsettled ones.
  - **Small behavior changes, accepted:** the creators no longer swallow exceptions with try/catch. `findMaxOrderNum()` for budgets and loans returns 0.0 instead of null, so the first item gets order 1.0 instead of 0.0 (sort order only).
- 2026-12-15 Test totals: 86 new unit tests in 23 files, all passing.
  - `shared/domain`: `WalletValueFunctionsTest`, `AccountValueFunctionsTest`, `ExchangeTest`, `TrnFunctionsTest`, `TrnDateDividersTest`, `TimeRangeTest`, `BalanceActsTest`, `CategoryIncomeActsTest`, `PlannedPaymentsGeneratorTest`, `PlannedPaymentsLogicTest`, `SmartTitleSuggestionsLogicTest`, `WalletAccountLogicTest`, `ExchangeRatesLogicTest`.
  - `shared/ui/common`: `LoanTransactionsCoreTest`, `LoanMappersTest`, `CreatorsTest`, `PreloadDataLogicTest`, `LogoutLogicTest`.
  - `shared/ui/core`: `PeriodStateTest`, `WalletUtilTest`.
  - `shared/data/core`: `LoanAndBudgetRepositoryTest`.
  - Features: `PieChartActTest`, `CSVImporterTest`.

  Verified: full `testDebugUnitTest`, detekt, `assembleDebug`, `verifyPaparazziDebug`. Production code changed only in `WalletValueFunctions.kt`, `FromToTimeRangeExt.kt` and `CSVImporter.kt`.
- **Not covered yet (why the last checklist item stays open):**
  - **ViewModels.** Uncovered ones with real changes: `TransactionsViewModel` (229 lines), `HomeViewModel` (193), `PollViewModel` (144), `ReportViewModel` (137), `EditTransactionViewModel` (118), `SettingsViewModel` (111), `LoanDetailsViewModel` (93), `OnboardingRouter` (98), `EditPlannedViewModel` (81), `LoanViewModel` (65), `ImportViewModel` (59), `OnboardingViewModel` (58), `BudgetViewModel` (53), `CategoriesViewModel` (41), plus smaller ones. Their business logic is in the use cases/logic tested above. They need `ComposeViewModel` tests (`shared/ui/testing`), one per screen.
  - **Other non-ViewModel code:** `CustomerJourneyCardsProvider` (259), `CSVImporterV2` (61), `PollRepositoryImpl` (74), `DeviceIdUseCase` (38), `TransactionReminderLogic`/`Worker`.
  - **DAO and Room changes** (`BudgetDao`, `LoanDao`, `LoanRecordDao`, `PlannedPaymentRuleDao`, `TagDao`, `TagAssociationDao`, `RoomTypeConverters`, `TagEntity`/`TagAssociationEntity`): they need instrumented tests on a device or emulator.
- **Decision needed:** fix the monthly planned-payment drift (see above)?
- 2026-12-15 User decision: ViewModels and other UI code are out of scope for this task; it covers non-UI logic only.
- 2026-12-15 Remaining non-UI files:
  - **New tests:**
    - `CSVImporterV2Test`: import, auto-created accounts and categories, failed rows.
    - `CustomerJourneyCardsProviderTest`: card conditions; dismissed keys still use the legacy `<id>_cj_dismissed` name, so already-dismissed cards stay hidden. The vote card (expired 2025-07-28) was removed on purpose.
    - `RoomTypeConvertersTest`: dates stored as UTC epoch millis, enum names, old `AMOLED_DARK` theme.
    - `KSerializerLocalDateTimeTest`: the backup JSON date format.
    - `StartDayOfMonthActsTest`: valid days 1–31 are saved and reset the period; invalid days are rejected.
  - **Reviewed, no logic change:** `PollRepositoryImpl`, `VoteUseCase`, `DeviceIdUseCase` (formatting only); `TransactionReminderLogic` (DataStore instead of SharedPrefs, same 8 PM schedule; WorkManager is not unit-testable); `DisableGitHubAutoBackupMigration` (inlined keys match the removed `DatastoreKeys` exactly); `FileUtil` (dead code removed).
  - Totals for the task: 99 new unit tests in 28 files. `testDebugUnitTest` and detekt are green.
- **Left:** instrumented tests for the DAO and Room changes (`BudgetDao`, `LoanDao`, `LoanRecordDao`, `PlannedPaymentRuleDao`, `TagDao`, `TagAssociationDao`, `TagEntity`/`TagAssociationEntity`, migration 130→131). Run `./gradlew :shared:data:core:connectedDebugAndroidTest` with a device or emulator attached.
- 2026-12-15 **Planned-payment drift fixed (user approved, TDD):** `PlannedPaymentsGenerator` now computes the n-th date as `incrementDate(startDate, n × interval)` instead of adding one interval to the previous, already clamped date. A rule on Jan 31 now gives Feb 29, Mar 31, Apr 30, …, not Feb 29, Mar 29, …, Mar 28. `PlannedPaymentsGeneratorTest` was changed first and failed, then passed after the fix. Note: planned transactions generated earlier keep their drifted dates until the rule is regenerated (saving or editing it deletes unpaid planned transactions and regenerates them).
- 2026-12-15 Instrumented tests on the emulator (`127.0.0.1:58526`).
  - **How they were run:** `connectedDebugAndroidTest` cannot run on this machine. The Unified Test Platform writes a profile file named after the device serial, and the `:` in `127.0.0.1:58526` is not valid in a Windows file name ("Invalid file path", 0 tests run). Workaround: build with `assembleDebugAndroidTest`, `adb install -r -t` the test APK, then `adb shell am instrument -w com.ivy.data.test/androidx.test.runner.AndroidJUnitRunner` (and `com.ivy.domain.test`).
  - **Baseline before new tests:** data 16 OK, domain 1 OK.
  - **Key check:** the DAOs dropped their `isDeleted = 0` filters, which is only safe if migration 130→131 removes soft-deleted rows. It does (`recreate` copies `WHERE isDeleted = 0`).
  - **New:**
    - `IvyRoomDatabaseMigrationTest.migrate130to131_DropsSoftDeletedRowsFromEveryTable` checks categories, budgets, loans, loan records and tags. The existing test only covered accounts and planned payments.
    - `MigratedDaosTest` (4 tests): planned-payment ordering, the one-time filter, count, and `deleteByAccountId`, which is now a real delete instead of the old soft delete; loan records newest-first per loan; budget ordering and `findMaxOrderNum` (null when empty); tags looked up by transaction and by tag.
  - **Result:** data 21 OK, domain 1 OK. Detekt green. Done, apart from the open decision on the planned-payment drift.
- 2026-12-15 **Old-vs-new parity tests (user request).** I copied the pre-migration logic from `4bb95490` into test-only reference files (`legacyparity/Legacy*Reference.kt`). The copies are verbatim, adapted only to take "today" and the inputs as parameters instead of the system clock and DAOs. Property-based tests run the old and new code on the same random inputs (400–500 cases, 4 locales for formatting, 6 time zones for dates):
  - `shared/ui/core` `UiCoreLegacyParityTest` (7):
    - amount display (fiat/crypto/digits/shorten), crypto list and decimal places, amount input (`formatInputAmount`, parsing, `formatInt`);
    - balance prefixes;
    - current month period, month ranges for start days 1–31, moving between months.
  - `shared/domain` `DomainLegacyParityTest` (5):
    - wallet income/expense/transfer values vs `WalletValueFunctionsLegacy` (old `Transaction`/`Account` model);
    - `ExchangeRatesLogic` (including `sumInBaseCurrency`, `toAmountBaseCurrency`, `convertAmount`);
    - monthly amounts of recurring planned payments;
    - upcoming/overdue filters vs `filterUpcomingLegacy`/`filterOverdueLegacy`;
    - generated planned-payment dates (equal except the intended month-end fix, which is checked against start + k × interval).
  - **Results:** everything matches the old code, apart from the intended month-end change.
  - **Sensitivity checks:** the tests fail when the code differs:
    - shifting a threshold in the reference failed the formatting test;
    - putting back the pre-fix `transferIncome` failed the wallet test;
    - putting back the UTC-midnight filter failed the filter test, after I narrowed due dates to ±2 days of "now". With dates spread over 10 years it first went undetected.
  - **Not compared by parity** (the diff showed only plumbing, and the earlier example tests cover them): CSV importers (old ones read legacy DAOs), `AccountValueFunctions` and `exchange()` (logic identical to `4bb95490`), date dividers (old grouped with the same system zone).
