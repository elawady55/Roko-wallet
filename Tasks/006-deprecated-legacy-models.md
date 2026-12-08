# Replace deprecated legacy models

Status: todo

Move callers to the domain types in `shared/data/model`.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/LegacyTag.kt`

- [ ] `LegacyTag` (class), line 7

`com/ivy/base/legacy/Transaction.kt`

- [ ] `Transaction` (class), line 16

`com/ivy/base/legacy/TransactionHistoryItem.kt`

- [ ] `TransactionHistoryItem` (interface), line 5

## temp/legacy-code

`com/ivy/legacy/data/DueSection.kt`

- [ ] `LegacyDueSection` (class), line 8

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

## Notes
