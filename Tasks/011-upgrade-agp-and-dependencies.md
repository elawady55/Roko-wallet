# Plan the upgrade of AGP and dependencies to their latest major versions (TDD)

Status: done

Write a plan, then carry it out, to move the build and the libraries to their latest stable major versions. Use TDD: before each upgrade, add or confirm a failing-or-guarding test for the behavior the upgrade could break, then upgrade until everything is green again.

Current versions (2026-12-14): Gradle 8.14.8, AGP 8.10.1, Kotlin 2.0.21, coroutines 1.9.0, Compose 1.7.8 / Material3 1.3.2, Glance 1.1.1, Hilt 2.56.2, Room 2.7.2, Ktor 2.3.13, Arrow 1.2.4, Kotest 5.9.1, Paparazzi 1.3.3 (which keeps library modules on compileSdk 35), detekt 1.23.8, WorkManager 2.10.1.

- [x] Find the latest stable version of each dependency and its breaking changes (release notes and migration guides), and record them here
- [x] Order the upgrades by dependency. Likely: Gradle → AGP → Kotlin/KSP/Compose compiler → Compose BOM/Material3 → Hilt, Room → Ktor 3 → Arrow 2 → Paparazzi 2 (and compileSdk 36) → detekt 2 → the rest
- [x] For each step, write down: the risk, the tests that guard it (new tests written first), and the verification commands
- [x] Baseline first: all checks green on the current versions
- [x] Carry out the steps one at a time, one commit each, every check green before moving on
- [x] Update `CLAUDE.md`/docs if commands, Java version or SDK levels change

## Notes

### 2026-12-16 – Latest stable versions (from Maven metadata) and breaking changes

| Dependency | Current | Latest stable | Breaking changes that matter here |
|---|---|---|---|
| Gradle | 8.14.8 | 9.9.4 | Gradle 9 needs Java 17+ to run (we use 21); removed deprecated APIs; config cache is the default path |
| AGP | 8.10.1 | 9.5.3 | AGP 9: built-in Kotlin (the `kotlin-android` plugin is no longer applied), new DSL only, `kotlinOptions` gone (use `kotlin { compilerOptions }`), new defaults for R class / resValues |
| Kotlin | 2.0.21 | 2.5.0 | context receivers removed (context parameters instead), K2 only, new warnings |
| KSP | 2.0.21-1.0.28 | 2.3.15 | KSP2 only; version no longer tied to Kotlin |
| Coroutines | 1.9.0 | 1.11.0 | minor |
| Serialization | 1.7.3 | 1.13.0 | minor |
| collections-immutable | 0.3.8 | 0.5.2 | minor |
| Compose / M3 | 1.7.8 / 1.3.2 | 1.13.1 / 1.5.0 | deprecations; `material-icons-extended` stays 1.7.8 (discontinued) |
| Glance | 1.1.1 | 1.2.0 | minor |
| Hilt / hilt-work | 2.56.2 / 1.2.0 | 2.61 / 1.4.0 | needs AGP 9 aware plugin |
| Room | 2.7.2 | 2.8.5 | Room 3 (`androidx.room3`, 3.0.3) is a new artifact line that drops SupportSQLite; our 26 migration files use `SupportSQLiteDatabase` – see decision below |
| WorkManager | 2.10.1 | 2.12.0 | minor |
| Ktor | 2.3.13 | 3.6.2 | Ktor 3: kotlinx-io based IO; the client APIs we use (`get`, `post`, `body`, `ContentNegotiation`, `Logging`) are unchanged; `ktor-client-serialization` artifact removed |
| Arrow | 1.2.4 | 2.4.0 | `arrow.core.computations` removed (1 use in `Exchange.kt`), deprecated 1.x APIs removed |
| Kotest | 5.9.1 | 6.2.7 | arrow extensions moved into `io.kotest:kotest-assertions-arrow`/`kotest-property-arrow` (same packages) |
| Paparazzi | 1.3.3 | 1.3.5 (2.0 still alpha) | stay on 1.x stable |
| detekt | 1.23.8 | 1.23.8 (2.0 still alpha) | no stable upgrade |
| compose-rules / slack compose lint | 0.4.10 / 1.4.2 | 0.7.0 / 1.6.1 | new rules may fire |
| MockK | 1.13.17 | 1.14.13 | minor |
| Coil | 2.7.0 | 3.7.0 (`io.coil-kt.coil3`) | package `coil3`; one usage (`ContributorsScreen.kt`) |
| AndroidX (activity, lifecycle, datastore, appcompat, biometric, security-crypto, test) | various | latest stable | minor; biometric leaves alpha (1.4.0) |
| Firebase / GMS plugins | various | latest | minor |
| Kover / module-graph / wrapper-upgrade | 0.8.3 / 2.6.0 / 0.11.4 | 0.9.11 / 2.9.1 / 0.12 | Kover 0.9 config is compatible |

### Plan (ordered by dependency)

Phase 1 – toolchain: Gradle 9 → AGP 9 (built-in Kotlin) → Kotlin 2.5 / KSP 2.3 / Compose compiler.
- Risk: build-logic breakage, codegen (Hilt/Room KSP) changes, Compose stability changes.
- Guards: the whole unit-test suite, Room schema JSON unchanged (`git diff shared/data/core/schemas` empty), `composeStability.sh`, Paparazzi verify, `assembleDebugAndroidTest` (compiles migration tests).

Phase 2 – libraries: coroutines, serialization, Compose/M3, Glance, Hilt, Room 2.8, WorkManager, Ktor 3, Arrow 2, Kotest 6, MockK, AndroidX.
- Risk: Ktor 3 network/JSON behavior, Arrow 2 `Either`/`Raise` semantics, Room codegen, Kotest matchers.
- Guards (written first): a Ktor `MockEngine` test of the JSON client config (lenient parsing, unknown keys ignored), and a test for `Exchange.kt`'s `option` computation that is being rewritten. Existing suites cover Arrow `either`/`ensure` and the repositories.

Phase 3 – tooling and the rest: Paparazzi 1.3.5 (+ try compileSdk 36), compose-rules, slack lint, Coil 3, Kover, module-graph, Firebase, docs.
- Guards: Paparazzi verify, detekt, lintRelease, assembleDemo (R8).

Verification after each phase: `assembleDebug assembleDemo assembleDebugAndroidTest testDebugUnitTest detekt verifyPaparazziDebug lintRelease`, plus `scripts/composeStability.sh`.

Decision: Room stays on the 2.x line (2.8.5). Room 3 is a separate artifact family without SupportSQLite, so moving to it means rewriting every migration of users' financial data; that is its own task, not a version bump.

### 2026-12-16 – Baseline
- `assembleDebug testDebugUnitTest detekt verifyPaparazziDebug lintRelease` all green on the current versions.
- Instrumented tests can't run here: the attached device (`127.0.0.1:58526`, API 37) gives UTP "Invalid file path" / 0 tests even on the untouched baseline. Verified by compiling them (`assembleDebugAndroidTest`) instead.

### 2026-12-16 – Phase 1 done: Gradle 9.9.4, AGP 9.5.3, Kotlin 2.5.0, KSP 2.3.15, Hilt 2.61, Compose 1.13.1 / M3 1.5.0, Paparazzi 2.0.0-alpha05.1, compileSdk 37.1
These had to move together: Gradle 9 breaks Hilt 2.56 on AGP 8 ("multiple transformation chains"), Paparazzi 1.3.5 (latest stable) is incompatible with AGP 9 and Gradle 9.9, and Paparazzi 2 pulls a Compose runtime that needs Compose 1.13, which needs compileSdk 37.1.
- Build logic: dropped the `kotlin-android` plugin (AGP 9 built-in Kotlin) and `kotlinOptions`; convention plugins configure `com.android.build.api.dsl.LibraryExtension`; `resValues = true` in `app`; `compileSdk { release(37) { minorApiLevel = 1 } }` from the catalog (`compile-sdk`, `compile-minor-sdk`), now also for `app` (targetSdk stays 36). AGP downloaded `android-37.1` by itself.
- Hilt 2.61 bundles a `kotlin-metadata-jvm` that reads only up to 2.4 metadata; the catalog pins it to the Kotlin version on the KSP/annotation-processor paths.
- Molecule's Gradle plugin is gone; `shared/ui/testing` depends on `molecule-runtime` 2.3.0 directly.
- Kotlin 2.5: context receivers are removed → ci-actions use context parameters (`context(github: GitHubService)`); `@BuilderInference` dropped; Compose's `asFrameworkPaint()` replaced with a framework `Paint` + `nativeCanvas` (the colored shadows render the same).
- Kotlin 2.2+ annotation targets: `@TestParameter private val theme` now also hit the field, so TestParameterInjector ran every Paparazzi test as a 2×2 matrix. Changed to `@param:TestParameter`.
- Paparazzi 2 renders a different system navigation bar and names files with `_`. Re-recorded all goldens; I compared old/new by eye (Home, Reports dark, Attributions) and by pixel diff (background identical, differences in the nav bar and glyph anti-aliasing). Removed 10 orphaned goldens whose tests no longer exist.
- Compose 1.13 lint: fixed 13 `NonObservableLocale` (→ `LocalLocale.current.platformLocale`) and 5 `RememberInComposition` (`remember { FocusRequester() }` – a real bug: a new requester on each recomposition).
- Compose stability checker: the Kotlin 2.5 report lists abstract composables (interface `DateTimePicker.Content`), which can never be restartable; the checker skips `abstract fun` entries. Result: 0 unstable (31 report folders).
- detekt 1.23.8 (latest stable; 2.0 is alpha) can't parse context parameters; the 5 ci-actions files that use them are excluded in `ivy.detekt` with a note.
- Gotcha: after a `--rerun-tasks` build KSP failed with "Number of loaded files in snapshots differs"; deleting `build/kspCaches` fixed it.
- Verified: `testDebugUnitTest verifyPaparazziDebug assembleDemo assembleDebugAndroidTest` + all ci-actions tests, `detekt`, `lintRelease` (0 new errors), `composeStability.sh` (0 unstable); Room schemas unchanged. Running everything in one Gradle call can exhaust the Windows paging file (many 2 GB test JVMs); `--max-workers=8` avoids it.

### 2026-12-16 – Phase 2, step a: Ktor 3.6.2, kotlinx-serialization 1.13.0
- Guard first: `RemoteExchangeRatesDataSourceImplTest` (MockEngine + the production client config, extracted into `ivyClientConfig`): parses rates and ignores unknown keys, falls back to the next URL after a 500, returns `Left` when every URL fails. Passed on Ktor 2.3.13, then on 3.6.2.
- Dropped `ktor-client-serialization` (removed in Ktor 3). No source changes were needed.
- Verified: `testDebugUnitTest`, ci-actions tests, `assembleDebug`, `assembleDemo` (R8), `detekt`.

### 2026-12-16 – Phase 2, step b: Arrow 2.4.0, Kotest 6.2.7, coroutines 1.11.0
- Guard: the existing `ExchangeTest` (5 cases incl. missing currency/rate → `None`) covers `Exchange.kt`, the only file using the removed `arrow.core.computations`; it now uses `arrow.core.raise.option`.
- Arrow 2: `orNull()` → `getOrNull()`, `NonEmptyList.fromListUnsafe` → `requireNotNull(toNonEmptyListOrNull())`.
- Kotest 6: Arrow extensions are now `io.kotest:kotest-assertions-arrow` / `kotest-property-arrow` (same packages); `includeNonFiniteEdgeCases = false` → `includeNaNs = false` (the default range already excludes infinities); `io.kotest.common.runBlocking` → `kotlinx.coroutines.runBlocking`. Kotest's own `Arb.orNull()` is unchanged.
- Verified: 560 JVM tests, 0 failures (incl. ci-actions); `assembleDebugAndroidTest`, `assembleDemo`, `detekt`.

### 2026-12-16 – Phase 2, step c: AndroidX, Room 2.8.5, Glance 1.2.0, WorkManager 2.12.0, Firebase, test libraries
- Room 2.8.5, Glance 1.2.0, WorkManager 2.12.0, hilt-work 1.4.0, DataStore 1.3.0, activity 1.13.0, lifecycle 2.11.1, appcompat 1.8.0, biometric 1.4.0 (leaves alpha), security-crypto 1.1.0, Material 1.14.0, collections-immutable 0.5.2, MockK 1.14.13, TestParameterInjector 1.25, androidx.test 1.7.0 / ext 1.3.0, google-services 4.6.0, play-services-tasks 18.4.1, Crashlytics 21.1.1 (plugin 3.0.8), Firestore 27.3.0, commons-lang3 3.22.0.
- Firebase dropped its `ktx` packages: `PollRepositoryImpl` imports `com.google.firebase.Firebase` and `com.google.firebase.firestore.firestore`.
- Guard for Room: the exported schemas under `shared/data/core/schemas` are unchanged and the migration tests compile (`assembleDebugAndroidTest`).
- Verified: `assembleDebug assembleDebugAndroidTest testDebugUnitTest assembleDemo detekt verifyPaparazziDebug lintRelease` (0 new errors), `composeStability.sh` (0 unstable).

### 2026-12-16 – Phase 3: tooling and the rest
- Guard first: `CalculateTest` (operator precedence with the calculator symbols, decimals/grouping/parentheses, leading minus, incomplete input → null). `calculate` in `CalculatorModal.kt` is now `internal` for it. Passed on Keval 1.1.1, then on 2.1.0 with no code change.
- Coil 3.7.0 (`coil3` package, plus `coil-network-okhttp` for URL images), Kover 0.9.11, module-graph 2.9.1, wrapper-upgrade 0.12, Slack compose-lint 1.6.1.
- compose-rules: 0.5+ is built on detekt 2 (alpha) and doesn't resolve with detekt 1.23, so the newest compatible one is 0.4.28. Its new `PreviewNaming` (69) and `LambdaParameterEventTrailing` (55) findings are style-only; both rules are off in `config/detekt/config.yml` with a note.
- Slack compose-lint 1.6.1 found 2 real issues, fixed: `PlannedPaymentsBottomBar` parameter order, and the poll's voted state ignored the Scaffold padding (`ComposeModifierReused`). That one changes the voted screenshots (content is centred below the top bar, like the poll content); goldens re-recorded after checking the diff.
- The KSP "snapshots differs" failure came back on an ordinary build, so `ksp.incremental=false` is set in `gradle.properties`.
- Verified: `testDebugUnitTest` + ci-actions tests, `verifyPaparazziDebug`, `assembleDemo`, `assembleDebugAndroidTest`, `detekt`, `lintRelease` (0 new errors), `koverXmlReportDebug`, `assertModuleGraph`, `composeStability.sh` (0 unstable); Room schemas unchanged.

### Left as follow-ups (not done in this task)
- Not upgraded because no stable release works with the rest: detekt 2 and compose-rules 0.5+ (detekt 2 alpha). Paparazzi is on 2.0.0-alpha05.1 because no stable Paparazzi supports AGP 9.
- Room 3 (`androidx.room3`): a separate library line without SupportSQLite; moving means rewriting the 26 migration files and needs its own task with migration tests on a device.
- Turn `PreviewNaming` / `LambdaParameterEventTrailing` back on after renaming previews and reordering parameters; remove the detekt exclusions for context-parameter files with detekt 2.
- Instrumented tests compile but couldn't run here (the attached device runs 0 tests even on the old baseline). Run `connectedDebugAndroidTest` on an emulator, especially the Room migration tests.
- Coil 3 network loading (contributors avatars) builds and passes R8 but wasn't checked in the running app.
- CI must be able to download `android-37.1` (AGP does it when SDK licenses are accepted, as on GitHub runners).
