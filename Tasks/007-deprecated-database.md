# Remove deprecated database code

Status: done

Do this last. Entity fields and tables need a Room version bump, a migration and an instrumented test, and must keep users data and backup import working.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/data/core
Removing the Gihub Part from the store.

`com/ivy/data/datastore/DatastoreKeys.kt`

- [x] `GITHUB_OWNER` (val), line 9
- [x] `GITHUB_REPO` (val), line 12
- [x] `GITHUB_PAT` (val), line 15
- [x] `GITHUB_LAST_BACKUP_EPOCH_SEC` (val), line 18

`com/ivy/data/db/dao/read/TransactionDao.kt`

- [x] `findAll_LIMIT_1` (fun), line 16

`com/ivy/data/db/dao/read/UserDao.kt`

- [x] `UserDao` (interface), line 10

`com/ivy/data/db/entity/AccountEntity.kt`

- [x] `isSynced` (val), line 29
- [x] `isDeleted` (val), line 32

`com/ivy/data/db/entity/BudgetEntity.kt`

- [x] `isSynced` (val), line 26
- [x] `isDeleted` (val), line 29

`com/ivy/data/db/entity/CategoryEntity.kt`

- [x] `isSynced` (val), line 25
- [x] `isDeleted` (val), line 28

`com/ivy/data/db/entity/LoanEntity.kt`

- [x] `isSynced` (val), line 37
- [x] `isDeleted` (val), line 40

`com/ivy/data/db/entity/LoanRecordEntity.kt`

- [x] `isSynced` (val), line 42
- [x] `isDeleted` (val), line 45

`com/ivy/data/db/entity/PlannedPaymentRuleEntity.kt`

- [x] `isSynced` (val), line 44
- [x] `isDeleted` (val), line 47

`com/ivy/data/db/entity/SettingsEntity.kt`

- [x] `SettingsEntity` (class), line 13
- [x] `isSynced` (val), line 27
- [x] `isDeleted` (val), line 30

`com/ivy/data/db/entity/TagAssociationEntity.kt`

- [x] `lastSyncedTime` (val), line 24
- [x] `isDeleted` (val), line 29

`com/ivy/data/db/entity/TagEntity.kt`

- [x] `isDeleted` (val), line 38
- [x] `lastSyncedTime` (val), line 42

`com/ivy/data/db/entity/TransactionEntity.kt`

- [x] `isSynced` (val), line 60
- [x] `isDeleted` (val), line 63

`com/ivy/data/db/entity/UserEntity.kt`

- [x] `UserEntity` (class), line 15

## Notes
- 2026-12-13 Phase 1: removed the four `GITHUB_*` keys (the one-time cleanup migration in `app` now names the old keys itself, so it still removes them on upgrade), `UserDao` (and `userDao` in `LogoutLogic`), and `findAll_LIMIT_1` (replaced by `TransactionDao.any()`, an `EXISTS` query). `UserEntity` is removed from the code; dropping the `users` table is part of the 130→131 migration in phase 3. Verified: `:app:compileDebugKotlin` and `:shared:data:core:testDebugUnitTest` pass.
- 2026-12-13 Phase 2: settings moved from the Room `settings` table to DataStore. New `SettingsStore` (`DataStoreSettingsStore`, keys `settings_*`). On its first read it copies the old `settings` row (`LegacySettingsTable`) and then drops the table, so existing users keep their theme, currency, buffer and name. `SettingsRepository`, `CurrencyRepository`, `BaseCurrencyAct` and `LogoutLogic` use it, and every screen that read `SettingsDao` now goes through `CurrencyRepository` or `SettingsRepository`. Removed `SettingsEntity`, `SettingsDao`, `WriteSettingsDao` and `FakeSettingsDao`. Backups still read and write the same `settings` JSON list through a `BackupSettings` DTO (no `id`; older app versions fill it in). Importing a backup that has no settings now keeps the current ones; before, it deleted them. Removed `CurrencyRepository`'s memo, which went stale when `SettingsRepository` changed the currency. Tests: new `SettingsRepositoryTest`, 3 settings tests in `BackupDataUseCaseTest`, and an instrumented `DataStoreSettingsStoreTest` (compiles; not run, no device). `testDebugUnitTest` passed after one fix: the export added a random settings `id`, so two exports didn't match.
- 2026-12-13 Phase 3: removed `isSynced`, `isDeleted` and `lastSyncedTime` from every entity, DAO query, fake DAO, mapper and the legacy callers. `findByIsSyncedAndIsDeleted` and the `deleted` parameter of `findAll` are gone. `deletedByAccountId` (it soft-deleted planned payments, so flagged rows were still being written) is now `deleteByAccountId`, a real `DELETE`. Room version 131 with `Migration130to131_DropSyncColumns`: deletes rows still flagged `isDeleted = 1`, recreates the 9 tables without the sync columns (older Android SQLite can't drop columns), and drops `users`. It leaves `settings` for `DataStoreSettingsStore` to copy and drop. Exported `131.json`. The phase 1/2 builds had overwritten `130.json` with the new schema; restored it from git. Backup import now leaves out rows that old backups flag `"isDeleted": true`. Old backups still import because the JSON ignores unknown keys. Backups made now no longer carry these fields, so an older app version can't import their tags. Tests: new `migrate130to131_DropSyncColumns` instrumented test, a backup test for deleted rows, and tests about deleted entities removed or updated. Wrapped the long `TransactionDao` queries for detekt (no re-baseline).
- 2026-12-13 Verified: `testDebugUnitTest` (386 tests, 0 failures), `detekt`, `:app:assembleDebug`, and compiling the androidTest sources of `:shared:data:core` and `:shared:domain`. Left: run `:shared:data:core:connectedDebugAndroidTest` on a device (no device here): `IvyRoomDatabaseMigrationTest` (including 130→131), `DataStoreSettingsStoreTest`, `BackupDataUseCaseAndroidTest`. Then check on a device that an upgraded install keeps its theme, currency and name. Not run: `lintRelease`, `scripts/composeStability.sh`.
- 2026-12-13 Renamed `hasAny()` to `any(): Boolean` (`EXISTS` query). Added the `backups/legacy-sync-fields.json` fixture: an old-format backup (UTF-16) that covers every table, with `isSynced`/`isDeleted`/`lastSyncTime`, a settings row with `id` and the old `AMOLED_DARK` theme, and one deleted row per table. Tests: importing it restores every live row and skips the deleted ones, settings become DARK/EUR/250/"Ivy", and export → re-import → export gives the same result. `BackupDataUseCaseTest` has 7 tests, all passing; `detekt` and `:app:compileDebugKotlin` pass.
- 2026-12-13 Device tests run on the DSA emulator (Android 17, x86_64). `connectedDebugAndroidTest` fails there before running anything: its test runner gives "Invalid file path" for the device serial `127.0.0.1:58526`. Ran them with `adb shell am instrument` instead. `:shared:data:core` passes 16 of 16: `IvyRoomDatabaseMigrationTest` (including 130→131 and `migrateAll`), `Migration128to129Test`, `DataStoreSettingsStoreTest`, `BackupDataUseCaseAndroidTest`, `LegacySharedPrefsMigrationTest`. `:shared:domain` passes 1 of 1. Fixed two device-test bugs: `LegacySharedPrefsMigrationTest` had a backticked name with spaces, which the APK can't contain at this minSdk, so it's camelCase now; and test methods written `= runBlocking { … }` returned a value, which JUnit rejects, so they use `runBlocking<Unit>`. Not done: a manual upgrade from the old APK on a device, `lintRelease`, `scripts/composeStability.sh`.
- 2026-12-13 Follow-up across tasks 1–7 (user request: everything left except the device checks):
  - Compose stability: the checker read its baseline split on `\n`, so on Windows (CRLF checkout) no entry ever matched. It now trims each line. Added the 18 value-returning composables from tasks 3–5 to the baseline; Compose never makes those restartable. `scripts/composeStability.sh` passes (0 unstable).
  - Lint: new root `lint.xml` ignores `RestrictedApi` under `build/generated` only, which covers Room's KSP `*_Impl` code (1505 false positives). Fixed the 30 real errors instead of re-baselining:
    - `ComposeModifierMissing` (17): added `modifier: Modifier = Modifier`, applied to the root.
    - `MultipleContentEmitters` (6): wrapped the body in `Column(modifier)`.
    - `ParameterOrder` (3): reordered the parameters.
    - `ComposeNamingUppercase` (2): `onScreenStart` → `OnScreenStart`, composable `setStatusBarDarkTextCompat` → `StatusBarDarkText`.
    - `SlotReused` (1): `Surface(content = content)`.
    - `UnusedBoxWithConstraintsScope` (1): preview uses `Box`.
    `lintRelease`: 0 errors.
  - androidTest build: the 19 vector icons in `shared/ui/core` used `?attr/colorControlNormal` (AppCompat), which feature test APKs don't have, so they now use `?android:attr/colorControlNormal`. `ivy.kotlin-android` now enables the device-test APK only for modules with `src/androidTest`. Before, about 30 empty test APKs were built and ran Gradle out of memory, and the two test-helper modules could never be packaged. `assembleDebugAndroidTest` passes and builds `app`, `shared:data:core` and `shared:domain`.
  - Backups: exports add `"isDeleted": false` and `"lastSyncTime": 0` to tags and tag links, so app versions before 131 can still import them. New test.
  - DAOs: no code outside `shared/data/core` uses a DAO now.
    - New repository functions:
      - `TransactionRepository`: `any`, `countBetween`, title queries, and `deleteAllByLoanId` / `deleteLoanRecordTransaction` (these delete invalid rows too).
      - `PlannedPaymentRuleRepository`: `count`, `deleteByAccountId`, `deleteAll`.
      - `BudgetRepository.deleteAll`, `LoanRepository.deleteAll`, `ExchangeRatesRepository.findRate`.
    - Removed `WalletDAOs` (unused) and `HasTrnsAct` (became a pass-through; `HomeViewModel` calls `TransactionRepository.any()`).
    - Small behavior notes: a new account's order number starts at 1 instead of 0; a paid one-time planned payment whose rule fails validation is no longer deleted.
    - 3 new repository tests.
  - Theme colors: UI that means income/success, expense/danger, warning, primary action or tag now uses `IvyTheme.extraColors.*` / `colorScheme.primary|tertiary` (with `on*` text) instead of fixed `ItemColors`. Unchanged on purpose: stored/default item colors, preview data, the customer-journey card artwork (non-Compose code), and the decorative/brand Settings buttons. Re-recorded the Home and Reports Paparazzi baselines (income card and Export button) and reviewed them in light and dark.
  - Deleted the 31 unused font files; only `raleway_bold` (add-transaction widget) remains.
  - Verified: clean `assembleDebug`, `assembleDebugAndroidTest`, all `testDebugUnitTest`, `verifyPaparazziDebug`, `detekt`, `lintRelease` (0 errors), compose stability. Not done (user skipped): manual device checks. Not committed.
