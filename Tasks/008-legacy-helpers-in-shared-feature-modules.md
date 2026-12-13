# Remove legacy-code from the shared feature modules

Status: todo

Task 5 added three shared feature modules: `feature/transaction-list`, `feature/transaction-editor` and `feature/common`. They were to move to `shared/ui` once task 6 removed the legacy models. Task 6 did that, but they still depend on `temp/legacy-code` for the helpers below. Those helpers are pre-refactor code meant to be **replaced**, not moved into shared modules (see `CLAUDE.md` and upstream #2613). Replace them here, then move the three modules into `shared/ui`.

## Money formatting and amount input

`FormatMoneyUseCase` (`shared/ui/core`) is the newer formatter. It is not a drop-in replacement:
- It is a suspend use case for ViewModels, while these composables format `Double`s during composition. View state should carry already-formatted strings.
- It has no per-currency decimal places. Legacy `format(currency)` uses `IvyCurrency.getDecimalPlaces` (JPY 0, BTC 8).
- There is no replacement yet for amount input: `formatInputAmount`, `amountToDoubleOrNull`, `localDecimalSeparator`, `formatInt`, `normalizeExpression` (calculator).

- [ ] `Double.format(currency)` / `format(digits)`: `HistoryDateDivider`, `TransactionSectionDivider`, `TransactionCard`, `EditBottomSheet`, `AmountModal`, `CalculatorModal`, `BalanceRow`, `IncomeExpenseCards`
- [ ] `shortenAmount` / `shouldShortAmount`: `BalanceRow`
- [ ] amount input helpers: `AmountModal`, `CalculatorModal`
- [ ] `AmountCurrencyB1` (legacy composable): `TransactionCard`
- [ ] `IvyCurrency` (currency list, decimal places): all three modules

## Period model

`TimePeriod`, `Month`, `FromToTimeRange`, `LastNTimeRange`, `PeriodState`/`LocalPeriodState`, `IntervalType.forDisplay`. `shared/domain` has only the start of a replacement (`TimeRange`). Used by `ChoosePeriodModal`, `PeriodSelector`, `IntervalPickerRow`.

- [ ] Period model and `PeriodState` out of legacy-code

## Other

- [ ] `CreateAccountData` / `CreateCategoryData`: `AccountModal`, `CategoryModal` (also used by legacy `AccountCreator`/`CategoryCreator`)
- [ ] `AppBaseData`, `IncomeExpensePair`: `feature/transaction-list` (also used by legacy-code, home, reports, search, transactions)
- [ ] swipe listener (`verticalSwipeListener`, `rememberSwipeListenerState`): `feature/transaction-editor`
- [ ] Move the three modules into `shared/ui` and delete them

## Notes

- 2026-12-13 Created. Already done without moving legacy helpers: `isNotNullOrBlank`, `toUpperCaseLocal`/`toLowerCaseLocal` and `capitalizeLocal` replaced with standard Kotlin. `SUGGESTIONS_LIMIT` is now a local constant in `Title.kt`. The `ChoosePeriodModal` custom-range date uses `TimeFormatter`. `HistoryDateDivider` formats its date patterns with java.time directly (same output). The three build files now name the real reason they still depend on legacy-code.
