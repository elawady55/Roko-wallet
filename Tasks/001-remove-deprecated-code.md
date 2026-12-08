# Remove all deprecated declarations

Status: done

Remove every `@Deprecated` declaration from the codebase, replacing its usages first.

Scanned 2026-12-08: 622 declarations in 195 files. Line numbers are those of the annotation at scan time.

## shared/base

`com/ivy/base/legacy/FileUtil.kt`

- [x] `saveFile` (fun), line 13

## temp/legacy-code

`com/ivy/legacy/IvyWalletCtx.kt`

- [x] `timePicker` (fun), line 131

- [x] `googleSignIn` (var), line 145

`com/ivy/legacy/data/DueSection.kt`

- [x] `DueSection` (class), line 16

`com/ivy/legacy/frp/Composition2.kt`

- [x] `A.asParamTo2` (fun), line 20

- [x] `((A) -> Option<B>).thenMaybe2` (fun), line 39

- [x] `((A) -> Option<Unit>).fixUnit2` (fun), line 48

`com/ivy/legacy/frp/monad/Res.kt`

- [x] `tryOp` (fun), line 19

- [x] `tryOpWithParam` (fun), line 30

`com/ivy/legacy/frp/view/FRPComposable.kt`

- [x] `BoxWithConstraintsScope.FRP` (fun), line 11

`com/ivy/legacy/frp/viewmodel/FRPViewModel.kt`

- [x] `FRPViewModel<S, E>` (class), line 10

`com/ivy/legacy/frp/viewmodel/ViewmodelUtils.kt`

- [x] `MutableStateFlow<T>.readOnly` (fun), line 6

`com/ivy/legacy/legacy/ui/theme/components/DateTimeRow.kt`

- [x] `getTrueDate` (fun), line 59

`com/ivy/legacy/legacy/ui/theme/components/ItemIcon.kt`

- [x] `ItemIconL` (fun), line 23

`com/ivy/legacy/legacy/ui/theme/components/IvyChecklistTextField.kt`

- [x] `IvyChecklistTextField` (fun), line 36

`com/ivy/legacy/legacy/ui/theme/components/charts/linechart/IvyLineChart.kt`

- [x] `Value` (class), line 43

- [x] `Function` (class), line 49

- [x] `TapEvent` (class), line 64

- [x] `FunctionPoint` (class), line 70

- [x] `yValues` (fun), line 77

- [x] `DrawScope.drawTappedPoint` (fun), line 95

- [x] `DrawScope.drawFunctions` (fun), line 133

- [x] `DrawScope.drawFunction` (fun), line 167

- [x] `calculateXCoordinate` (fun), line 252

- [x] `IvyLineChart` (fun), line 288

- [x] `IvyChart` (fun), line 331

`com/ivy/legacy/legacy/ui/theme/modal/MonthPickerModal.kt`

- [x] `BoxWithConstraintsScope.MonthPickerModal` (fun), line 43

`com/ivy/legacy/utils/DateExt.kt`

- [x] `timeNowLocal` (fun), line 20

- [x] `dateNowLocal` (fun), line 23

- [x] `timeUTC` (fun), line 30

- [x] `startOfDayNowUTC` (fun), line 38

- [x] `LocalDateTime.formatNicelyWithTime` (fun), line 88

- [x] `LocalDateTime.formatLocalTime` (fun), line 129

- [x] `LocalDate.formatDateOnly` (fun), line 136

- [x] `LocalDate.formatDateOnlyWithYear` (fun), line 139

- [x] `LocalDate.formatDateWeekDayLong` (fun), line 143

- [x] `LocalDateTime.convertUTCtoLocal` (fun), line 206

- [x] `LocalDateTime.convertUTCto` (fun), line 211

- [x] `LocalTime.convertLocalToUTC` (fun), line 216

- [x] `LocalTime.convertUTCToLocal` (fun), line 222

`com/ivy/legacy/utils/UiText.kt`

- [x] `UiText` (interface), line 8

- [x] `DynamicString` (class), line 11

- [x] `StringResource` (class), line 15

- [x] `asString` (fun), line 22

## temp/old-design

`com/ivy/design/l1_buildingBlocks/Dividers.kt`

- [x] `DividerH` (fun), line 16

- [x] `DividerV` (fun), line 44

- [x] `DividerSize` (class), line 102

- [x] `Fixed` (class), line 104

- [x] `FillMax` (class), line 107

`com/ivy/design/l1_buildingBlocks/Shapes.kt`

- [x] `ShapeOutlined` (fun), line 35

`com/ivy/design/l2_components/Checkbox.kt`

- [x] `CheckboxWithText` (fun), line 49

`com/ivy/design/l2_components/InputField.kt`

- [x] `InputField` (fun), line 34

- [x] `EditText.selectTextEnd` (fun), line 221

- [x] `IvyInputType` (class), line 226

- [x] `IvyImeAction` (class), line 240

- [x] `InputFieldFocus` (class), line 246

`com/ivy/design/l3_ivyComponents/ScreenTitle.kt`

- [x] `ScreenTitleLarge` (fun), line 16

- [x] `ScreenTitle` (fun), line 31

- [x] `ScreenTitle` (fun), line 46

`com/ivy/design/utils/Android.kt`

- [x] `postDelayed` (fun), line 6

`com/ivy/design/utils/Keyboard.kt`

- [x] `View.showKeyboard` (fun), line 13

`com/ivy/design/utils/View.kt`

- [x] `Float.dpToPx` (fun), line 7

- [x] `Int.dpToPx` (fun), line 12

## Notes

### 2026-12-08: unused UI code (current focus: UI, nothing touching the database)

- Removed 29 declarations (622 → 593). They are ticked in the list above.
- Deleted files: `FRPComposable.kt`, `MonthPickerModal.kt`, `IvyLineChart.kt`, `UiText.kt`, `InputField.kt`.
- Removed from other files: `getTrueDate`, `ItemIconL`, `timePicker`, `ShapeOutlined`, `CheckboxWithText`, `ScreenTitleLarge`, `View.showKeyboard`, and their previews.
- Verified: `assembleDebug` and `testDebugUnitTest` pass. Not run: detekt, lint, screenshot comparison, on-device check.
- Second pass: 16 more unused declarations removed (577 left), build and unit tests pass.
- User decision: do all non-database items in stages. Compile (`assembleDebug`) between batches and run unit tests only at the end. Use CodeGraph to check callers.
- Third pass: 7 more removed (570 left); compiles, unit tests not run yet.
- Removed `saveFile` and `DueSection` (568 left); compiles. The three `*Legacy` report events are in use by `ReportScreen.kt`.
- Date helpers, first batch: 7 removed (561 left), call sites use `formatLocal` with the same patterns; compiles.
- Removed `timeNowLocal` and `dateNowLocal` (559 left), callers use `java.time` directly; compiles.
- User decision: replace `timeNowUTC` / `dateNowUTC` by injecting `TimeProvider` (keep UTC: `utcNow().atZone(ZoneOffset.UTC)`). The six feature ViewModels are done and compile. Remaining callers: `FromToTimeRange`, `Month`, `TimePeriod`, `CSVImporter`, `ChoosePeriodModal`, `TransactionCard`, `PieChart`, `DateExt`, and previews. The two helpers stay unticked until those are moved.
- Left: more unused declarations may exist (only names with at most two occurrences were checked). Deprecated UI still in use needs a Material3 replacement per caller.

### 2026-12-08: closed

- Done here: the 63 declarations ticked above. Compiles and unit tests pass. Not run: detekt, lint, screenshot comparison, on-device check.
- The 559 unfinished ones moved to tasks 002-007 (007 is the database work).
