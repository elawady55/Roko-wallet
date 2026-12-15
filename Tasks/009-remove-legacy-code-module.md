# Finish migrating legacy-code and remove the module

Status: in-progress

Finish the migration out of `temp/legacy-code` and delete the module. On 2026-12-14 it still had 96 Kotlin files, and 19 build files depended on it. Most of the code is in `domain` (67 files: actions, `deprecated/logic`, `pure` functions, CSV import). The rest is in `utils` (10), `data` (6), `android` (3), `notification`, `state`, `frp` and `legacy`.

Replace the code, don't move it: follow `CLAUDE.md` (repositories, use cases in `shared/domain`, Arrow `Either`, domain types) and the earlier tasks 004–008. Logic that has no unit test needs one **before** it is rewritten (see task 010).

- [x] Map what is left: each package, its callers, and the replacement it gets (an existing use case or repository, a new one, or delete it when unused)
- [x] `utils` (date and UI helpers)
- [x] `data` (`MainTab`, `AccountData`, `AccountBalance`, …) and `state` (`MainTabState`)
- [ ] `domain/pure` (exchange, transaction and wallet calculations)
- [ ] `domain/action` (`*Act` classes) and `domain/deprecated/logic`
- [ ] CSV import (`domain/deprecated/logic/csv`)
- [x] `android`, `notification`, `frp`, `legacy`
- [x] Remove `projects.temp.legacyCode` from every build file, remove `include(":temp:legacy-code")`, and delete `temp/legacy-code`
- [x] Clean up baseline entries that point at legacy-code: lint baseline, detekt baseline, compose stability baseline
- [ ] Verify: clean `assembleDebug`, `testDebugUnitTest`, detekt, Paparazzi, `composeStability.sh`, instrumented tests on a device

## Notes

- 2026-12-15 Started. Placement map:
  - Business logic (`domain/pure`, `domain/action`, `Wallet*Logic`, exchange, planned payments, smart titles) goes to `shared/domain` under `com.ivy.domain.{pure,action,logic,model}`.
  - `FromToTimeRange` and `IntervalType.incrementDate` go to `shared/domain` (`com.ivy.domain.model`), so domain code does not depend on `ui.core`. Their display parts stay in `ui.core` (`com.ivy.ui.period.toDisplay`, `forDisplay`).
  - Code tied to Compose colors or `PeriodState` goes to `shared/ui/common`: the creators, `PreloadDataLogic`, loan transactions, the start-day-of-month actions, and the `Create*Data` models.
  - CSV import goes to `feature/import-data`.
  - UI and Android helpers go to `shared/ui/core`: `Constants`, `rootScreen`, `MainTab`/`MainTabState`, date formatting (`com.ivy.ui.time.DateExt`), balance prefixes, `springBounceSlow`, and transaction-reminder notifications (`com.ivy.ui.notification`, now with a WorkManager dependency). App-only helpers go to `app`: activity-result launchers, Crashlytics, `hasLockScreen`. Single-use types go to their feature: `OpResult`, `AccountBalance`, `BufferInfo`, `EditTransactionDisplayLoan`, loan colors, `humanReadableType`. `LogoutLogic` goes to `shared/ui/common`.
- 2026-12-15 Phase 1 (utils, data, state, android, notification, frp, legacy UI). Replaced instead of moved:
  - `ioThread`/`computationThread`/`uiThread`/`scopedIOThread` became `withContext(Dispatchers.X)` in about 40 files.
  - The `*Local` string helpers and `isNotNullOrBlank` became stdlib calls.
  - `getDefaultFIATCurrency` became `IvyCurrency.defaultFiatCurrency()`.
  - `asLiveData`/`readOnly` became typed properties and `asStateFlow()`.
  - `ivyMinTime`/`ivyMaxTime` became `INSTANT_MIN_SAFE`/`INSTANT_MAX_SAFE`.
  - The `frp` annotations were removed.

  Deleted the dead code: `InputError`, `ValidationExt`, `LegacyModals`, the unused animation/util/date helpers and the Fragment helpers.
- 2026-12-15 Phase 2 (domain).
  - Moved 46 non-UI files from legacy `domain` into `shared/domain` (`com.ivy.domain.{action,logic,pure,model}`), including `AccountData`/`AccountDataAct` and `FromToTimeRange` + `incrementDate`.
  - Moved the color-bound and `PeriodState`-bound logic into `shared/ui/common` (`com.ivy.common.logic`, `.model`, `.loantransactions`).
  - Moved CSV import into `feature/import-data` (`com.ivy.importdata.csvimport`).
  - Found while auditing the `withContext` change: inside the new blocks `this` is the coroutine scope. Two `this.x` uses in `CategoriesViewModel` became `this@CategoriesViewModel.x`. An audit of every `this` inside the converted blocks found no other cases.
- 2026-12-15 Phase 3 (removal).
  - Deleted `temp/legacy-code` and its `include`, and removed it from 19 build files. Added `libs.datastore` to `shared/ui/common` and `libs.androidx.work` to `shared/ui/core`.
  - Baselines: removed 167 detekt entries, 204 lint `<issue>`s and 29 compose-stability lines that pointed at legacy packages or paths, and updated one detekt entry whose text changed (`DisplayLoan`).
  - Fixed 5 new detekt findings in moved code. CLAUDE.md is updated.
  - Verified on a clean build: `assembleDebug`, `testDebugUnitTest`, `compileDebugAndroidTestKotlin`, `verifyPaparazziDebug`, detekt, `lintRelease` and `composeStability.sh` all pass. Not run: instrumented tests (need a device).
- **Left (why the 3 domain items stay unticked):** the `domain/pure`, `domain/action`/`deprecated/logic` and CSV code was *relocated* with renamed packages, not rewritten. It still uses the `*Act`/`*Logic` style, throws instead of returning `Either`, and uses primitive types. Rewriting it into use cases needs unit tests first (task 010), so it is left for that follow-up. The module itself is gone.
- 2026-12-15 Follow-up (user request): removed the temporary shared modules from task 5.
  - `shared/ui/transaction-list` and `shared/ui/transaction-editor` are merged into `shared/ui/common`, with packages unchanged (`com.ivy.transactionlist`, `com.ivy.transactioneditor`). Updated `settings.gradle.kts` and 7 feature build files.
  - Merging into `shared/ui/core` was not possible: `shared/ui/navigation` depends on `core`, and these files use navigation. The user chose to keep one module.
  - Also removed the dangling `include(":shared:common-ui")`, an upstream leftover with no directory.
  - Correction to Phase 3: the compose stability "pass" above was based on stale compiler reports. A fresh run flagged `humanReadableType`, `rootScreen`, `formatNicely` and `closeDay`, whose legacy-named entries I had removed. I re-added them under their new names (4 lines, same functions).
  - Verified: `assembleDebug`, `testDebugUnitTest`, `compileDebugAndroidTestKotlin`, `verifyPaparazziDebug`, detekt, `lintRelease` and `composeStability.sh` all pass.
