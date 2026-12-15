# Unit-test the non-UI logic touched by the migrations

Status: todo

The migrations since `4bb95490` ("add first task") rewrote or moved a lot of code. There were 25 commits up to `f4be988b` on 2026-12-14, plus the uncommitted task 008 work. Make sure they did not break any logic: find every non-UI change in that range that no unit test covers, and cover it.

Non-UI means ViewModel logic, use cases, repositories, mappers, DAOs and migrations, `pure` calculations, formatting/parsing, and time/period math. Composables and Paparazzi-only code are UI.

- [ ] List the changed non-UI files and functions: `git diff --stat 4bb95490..HEAD` plus the working tree, filtered to non-UI code
- [ ] For each one, find the tests that cover it (existing tests in `src/test`/`src/androidTest`, or a Kover/JaCoCo report if that is easier) and write the list in this file
- [ ] Where behavior changed on purpose, compare with the pre-migration code (`git show 4bb95490:<path>`) and write down what changed
- [ ] Write the missing tests (JUnit4, Kotest, MockK, Given/When/Then). Where possible, assert the old behavior, so that a regression fails the test
- [ ] Fix any regression the tests find, in its own commit, and note it here
- [ ] Verify: `testDebugUnitTest` is green; instrumented tests for DAO and migration code on a device

## Notes
