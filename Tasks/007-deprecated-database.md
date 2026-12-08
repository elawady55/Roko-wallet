# Remove deprecated database code

Status: todo

Do this last. Entity fields and tables need a Room version bump, a migration and an instrumented test, and must keep users data and backup import working.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/data/core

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

## Notes
