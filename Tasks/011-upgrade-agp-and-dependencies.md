# Plan the upgrade of AGP and dependencies to their latest major versions (TDD)

Status: todo

Write a plan, then carry it out, to move the build and the libraries to their latest stable major versions. Use TDD: before each upgrade, add or confirm a failing-or-guarding test for the behavior the upgrade could break, then upgrade until everything is green again.

Current versions (2026-12-14): Gradle 8.14.8, AGP 8.10.1, Kotlin 2.0.21, coroutines 1.9.0, Compose 1.7.8 / Material3 1.3.2, Glance 1.1.1, Hilt 2.56.2, Room 2.7.2, Ktor 2.3.13, Arrow 1.2.4, Kotest 5.9.1, Paparazzi 1.3.3 (which keeps library modules on compileSdk 35), detekt 1.23.8, WorkManager 2.10.1.

- [ ] Find the latest stable version of each dependency and its breaking changes (release notes and migration guides), and record them here
- [ ] Order the upgrades by dependency. Likely: Gradle → AGP → Kotlin/KSP/Compose compiler → Compose BOM/Material3 → Hilt, Room → Ktor 3 → Arrow 2 → Paparazzi 2 (and compileSdk 36) → detekt 2 → the rest
- [ ] For each step, write down: the risk, the tests that guard it (new tests written first), and the verification commands
- [ ] Baseline first: all checks green on the current versions
- [ ] Carry out the steps one at a time, one commit each, every check green before moving on
- [ ] Update `CLAUDE.md`/docs if commands, Java version or SDK levels change

## Notes
