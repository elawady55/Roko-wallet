# Replace deprecated legacy models

Status: done

Move callers to the domain types in `shared/data/model`.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/LegacyTag.kt`

- [x] `LegacyTag` (class), line 7

`com/ivy/base/legacy/Transaction.kt`

- [x] `Transaction` (class), line 16

`com/ivy/base/legacy/TransactionHistoryItem.kt`

- [x] `TransactionHistoryItem` (interface), line 5

## temp/legacy-code

`com/ivy/legacy/data/DueSection.kt`

- [x] `LegacyDueSection` (class), line 8

`com/ivy/legacy/data/datastore/IvyDataStore.kt`

- [x] `IvyDataStore` (class), line 14
- [x] `Context.dataStore` (val), line 19
- [x] `insert` (fun), line 22
- [x] `insert` (fun), line 29
- [x] `remove` (fun), line 39
- [x] `get` (fun), line 46

`com/ivy/legacy/data/model/FromToTimeRange.kt`

- [x] `Iterable<Transaction>.filterUpcomingLegacy` (fun), line 68
- [x] `Iterable<Transaction>.filterOverdueLegacy` (fun), line 89

`com/ivy/legacy/datamodel/Account.kt`

- [x] `Account` (class), line 17

`com/ivy/legacy/datamodel/Budget.kt`

- [x] `Budget` (class), line 7

`com/ivy/legacy/datamodel/Category.kt`

- [x] `Category` (class), line 7

`com/ivy/legacy/datamodel/ExchangeRate.kt`

- [x] `ExchangeRate` (class), line 6

`com/ivy/legacy/datamodel/Loan.kt`

- [x] `Loan` (class), line 10

`com/ivy/legacy/datamodel/LoanRecord.kt`

- [x] `LoanRecord` (class), line 9

`com/ivy/legacy/datamodel/PlannedPaymentRule.kt`

- [x] `PlannedPaymentRule` (class), line 10

`com/ivy/legacy/datamodel/Settings.kt`

- [x] `Settings` (class), line 9

## Notes

- 2026-12-12: Started (user: whole task in one go, 3 phases, verify after each). Plan: phase 1 = small/unused items, `ExchangeRate`, `Category`, `Settings`; phase 2 = `Account`, `Budget`, `Loan`, `LoanRecord`, `PlannedPaymentRule` (new domain types where none exist); phase 3 = legacy `Transaction` with `LegacyTag`, `TransactionHistoryItem`, `LegacyDueSection`.
- 2026-12-12: Phase 1 done.
  - Deleted (no callers): legacy `IvyDataStore` (the real one is the `IvyDataStore` typealias in `shared/data/core`), `filterUpcomingLegacy`/`filterOverdueLegacy` (+ unused `todayStartOfDayUtc`), legacy `Category` and its `toLegacyDomain`.
  - `ExchangeRate`: `ExchangeAct` maps the row with `ExchangeRateMapper` to the domain `ExchangeRate`; `exchange()`/`validateRate` take the domain type. An invalid row (rate ≤ 0, blank code) gives no rate, as before.
  - `Settings`: new domain `Settings` (`shared/data/model`, which now depends on `shared/base` for `Theme`) and `SettingsRepository` (`getSettings`, `save` into the existing row, `initialize`, `switchToNextTheme`). Home, Settings, Onboarding and the balance widget use it; `SettingsAct`/`UpdateSettingsAct` deleted. Home's currency change now goes through `CurrencyRepository.setBaseBaseCurrency` (an invalid code is ignored instead of saved).
  - Verified: `compileDebugKotlin`, all `testDebugUnitTest`.
- 2026-12-12: Phase 2 done. Every legacy model in `com/ivy/legacy/datamodel` except the `Transaction.toEntity` helper is deleted (with their `toLegacyDomain` extensions).
  - `Account` → domain `Account` everywhere (~70 files). `AccountsAct`/`AccountByIdAct` read `AccountRepository` (cached) instead of `AccountDao`; logic classes, CSV importers, loans core and preload use the repository too. `accountCurrency()` is just `asset.code`: the domain account always has a currency (a stored null was already resolved to the base currency by `AccountMapper`). New `previewAccount()` in `shared/ui/core` (`ui/core` now depends on `data/model`) for previews.
  - New domain types in `shared/data/model`: `Budget`/`BudgetId`, `Loan`/`LoanId`, `LoanRecord`/`LoanRecordId`, `PlannedPaymentRule`/`PlannedPaymentRuleId` (typed ids, `NotBlankTrimmedString` names, `PositiveDouble` amounts where the creators already required > 0, `NonNegativeDouble` for planned payment amounts (default 0), notes/titles as `NotBlankTrimmedString?` (blank → null, the row is kept)). Mappers `BudgetMapper`, `LoanMapper`, `PlannedPaymentRuleMapper` and repositories `BudgetRepository`, `LoanRepository` (loans + records), `PlannedPaymentRuleRepository` in `shared/data/core` (main-safe, no memo cache, so direct DAO writes elsewhere can't leave them stale). Budget ids stay comma-serialized in the DB; unparsable ids are skipped as before.
  - Behavior notes: like the other repositories, rows that fail validation (blank name, amount ≤ 0, deleted) are no longer shown; the old screens showed them. Reorder of budgets/loans saves through the repository. Edit planned payment with an unknown rule id now opens an empty rule instead of crashing.
  - Tests added: `BudgetMapperTest`, `LoanMapperTest`, `PlannedPaymentRuleMapperTest` (14 tests).
  - Verified: `compileDebugKotlin`, `compileDebugUnitTestKotlin`, `compileDebugAndroidTestKotlin`, all `testDebugUnitTest`, `verifyPaparazziDebug` (no baseline changes).
- 2026-12-12: Phase 3 done. Legacy `Transaction`, `LegacyTag`, `TransactionHistoryItem` (all of `shared/base/legacy` except the file/zip helpers) and `LegacyDueSection` are deleted, with `toLegacy`/`toDomain`/`toLegacyDomain`/`toEntity` converters.
  - UI and logic use the domain `Transaction` (sealed `Income`/`Expense`/`Transfer`), with the existing helpers `getValue`/`getAccountId`/`getTransactionType`/`getToAccount` and a new `getToValue()`. A planned transaction is `!settled` (its `time` is the due date).
  - History lists: new sealed `HistoryItem` (`TransactionItem(transaction, tags)` / `DateDivider`) in `shared/domain` replaces the marker interface and the legacy `TransactionHistoryDateDivider`; tags now come as domain `Tag`s. `DueSection` (upcoming/overdue) lives in `feature/transaction-list`. `TransactionCard` takes the domain transaction plus `tags`. Navigation `Screens` and all screen events carry domain transactions; reports/home/transactions/pie chart no longer convert back and forth.
  - Editor: `EditTransactionViewModel` edits a screen-local `EditTransactionDraft` (form state that may be incomplete: zero amount, no account yet, type switching). It is built from the domain transaction on load and mapped to a domain transaction through `TransactionMapper` on save/pay/duplicate. This replaces the legacy model as the editor's state; nothing outside the editor uses it.
  - Code that creates transactions from raw values (balance adjustment, planned payment generator, loan transactions, both CSV importers) now builds a `TransactionEntity` and maps it with `TransactionMapper` (same validation as before). The CSV row mappers carry `TransactionEntity` (raw rows can have both date and due date before validation).
  - Also: `AccountsAct`/`BudgetsAct`/`LoansAct` became pass-throughs and were replaced by the repositories (detekt); unused `CategoryTrnsBetweenAct` deleted; unused `accountDao`/`transactionMapper` injections removed. `previewTransaction()` (transaction-list), `previewLoan()`/`previewLoanRecord()` (loans), `previewPlannedPaymentRule()` (planned-payments) for previews.
  - Bugs caught during the move: `IncomeExpensesCards` counted `filterIsInstance(Transaction)` over history rows (would always be 0 with the new rows; now counts `HistoryItem.TransactionItem`). Lazy list keys use `id.value` (UUID), because a boxed value-class id can't be saved in a Bundle.
  - detekt: passes. Baseline entries for 5 legacy findings were updated only where the signature text changed with the type rename (`RowMapping` defaults, three `ReturnCount`); `@Suppress("DataClassTypedIDs")` on `LoanRecord` (false positive on the typed `loanId`), `@Suppress("MagicNumber")` on one budget preview.
  - Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug` (no baseline changes), `detekt`, `:shared:data:core` and `:shared:domain` `compileDebugAndroidTestKotlin`.
  - Not clean / not run: running `assembleDebug` together with the global `compileDebugAndroidTestKotlin` fails in `processDebugAndroidTestResources` of feature modules (`attr/colorControlNormal not found`); the same failure happens on the previous commit (checked in a worktree of HEAD), so it is not from this task. Not run: instrumented tests (no device), `lintRelease`, `scripts/composeStability.sh`, a manual check on a device (transaction list/cards, edit/pay/skip/duplicate, loans, budgets, planned payments, CSV import, settings theme/currency, widget). Nothing committed.
