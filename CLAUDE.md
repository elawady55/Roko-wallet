# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

A fork of Ivy Wallet, an offline-first Android money manager (Kotlin, Jetpack Compose, Hilt, Room, DataStore, Ktor, Arrow). The upstream project is no longer maintained (since Nov 2024), so upstream's issue and PR process in `CONTRIBUTING.md` does not apply to new work. License is GPL-3.0.

Requires Java 21+. Gradle 9 and AGP 9 with built-in Kotlin (no `kotlin-android` plugin); compileSdk is 37.1 (AGP downloads the platform if it is missing), targetSdk 36.

## Tasks

The user's tasks live in `Tasks/`, one file each (format in `Tasks/README.md`).

- At the start of a session, read the task files and say which are open. Work on one only when the user asks.
- When starting a task, set its `Status:` to `in-progress`. Add short dated entries under `## Notes` as you go: what changed, what was verified, what is left.
- If a task has a checklist, tick each item (`- [x]`) as soon as it is finished and verified, in the same turn. Leave unfinished or unverified items unticked.
- Set `done` only after verifying the result. Use `blocked` with the reason if you cannot finish. Add a missing `Status:` or `## Notes` when you first touch a file.
- Keep the user's description as written, and don't delete task files.

## Exploring code

The repo is indexed by CodeGraph (`.codegraph/`, local to each machine). Use it before grep or reading files to locate and understand code: the `codegraph_explore` MCP tool (pass the repo root as `projectPath`), or `codegraph explore "<symbols or question>"` in a shell. If `.codegraph/` is missing, use the normal search tools.

## Commands

Use `.\gradlew.bat` from PowerShell or `./gradlew` from Git Bash.

```bash
./gradlew assembleDebug                 # debug APK (applicationId com.ivy.wallet.debug)
./gradlew assembleDemo                  # minified build signed with the debug key; what CI ships as an APK
./gradlew testDebugUnitTest             # all JVM unit tests
./gradlew :shared:domain:testDebugUnitTest --tests "com.ivy.some.SomeTest"   # one class (or "…SomeTest.test name")
./gradlew :shared:data:core:connectedDebugAndroidTest   # instrumented tests, needs a device/emulator
./gradlew :shared:domain:connectedDebugAndroidTest
./gradlew detekt                        # static analysis (includes ktlint and Compose rules)
./gradlew lintRelease                   # Android Lint; report in build/reports/lint/
./gradlew verifyPaparazziDebug          # screenshot tests
./gradlew :module:path:recordPaparazziDebug             # re-record baselines after an intended UI change
```

- `scripts/detektFormat.sh` auto-formats only the Kotlin files changed against `HEAD`.
- `scripts/composeStability.sh` checks that composables are restartable and skippable (CI enforces this).
- The `*Baseline.sh` scripts **create a git commit** (`lintBaseline.sh` also deletes the old baseline first). Fix the finding rather than re-baselining, unless it is in legacy code.
- Release builds need `sign.jks` and the `SIGNING_*` environment variables.
- Running many test tasks in one Gradle call can exhaust memory on Windows; add `--max-workers=8`.
- detekt 1.23 can't parse Kotlin context parameters, so the ci-actions files that use them are excluded in `buildSrc/.../ivy.detekt.gradle.kts`.

## Architecture

### Modules

- `app` – `RootActivity`, and `IvyNavGraph.kt`, which maps every `Screen` to its composable.
- `feature/*` – one module per screen or feature.
- `shared/data/model` – domain types. `shared/data/core` – Room, DataStore, Ktor, repositories. `shared/domain` – use cases, plus the former legacy business logic in `com.ivy.domain.{action,logic,pure}` (the older `*Act` and `*Logic` style; prefer use cases for new code). `shared/ui/*` – `ComposeViewModel`, UI helpers (amount formatting, currencies, the period model), navigation, test utilities, and `shared/ui/common` (shared modals, the transaction list and editor pieces, and logic tied to Compose colors). `*-testing` modules hold fakes and fixtures.
- `widget/*` – Glance home-screen widgets.
- `ci-actions/*` – JVM programs run by GitHub Actions, not part of the app.

Build configuration lives in convention plugins in `buildSrc` (`ivy.feature`, `ivy.module`, `ivy.compose`, `ivy.room`, `ivy.integration.testing`, `ivy.widget`, …), and versions in `gradle/libs.versions.toml` (including the app's version name and code). A new module needs an `include` in `settings.gradle.kts` and should apply one of these plugins. Modules reference each other with type-safe accessors (`projects.shared.ui.core`).

### Layers

Data → Domain (optional) → UI, with models mapped at each step: entity/DTO → domain model → view state.

- Fallible operations return Arrow `Either<Error, Data>` instead of throwing.
- Domain types make illegal states unrepresentable: sealed interfaces, value-class IDs (`AccountId`), exact types (`PositiveDouble`, `NotBlankTrimmedString`). Entities and DTOs may use primitives.
- Repository functions are main-safe. Mappers return `Either`, and repositories drop records that fail validation.
- Repositories such as `AccountRepository` are singletons that cache in memory through `RepositoryMemo` and publish `DataWriteEvent`s on `DataObserver`. A write that goes straight to a DAO bypasses both and leaves the cache stale.
- DAOs are split into read (`db/dao/read`) and write (`db/dao/write`) interfaces.

### Screens

MVI with the Compose runtime inside the ViewModel: extend `ComposeViewModel<UiState, UiEvent>`, implement `@Composable uiState()` (state is built with `remember`, `LaunchedEffect`, `collectAsState`) and `onEvent()`. View state holds only primitives and `@Immutable` structures, already formatted; composables only render it and send events.

Navigation is custom, not Jetpack Navigation: a `Screen` is declared in `shared/ui/navigation`, registered in `app/.../IvyNavGraph.kt`, and opened through the injected `Navigation` singleton, which keeps its own back stack.

### Database migrations

A schema change requires bumping `version` in `IvyRoomDatabase`, writing a migration and adding it to `migrations()`, and committing the exported JSON under `shared/data/core/schemas`. This is users' financial data, so cover the migration with an instrumented test.

## Testing conventions

JUnit4 with Kotest assertions and MockK. Name tests as backticked sentences and structure them Given / When / Then. Paparazzi tests must use static data only (no current date or time).

## Guidelines

Prefer the simplest solution and the smallest change. Longer rationale and examples are in `docs/guidelines/`.
