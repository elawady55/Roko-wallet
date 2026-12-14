# Remove legacy-code from the shared feature modules

Status: done

Task 5 added three shared feature modules: `feature/transaction-list`, `feature/transaction-editor` and `feature/common`. They were to move to `shared/ui` once task 6 removed the legacy models. Task 6 did that, but they still depend on `temp/legacy-code` for the helpers below. Those helpers are pre-refactor code meant to be **replaced**, not moved into shared modules (see `CLAUDE.md` and upstream #2613). Replace them here, then move the three modules into `shared/ui`.

## Money formatting and amount input

`FormatMoneyUseCase` (`shared/ui/core`) is the newer formatter. It is not a drop-in replacement:
- It is a suspend use case for ViewModels, while these composables format `Double`s during composition. View state should carry already-formatted strings.
- It has no per-currency decimal places. Legacy `format(currency)` uses `IvyCurrency.getDecimalPlaces` (JPY 0, BTC 8).
- There is no replacement yet for amount input: `formatInputAmount`, `amountToDoubleOrNull`, `localDecimalSeparator`, `formatInt`, `normalizeExpression` (calculator).

- [x] `Double.format(currency)` / `format(digits)`: `HistoryDateDivider`, `TransactionSectionDivider`, `TransactionCard`, `EditBottomSheet`, `AmountModal`, `CalculatorModal`, `BalanceRow`, `IncomeExpenseCards`
- [x] `shortenAmount` / `shouldShortAmount`: `BalanceRow`
- [x] amount input helpers: `AmountModal`, `CalculatorModal`
- [x] `AmountCurrencyB1` (legacy composable): `TransactionCard`
- [x] `IvyCurrency` (currency list, decimal places): all three modules

## Period model

`TimePeriod`, `Month`, `FromToTimeRange`, `LastNTimeRange`, `PeriodState`/`LocalPeriodState`, `IntervalType.forDisplay`. `shared/domain` has only the start of a replacement (`TimeRange`). Used by `ChoosePeriodModal`, `PeriodSelector`, `IntervalPickerRow`.

- [x] Period model and `PeriodState` out of legacy-code

## Other

- [x] `CreateAccountData` / `CreateCategoryData`: `AccountModal`, `CategoryModal` (also used by legacy `AccountCreator`/`CategoryCreator`)
- [x] `AppBaseData`, `IncomeExpensePair`: `feature/transaction-list` (also used by legacy-code, home, reports, search, transactions)
- [x] swipe listener (`verticalSwipeListener`, `rememberSwipeListenerState`): `feature/transaction-editor`
- [x] Move the three modules into `shared/ui` and delete them

## Notes

- 2026-12-13 Created. Already done without moving legacy helpers: `isNotNullOrBlank`, `toUpperCaseLocal`/`toLowerCaseLocal` and `capitalizeLocal` replaced with standard Kotlin. `SUGGESTIONS_LIMIT` is now a local constant in `Title.kt`. The `ChoosePeriodModal` custom-range date uses `TimeFormatter`. `HistoryDateDivider` formats its date patterns with java.time directly (same output). The three build files now name the real reason they still depend on legacy-code.
- 2026-12-14 Phase 1 (money, currency, input, swipe). Rewrote them in `shared/ui/core`: `com.ivy.ui.amount` (display and input formatting, same output), `com.ivy.ui.currency.IvyCurrency`, `com.ivy.ui.component.AmountCurrency` (replaces `AmountCurrencyB1`/`B1Row`, now a Row with a modifier), and `com.ivy.ui.SwipeListener.kt`. Every caller in the repo (about 47 files) now uses them. Deleted the legacy `AmountFormatting.kt`, `GesturesExt.kt`, `AmountCurrency.kt` (H1/H2Row/Caption were unused) and `IvyCurrency.kt`. Legacy `getDefaultFIATCurrency` now delegates. Formatting stays a pure function called during composition; moving it into view state for every screen is out of scope. `FormatMoneyUseCase` is unchanged. Verified: compile, `testDebugUnitTest` (plus a new `AmountFormattingTest`, 4 passing), detekt, `verifyPaparazziDebug`.
- 2026-12-14 Phase 2 (period model). Rewrote `TimePeriod`, `Month`, `FromToTimeRange`, `LastNTimeRange`, `PeriodState`/`LocalPeriodState` and `IntervalType.forDisplay`/`incrementDate` in `shared/ui/core` (`com.ivy.ui.period`). They no longer use the legacy date utils: the month-range math is private to `TimePeriod.kt`, and `Month.fromMonthValue` validates its input. `shared/ui/core` now depends on `shared/data/core` for `AppPreferences`, which `PeriodState` needs. The legacy-only transaction filters and `ClosedTimeRange` conversions stay in legacy as `FromToTimeRangeExt.kt`. Deleted the legacy `TimePeriod.kt`, `Month.kt`, `LastNTimeRange.kt`, `FromToTimeRange.kt`, `PeriodState.kt` and `IntervalTypeExt.kt`, and repointed about 35 files, including fully qualified references. The full domain `TimeRange` replacement is not attempted. Verified: compile, unit tests (new `TimePeriodTest`, 4 passing), detekt, Paparazzi.
- 2026-12-14 Phase 3 (other helpers, module move). `CreateAccountData`, `CreateCategoryData` and `AppBaseData` are now in `shared/ui/core` (`com.ivy.ui.model`, marked `@Immutable`). `IncomeExpensePair` is in `shared/domain` (`com.ivy.domain.model`). The swipe listener was done in Phase 1. Deleted the legacy copies and repointed all users. Moved the modules with `git mv`: `feature/common` to `shared/ui/common`, `feature/transaction-list` to `shared/ui/transaction-list`, and `feature/transaction-editor` to `shared/ui/transaction-editor`. Packages are unchanged. Updated `settings.gradle.kts` and the 17 build files that depend on them. The three modules no longer depend on `temp/legacy-code`, and none of their files import `com.ivy.legacy`/`com.ivy.wallet`. CLAUDE.md module list updated. Verified on a clean build: `assembleDebug`, `testDebugUnitTest`, `compileDebugAndroidTestKotlin`, detekt, `verifyPaparazziDebug`. Not run: instrumented tests (need a device).
- 2026-12-14 `composeStability.sh` passes. Renamed 5 already-baselined entries to their new packages in `ivy-compose-stability-baseline.txt`: `rememberSwipeListenerState`, `IntervalType.forDisplay`, `LastNTimeRange.forDisplay` and `TimePeriod.toDisplayShort/Long`, which are value-returning composables. No new entries were added. Done.
