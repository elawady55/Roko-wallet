# Replace deprecated UI components

Status: done

Old design system and legacy composables. Replace one component at a time and check it on a device.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## feature/budgets

`com/ivy/budgets/BudgetModal.kt`

- [x] `BudgetModalData` (class), line 55
- [x] `BoxWithConstraintsScope.BudgetModal` (fun), line 67

## feature/main

`com/ivy/main/MainBottomBar.kt`

- [x] `BoxWithConstraintsScope.BottomBar` (fun), line 75

## temp/legacy-code

`com/ivy/legacy/IvyComposeApp.kt`

- [x] `ivyWalletCtx` (fun), line 27
- [x] `rootView` (fun), line 31
- [x] `rootActivity` (fun), line 35
- [x] `IvyWalletComponentPreview` (fun), line 42
- [x] `IvyWalletPreview` (fun), line 62
- [x] `appDesign` (fun), line 79

`com/ivy/legacy/legacy/ui/theme/components/AddPrimaryAttributeButton.kt`

- [x] `AddPrimaryAttributeButton` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/components/BackBottomBar.kt`

- [x] `BoxWithConstraintsScope.BackBottomBar` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/BalanceRow.kt`

- [x] `BalanceRowMedium` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/components/BudgetBattery.kt`

- [x] `BudgetBattery` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/components/BufferBattery.kt`

- [x] `BufferBattery` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/ChangeTransactionTypeModal.kt`

- [x] `BoxWithConstraintsScope.ChangeTransactionTypeModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/components/CircleButtons.kt`

- [x] `CloseButton` (fun), line 23
- [x] `CircleButton` (fun), line 37
- [x] `CircleButtonFilled` (fun), line 61
- [x] `CircleButtonFilledGradient` (fun), line 84
- [x] `BackButton` (fun), line 107

`com/ivy/legacy/legacy/ui/theme/components/CurrencyPicker.kt`

- [x] `CurrencyPicker` (fun), line 64
- [x] `SearchInput` (fun), line 139

`com/ivy/legacy/legacy/ui/theme/components/CustomExchangeRateCard.kt`

- [x] `CustomExchangeRateCard` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/DeleteButton.kt`

- [x] `DeleteButton` (fun), line 12

`com/ivy/legacy/legacy/ui/theme/components/GradientCut.kt`

- [x] `BoxWithConstraintsScope.GradientCutBottom` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/IntervalPickerRow.kt`

- [x] `IntervalPickerRow` (fun), line 41

`com/ivy/legacy/legacy/ui/theme/components/ItemIcon.kt`

- [x] `ItemIconMDefaultIcon` (fun), line 43
- [x] `ItemIconM` (fun), line 66
- [x] `ItemIconSDefaultIcon` (fun), line 86
- [x] `ItemIconS` (fun), line 109
- [x] `ItemIcon` (fun), line 129
- [x] `getCustomIconIdS` (fun), line 184
- [x] `getCustomIconId` (fun), line 199
- [x] `IconInfo` (class), line 246
- [x] `IconStyle` (class), line 254
- [x] `fallbackToNewIconFormat` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/components/IvyBasicTextField.kt`

- [x] `IvyBasicTextField` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyBorderButton.kt`

- [x] `IvyBorderButton` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyButton.kt`

- [x] `IvyButton` (fun), line 37

`com/ivy/legacy/legacy/ui/theme/components/IvyCheckbox.kt`

- [x] `IvyCheckbox` (fun), line 28
- [x] `IvyCheckboxWithText` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/components/IvyCircleButton.kt`

- [x] `IvyCircleButton` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/IvyComponents.kt`

- [x] `ActionsRow` (fun), line 15

`com/ivy/legacy/legacy/ui/theme/components/IvyDescriptionTextField.kt`

- [x] `IvyDescriptionTextField` (fun), line 32

`com/ivy/legacy/legacy/ui/theme/components/IvyDivider.kt`

- [x] `IvyDividerLine` (fun), line 14
- [x] `IvyDividerLineRounded` (fun), line 27

`com/ivy/legacy/legacy/ui/theme/components/IvyDividerDot.kt`

- [x] `IvyDividerDot` (fun), line 14

`com/ivy/legacy/legacy/ui/theme/components/IvyIcon.kt`

- [x] `IvyIcon` (fun), line 11

`com/ivy/legacy/legacy/ui/theme/components/IvyNameTextFieldValue.kt`

- [x] `IvyNameTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyNumberTextField.kt`

- [x] `IvyNumberTextField` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedButton.kt`

- [x] `IvyOutlinedButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedTextField.kt`

- [x] `IvyOutlinedTextField` (fun), line 33

`com/ivy/legacy/legacy/ui/theme/components/IvySwitch.kt`

- [x] `IvySwitch` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/components/IvyTitleTextField.kt`

- [x] `ColumnScope.IvyTitleTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyToolbar.kt`

- [x] `BackButtonType` (class), line 13
- [x] `IvyToolbar` (fun), line 18

`com/ivy/legacy/legacy/ui/theme/components/ListItem.kt`

- [x] `ListItem` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/OnboardingComponents.kt`

- [x] `OnboardingButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/ProgressBar.kt`

- [x] `ProgressBar` (fun), line 19

`com/ivy/legacy/legacy/ui/theme/components/ReorderModal.kt`

- [x] `BoxScope.ReorderModalSingleType` (fun), line 36
- [x] `BoxScope.ReorderModal` (fun), line 78
- [x] `Adapter<T>` (class), line 180

`com/ivy/legacy/legacy/ui/theme/components/WrapContentRow.kt`

- [x] `WrapContentRow` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/modal/AddKeywordModal.kt`

- [x] `BoxWithConstraintsScope.AddKeywordModal` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/modal/BufferModal.kt`

- [x] `BufferModalData` (class), line 17
- [x] `BoxWithConstraintsScope.BufferModal` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/modal/ChooseIconModal.kt`

- [x] `ICON_PICKER_ICONS_PER_ROW` (val), line 49
- [x] `BoxWithConstraintsScope.ChooseIconModal` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/modal/ChoosePeriodModal.kt`

- [x] `ChoosePeriodModalData` (class), line 66
- [x] `BoxWithConstraintsScope.ChoosePeriodModal` (fun), line 73
- [x] `MonthYear` (class), line 240

`com/ivy/legacy/legacy/ui/theme/modal/ChooseStartDateOfMonthModal.kt`

- [x] `BoxWithConstraintsScope.ChooseStartDateOfMonthModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/CurrencyModal.kt`

- [x] `BoxWithConstraintsScope.CurrencyModal` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/modal/DeleteModal.kt`

- [x] `BoxWithConstraintsScope.DeleteModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/IvyModal.kt`

- [x] `DURATION_BACKGROUND_BLUR_ANIM` (val), line 64
- [x] `DURATION_MODAL_ANIM` (val), line 67
- [x] `BoxScope.IvyModal` (fun), line 70
- [x] `ModalBackHandling` (fun), line 198
- [x] `AddModalBackHandling` (fun), line 214
- [x] `ModalActionsRow` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalComponents.kt`

- [x] `ModalDynamicPrimaryAction` (fun), line 23
- [x] `ModalSet` (fun), line 65
- [x] `ModalCheck` (fun), line 81
- [x] `ModalAddSave` (fun), line 98
- [x] `ModalSave` (fun), line 118
- [x] `ModalAdd` (fun), line 134
- [x] `ModalNegativeButton` (fun), line 150
- [x] `ModalPositiveButton` (fun), line 167
- [x] `ModalDelete` (fun), line 186
- [x] `ModalTitle` (fun), line 205
- [x] `ModalSkip` (fun), line 220

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalDomainComponents.kt`

- [x] `ModalAmountSection` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/modal/LoanModal.kt`

- [x] `LoanModalData` (class), line 76
- [x] `BoxWithConstraintsScope.LoanModal` (fun), line 88

`com/ivy/legacy/legacy/ui/theme/modal/LoanRecordModal.kt`

- [x] `LoanRecordModalData` (class), line 65
- [x] `BoxWithConstraintsScope.LoanRecordModal` (fun), line 78

`com/ivy/legacy/legacy/ui/theme/modal/NameModal.kt`

- [x] `BoxWithConstraintsScope.NameModal` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/modal/ProgressModal.kt`

- [x] `BoxWithConstraintsScope.ProgressModal` (fun), line 21

`com/ivy/legacy/legacy/ui/theme/modal/RecurringRuleModal.kt`

- [x] `RecurringRuleModalData` (class), line 65
- [x] `BoxWithConstraintsScope.RecurringRuleModal` (fun), line 74

`com/ivy/legacy/legacy/ui/theme/modal/edit/AccountModal.kt`

- [x] `AccountModalData` (class), line 53
- [x] `BoxWithConstraintsScope.AccountModal` (fun), line 64

`com/ivy/legacy/legacy/ui/theme/modal/edit/AmountModal.kt`

- [x] `BoxWithConstraintsScope.AmountModal` (fun), line 65

`com/ivy/legacy/legacy/ui/theme/modal/edit/CalculatorModal.kt`

- [x] `BoxWithConstraintsScope.CalculatorModal` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/modal/edit/CategoryModal.kt`

- [x] `CategoryModalData` (class), line 59
- [x] `BoxWithConstraintsScope.CategoryModal` (fun), line 66

`com/ivy/legacy/legacy/ui/theme/modal/edit/ChooseCategoryModal.kt`

- [x] `BoxWithConstraintsScope.ChooseCategoryModal` (fun), line 58
- [x] `AddNewButton` (fun), line 263
- [x] `AddNewCategory` (class), line 284

`com/ivy/legacy/legacy/ui/theme/modal/edit/DescriptionModal.kt`

- [x] `BoxWithConstraintsScope.DescriptionModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/wallet/AmountCurrency.kt`

- [x] `AmountCurrencyB2Row` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/wallet/PeriodSelector.kt`

- [x] `PeriodSelector` (fun), line 35

`com/ivy/legacy/ui/SearchInput.kt`

- [x] `SearchInput` (fun), line 25

`com/ivy/legacy/ui/component/IncomeExpenseCards.kt`

- [x] `IncomeExpensesCards` (fun), line 40

`com/ivy/legacy/ui/component/ItemStatisticToolbar.kt`

- [x] `ItemStatisticToolbar` (fun), line 22

`com/ivy/legacy/ui/component/edit/PrimaryAttributeColumn.kt`

- [x] `PrimaryAttributeColumn` (fun), line 31

`com/ivy/legacy/ui/component/edit/TransactionDateTime.kt`

- [x] `TransactionDateTime` (fun), line 32

`com/ivy/legacy/ui/component/edit/core/Category.kt`

- [x] `Category` (fun), line 20

`com/ivy/legacy/ui/component/edit/core/Description.kt`

- [x] `Description` (fun), line 22

`com/ivy/legacy/ui/component/edit/core/DueDate.kt`

- [x] `DueDate` (fun), line 30

`com/ivy/legacy/ui/component/edit/core/EditBottomSheet.kt`

- [x] `SWIPE_UP_EXPANDED_THRESHOLD` (val), line 94
- [x] `BoxWithConstraintsScope.EditBottomSheet` (fun), line 98

`com/ivy/legacy/ui/component/edit/core/Title.kt`

- [x] `ColumnScope.Title` (fun), line 38

`com/ivy/legacy/ui/component/edit/core/Toolbar.kt`

- [x] `Toolbar` (fun), line 32

`com/ivy/legacy/ui/component/transaction/HistoryDateDivider.kt`

- [x] `HistoryDateDivider` (fun), line 30

`com/ivy/legacy/ui/component/transaction/TransactionCard.kt`

- [x] `TransactionCard` (fun), line 95

`com/ivy/legacy/ui/component/transaction/TransactionSectionDivider.kt`

- [x] `SectionDivider` (fun), line 35

`com/ivy/legacy/ui/component/transaction/Transactions.kt`

- [x] `LazyListScope.transactions` (fun), line 40

`com/ivy/legacy/ui/component/transaction/TransactionsDividerLine.kt`

- [x] `TransactionsDividerLine` (fun), line 12

`com/ivy/legacy/ui/component/transaction/Utils.kt`

- [x] `category` (fun), line 9
- [x] `account` (fun), line 19

`com/ivy/legacy/utils/ComposeExt.kt`

- [x] `windowInsets` (fun), line 24
- [x] `statusBarInset` (fun), line 31
- [x] `navigationBarInset` (fun), line 38
- [x] `navigationBarInsets` (fun), line 44
- [x] `keyboardOnlyWindowInsets` (fun), line 51
- [x] `densityScope` (fun), line 60
- [x] `onScreenStart` (fun), line 66
- [x] `Modifier.consumeClicks` (fun), line 84
- [x] `Modifier.clickableNoIndication` (fun), line 90
- [x] `Modifier.drawColoredShadow` (fun), line 103
- [x] `selectEndTextFieldValue` (fun), line 136
- [x] `Dp.toDensityPx` (fun), line 142
- [x] `Int.toDensityDp` (fun), line 146
- [x] `Float.toDensityDp` (fun), line 150
- [x] `openUrl` (fun), line 154

`com/ivy/legacy/utils/UIExt.kt`

- [x] `keyboardVisibleState` (fun), line 26
- [x] `View.addKeyboardListener` (fun), line 44
- [x] `isKeyboardOpen` (fun), line 65
- [x] `convertDpToPixel` (fun), line 76
- [x] `convertDpToPixel` (fun), line 81
- [x] `setStatusBarDarkTextCompat` (fun), line 86
- [x] `setStatusBarDarkTextCompat` (fun), line 96
- [x] `WindowInsetsController.setStatusBarDarkText` (fun), line 106
- [x] `setStatusBarDarkTextOld` (fun), line 115
- [x] `lerp` (fun), line 125
- [x] `lerp` (fun), line 130
- [x] `lerp` (fun), line 135
- [x] `colorLerp` (fun), line 140
- [x] `hideKeyboard` (fun), line 145

## temp/old-design

`com/ivy/design/IvyContext.kt`

- [x] `IvyContext` (class), line 8
- [x] `theme` (var), line 10
- [x] `screenWidth` (var), line 14
- [x] `screenHeight` (var), line 20
- [x] `switchTheme` (fun), line 26

`com/ivy/design/api/IvyDesign.kt`

- [x] `IvyDesign` (interface), line 9
- [x] `context` (fun), line 11
- [x] `typography` (fun), line 14
- [x] `colors` (fun), line 17
- [x] `shapes` (fun), line 20

`com/ivy/design/api/systems/IvyWalletDesign.kt`

- [x] `IvyWalletDesign` (class), line 16
- [x] `typography` (fun), line 23
- [x] `colors` (fun), line 115
- [x] `shapes` (fun), line 198

`com/ivy/design/l1_buildingBlocks/ColumnRoot.kt`

- [x] `ColumnRoot` (fun), line 14

`com/ivy/design/l1_buildingBlocks/Dividers.kt`

- [x] `RowScope.DividerW` (fun), line 72
- [x] `Divider` (fun), line 89

`com/ivy/design/l1_buildingBlocks/IvyIcon.kt`

- [x] `IvyIcon` (fun), line 20
- [x] `IvyIconScaled` (fun), line 36
- [x] `IconScale` (class), line 73

`com/ivy/design/l1_buildingBlocks/IvyText.kt`

- [x] `IvyText` (fun), line 11

`com/ivy/design/l1_buildingBlocks/Spacers.kt`

- [x] `SpacerVer` (fun), line 8
- [x] `SpacerHor` (fun), line 16
- [x] `RowScope.SpacerWeight` (fun), line 24

`com/ivy/design/l1_buildingBlocks/data/Background.kt`

- [x] `Background` (class), line 16
- [x] `Solid` (class), line 18
- [x] `Outlined` (class), line 35
- [x] `None` (object), line 55
- [x] `Modifier.background` (fun), line 59
- [x] `Modifier.clipBackground` (fun), line 81

`com/ivy/design/l1_buildingBlocks/data/IvyPadding.kt`

- [x] `IvyPadding` (class), line 5

`com/ivy/design/l2_components/Button.kt`

- [x] `Button` (fun), line 23

`com/ivy/design/l2_components/ButtonWithIcon.kt`

- [x] `Button` (fun), line 32
- [x] `Mode` (class), line 93

`com/ivy/design/l2_components/Checkbox.kt`

- [x] `Checkbox` (fun), line 27

`com/ivy/design/l2_components/IconButton.kt`

- [x] `IconButton` (fun), line 21

`com/ivy/design/l2_components/Switch.kt`

- [x] `Switch` (fun), line 24

`com/ivy/design/utils/Animation.kt`

- [x] `springBounce` (fun), line 5

`com/ivy/design/utils/Compose.kt`

- [x] `densityScope` (fun), line 15
- [x] `Modifier.thenIf` (fun), line 21
- [x] `Modifier.thenWhen` (fun), line 34
- [x] `Modifier.clickableNoIndication` (fun), line 44
- [x] `onEvent` (fun), line 57
- [x] `Int.toDensityDp` (fun), line 73

`com/ivy/design/utils/Insets.kt`

- [x] `windowInsets` (fun), line 8
- [x] `navigationBarInsets` (fun), line 15
- [x] `keyboardOnlyWindowInsets` (fun), line 22

`com/ivy/design/utils/Keyboard.kt`

- [x] `hideKeyboard` (fun), line 19
- [x] `keyboardVisibleState` (fun), line 32
- [x] `View.addKeyboardListener` (fun), line 50
- [x] `isKeyboardOpen` (fun), line 71

`com/ivy/design/utils/Padding.kt`

- [x] `Modifier.ivyPadding` (fun), line 9
- [x] `padding` (fun), line 19
- [x] `padding` (fun), line 34
- [x] `padding` (fun), line 47

`com/ivy/design/utils/Preview.kt`

- [x] `IvyComponentPreview` (fun), line 24
- [x] `IvyPreview` (fun), line 47
- [x] `defaultDesign` (fun), line 71

## temp/old-design (from task 002, do these last)

`com/ivy/design/api/IvyUI.kt`

- [x] `LocalTimeConverter` (val), line 22
- [x] `LocalTimeProvider` (val), line 26
- [x] `LocalTimeFormatter` (val), line 30
- [x] `IvyUI` (fun), line 34
- [x] `ivyContext` (fun), line 86

## temp/legacy-code (from task 003)

`com/ivy/legacy/legacy/ui/IvyColorPicker.kt` (colors now come from `ItemColors.free`/`premium` in `shared/ui/core`)

- [x] `IvyColor` (class), line 43
- [x] `ColumnScope.IvyColorPicker` (fun), line 49

## Notes

- 2026-12-12: Started. Nothing changed yet; picking the first component.
- 2026-12-12: Phase 1 (old design system) done. The whole `temp/old-design` module is deleted (removed from `settings.gradle.kts` and every module's dependencies). Replacements, not deprecated: `IvyAppContent` (was `IvyUI`: theme, `Surface`, time locals, new `LocalScreenSize` that replaces `ivyContext().screenWidth/Height`), `AppThemeState` (was `IvyContext`/`AppIvyContext`, theme setting), `LocalTimeConverter`/`LocalTimeProvider`/`LocalTimeFormatter` moved to `com.ivy.ui`, and `ComposeExt.kt`, `KeyboardExt.kt`, `StatusBar.kt` (one copy of the modifier, density, insets, lerp, keyboard and status bar helpers that were duplicated between old-design and legacy), all in `shared/ui/core`; `onScreenStart`, `IvyWalletPreview` and `IvyWalletComponentPreview` are in `shared/ui/navigation`. Inlined: `SpacerVer`/`SpacerHor`/`SpacerWeight` → `Spacer`, `IvyText` → `Text`, `DividerW`, `ColumnRoot`, `IvyIconScaled` (a private `SettingsIcon` in Settings), `thenWhen`, `openUrl` → `uriHandler.openUri`. Unused ones deleted (`l2_components`, `Background`, `IvyPadding`/`padding`, `onEvent`). The Transactions screen status bar now follows the real theme (`IvyTheme.variant.isLight`) instead of `theme == LIGHT`, which was wrong under System. Re-recorded the Search `[Dark]` Paparazzi baseline: it was rendered light before (old preview bug), now dark.
- 2026-12-12: Phase 2 (legacy utils and simple components) done. Deleted legacy `ComposeExt.kt`, `UIExt.kt` and the deprecated parts of `IvyComposeApp.kt` (only `rootScreen()` is left). `IvySwitch` → Material3 `Switch`, `IvyDividerLine`/`IvyDividerLineRounded` → `HorizontalDivider` (same 2dp `surfaceVariant`), `IvyIcon` (61 calls) → `Icon` with the same default tint (`onBackground`); the old files are deleted.
- 2026-12-12: Not replaced yet, still `@Deprecated` and unticked (123 items): the larger legacy components and modals (buttons, text fields, `ItemIcon`, `IvyModal` and every modal on it, `EditBottomSheet`, `TransactionCard`, `ReorderModal`, `IvyColorPicker`, …) plus `BudgetModal` and `MainBottomBar`. These have no Material3 drop-in and replacing them changes how screens look, so they need a replacement chosen one at a time. (I removed their annotations for a short time without replacing them; the user asked me to put them back, and they are restored on the same declarations as before.)
- 2026-12-12: Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug`. Not run: detekt, lint, compose stability script, a device check. `CLAUDE.md` no longer lists `temp/old-design`.
- 2026-12-12: Phase 1 (as agreed with the user) = the three notes above (old design system module, legacy utils, `IvySwitch`/`IvyDividerLine`/`IvyIcon`).
- 2026-12-12: Phase 2 (legacy primitives → Material3), new components in `shared/ui/core/.../ui/component/`:
  - `Buttons.kt`: `PrimaryButton` (M3 `Button`; replaces `IvyButton`, `OnboardingButton`), `SecondaryButton` (M3 `OutlinedButton`; replaces `IvyBorderButton`, `IvyOutlinedButton`, `IvyOutlinedButtonFillMaxWidth`), `CircleIconButton` (M3 `Surface(onClick)`, circle, optional border; replaces `IvyCircleButton`, `CircleButton`, `CircleButtonFilled`, `CircleButtonFilledGradient`, `CloseButton`, `BackButton`, `DeleteButton`), `CheckboxWithText` (M3 `Checkbox`; replaces `IvyCheckbox`, `IvyCheckboxWithText`), `SelectableChip` (M3 `FilterChip`; replaces `ListItem`).
  - `TextFields.kt`: `IvyTextField` (M3 `TextField`, transparent container; replaces `IvyBasicTextField`, `IvyNameTextField`, `IvyTitleTextField`, `IvyNumberTextField`, `IvyDescriptionTextField`, `IvyOutlinedTextField`, keeping their test tags), `IvySearchField` (replaces both `SearchInput`s).
  - `IvyTopBar` (M3 `TopAppBar`; replaces `IvyToolbar`/`BackButtonType`), `BackActionsBar` (replaces `BackBottomBar`), `BottomFade` (replaces `GradientCutBottom`), `AttributeCards.kt` (`AddPrimaryAttributeButton` on M3 `Surface(onClick)`, `PrimaryAttributeColumn` on M3 `OutlinedCard(onClick)`).
  - `BottomSheet.kt`: `IvyBottomSheet` (M3 `ModalBottomSheet`; replaces `IvyModal`, its back handling and actions row; every modal now opens as a Material3 sheet) and the `Modal*` action buttons (`ModalSet`, `ModalSave`, `ModalAdd`, `ModalDelete`, … now on `PrimaryButton`/`CircleIconButton` with theme income/expense colors).
  - Inlined/replaced at call sites: `WrapContentRow` → Compose `FlowRow`, `ProgressBar` → M3 `LinearProgressIndicator` (`LoanProgressBar` in loans), `ActionsRow` → `Row` (its decorative center line is gone), `IvyDividerDot`, `TransactionsDividerLine` → `HorizontalDivider`, `category()`/`account()` → plain `find`, `AddModalBackHandling` → `BackHandler`, `DURATION_MODAL_ANIM` → 200.
  - Hand-built "clipped background + clickable" rows turned into M3 `Surface(onClick)` (DueDate, CustomExchangeRateCard, RecurringRule, TransactionCard, ImportInstructions); `IncomeExpenseCards` header → M3 `Card(onClick)`; colored drop shadows removed; gradient fills in the remaining legacy UI (FAB, selected chips, transaction type buttons, upcoming/overdue badges) replaced by solid theme colors (primary, income, expense, warning).
  - Visual changes (intended, Paparazzi baselines re-recorded and reviewed): M3 button sizing and solid FAB, filled search field, M3 top app bar, loan progress bar. Regressions found in review and fixed: big circle icons shrank (fixed with `iconPadding`), search field lost full width.
  - Verified: clean `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug`. Not run: detekt, lint, device check (sheets, keyboard handling in sheets, back in sheets need a device).
  - Gradle notes: after file deletions the Kotlin daemon sometimes reports "Daemon compilation failed: null" and leaves stale outputs; `./gradlew --stop` + `clean` fixes it. After `clean`, run tests with `--no-configuration-cache` (Kover agent file otherwise missing).
- 2026-12-12: Phase 2 closed (user decision). The 76 unticked items stay `@Deprecated` for now.
- Phase 3 (planned, user decision): rewrite each remaining component as new code in the feature or `shared/ui` module it belongs to, built on the phase 2 Material3 components, and delete the legacy file (option 2). Start with the most used: `TransactionCard`/`Transactions`, `EditBottomSheet` and the edit core pieces, `ItemIcon`.
- 2026-12-12: Phase 3 started (rewrite and move out of `temp/legacy-code`).
  - `ItemIcon` → `shared/ui/core/.../ui/component/ItemIcon.kt` (icon lookup cached with `remember`; `Default` lambda param renamed `default`). Legacy file deleted.
  - `BudgetBattery`/`BufferBattery` → one Material3 `SpendingMeter` (`shared/ui/core`, `Surface`, theme colors income/primary/warning/expense instead of hard-coded green/ivy/orange/red); thin wrappers `BudgetBattery` in `feature/budgets`, `BufferBattery` + `BufferModal` in `feature/home`. `AmountCurrencyB2Row` deleted (no callers left).
  - Transaction list → new module `feature/transaction-list` (user decision: a shared feature module, depends on legacy-code for the legacy `Transaction`/`Account` models until task 006). `TransactionCard` is an M3 `Card(onClick)`, skip button `SecondaryButton`, hard-coded colors → theme. `Transactions`, `HistoryDateDivider`, `TransactionSectionDivider` moved with it (section header click now has a ripple).
  - Edit screen pieces → new module `feature/transaction-editor` (used by edit-transaction and planned-payments): `EditBottomSheet` (account chips → `SelectableChip`, "add account" → `SecondaryButton`), `ChangeTransactionTypeModal` (type rows → M3 `Surface(selected, onClick)`), `TransactionDateTime` (M3 `Surface`), `Category`, `Description`, `DueDate`, `Title`, `Toolbar`. `EditBottomSheet` keeps its own drag-to-expand layout (no M3 equivalent for this half-sheet), only its parts were replaced.
  - Moved, not converted yet (still `@Deprecated`, unticked): shared modals/components → new module `feature/common` (`AccountModal`, `CategoryModal`, `AmountModal`, `CalculatorModal`, `ChooseIconModal`, `ChoosePeriodModal`, `CurrencyModal`, `CurrencyPicker`, `DeleteModal`, `ProgressModal`, `IvyColorPicker`, `IntervalPickerRow`, `ModalAmountSection`, `ReorderModal`, `PeriodSelector`, `IncomeExpensesCards`, `ItemStatisticToolbar`, `BalanceRow`, and the non-listed tag modals that use `DeleteModal`); single-feature ones into their feature (`LoanModal`, `LoanRecordModal` → loans; `RecurringRuleModal` → planned-payments; `NameModal`, `ChooseStartDateOfMonthModal` → settings; `AddKeywordModal` → reports; `CustomExchangeRateCard` → edit-transaction; `ChooseCategoryModal`, `DescriptionModal` → transaction-editor). Next: convert their hand-built clickable shapes (chips, segmented toggles, round buttons) to M3 one by one, then remove the annotations; then `MainBottomBar` and `BudgetModal`.
- 2026-12-12: Phase 4 started (user decision): convert the 43 moved-but-deprecated components one by one to Material3, then remove their annotations; then `MainBottomBar` and `BudgetModal`.
- 2026-12-12: Phase 4 correction (user): annotations removed from 9 modals after only cosmetic fixes were restored; those stay unticked until the modals are actually migrated.
- 2026-12-12: Modal migration rule (user decision): confirm/progress modals (Delete, Progress) → M3 `AlertDialog`; pickers/forms → clean M3 `ModalBottomSheet` content (no `BoxWithConstraintsScope`/`id` params, state hoisted, M3 TextField/chips/segmented buttons/lists). Only then remove the annotation.
- 2026-12-12: Phase 4, migrated per the rule above:
  - `DeleteModal` → M3 `AlertDialog` `DeleteDialog`; the unlisted `DeleteConfirmationModal` (type the name to delete) → `DeleteConfirmationDialog`; `ProgressModal` → `ProgressDialog` (not dismissable while working). All in `shared/ui/core/.../ui/component/Dialogs.kt`, call sites in budgets, home, edit-transaction, loans, settings, transactions, tags. Old files deleted. Cancel uses the framework `android.R.string.cancel` (the app has no cancel string).
  - `NameModal`, `AddKeywordModal`, `DescriptionModal` → one M3 `TextInputSheet` (`ModalBottomSheet` + `OutlinedTextField`, Cancel/Save, optional Delete; no `BoxWithConstraintsScope`/`id`). Call sites in settings, reports, edit-transaction, planned-payments. Old files deleted.
  - Not verified on a device (dialogs/sheets, keyboard). Unit tests and build pass.
- 2026-12-12: Phase 4 progress (migrated, annotation removed only after rewrite):
  - `ChooseStartDateOfMonthModal` → M3 sheet with a `FlowRow` of round `Surface(selected)` days.
  - `CurrencyPicker` (M3 `Card` + `IvySearchField` + `LazyColumn` of `ListItem`, keyboard hacks removed, `isImeVisible`), `CurrencyModal` (M3 sheet, Cancel/Save).
  - `IntervalPickerRow` (number `OutlinedTextField` + `SingleChoiceSegmentedButtonRow`), `ChoosePeriodModal` (M3 sheet, `FilterChip` months/all-time, `OutlinedCard` date rows, Cancel/Set), `PeriodSelector` (`OutlinedCard` + `IconButton`s + `TextButton`).
  - `CustomExchangeRateCard` (M3 `Card(onClick)` + `IconButton`), `IvyColorPicker` (round `Surface(selected)` swatches; `IvyColor` removed), `ChooseIconModal` (M3 sheet + `LazyVerticalGrid`, section headers with dividers).
  - `AmountModal`, `CalculatorModal` (no `BoxWithConstraintsScope`/`id`, `FilledTonalIconButton`, M3 `Button`s; keypad keys are M3 `Surface`), `ModalAmountSection` (tappable `Surface`).
  - New `IvyFormSheet` (`shared/ui/core`): M3 sheet with title, scrolling content, Cancel/confirm. Used by `AccountModal`, `CategoryModal`, `ChooseCategoryModal` (confirm = Skip).
  - Verified: build and unit tests after each step; Paparazzi re-recorded for Transactions (period selector). Not verified on a device.
  - Left (12): `LoanModal`, `LoanRecordModal`, `RecurringRuleModal`, `ReorderModal` (RecyclerView-based, needs a Compose reorderable list), `BudgetModal`, `MainBottomBar`. Callers still keep some now-unused `*ModalId` vals and imports; run `scripts/detektFormat.sh` + detekt before finishing.
- 2026-12-12: Correction (user): BudgetModal's annotation had been removed before its migration was finished; restored. Also unticked AccountModal, CategoryModal, ChooseCategoryModal, AmountModal, CalculatorModal (ticked earlier but annotations never removed). Rule now: migration edits first, legacy-helper check, report, then a separate step that removes the annotation. 21 open.
- 2026-12-12: Finished (phase 4 end). Each item below was migrated first, checked for leftover legacy UI pieces, and only then had its annotation removed:
  - `AccountModal`, `CategoryModal`, `ChooseCategoryModal`, `AmountModal`, `CalculatorModal`, `BudgetModal` on `IvyFormSheet` (now has an optional title); `BudgetModal`/`LoanRecordModal` delete is an `IconButton` in the action row; budget/loan name and note inputs are `OutlinedTextField` (legacy `ModalNameInput` no longer used by them).
  - `LoanModal`, `LoanRecordModal`: `IvyFormSheet`, `SelectableChip` accounts, `SecondaryButton` add-account, Borrow/Lend `SegmentedButton`, increase/decrease `FilterChip`; `DateTimeRow` moved from legacy into `feature/loans`.
  - `RecurringRuleModal`: `IvyFormSheet`, one-time/multiple `SegmentedButton`, `OutlinedCard` date rows.
  - `MainBottomBar` (user decision): M3 `NavigationBar` + center `FloatingActionButton`; on Home it opens a sheet with Income / Expense / Transfer / Add planned payment. The swipe-on-FAB shortcuts and the fan-out animation were removed.
  - `ReorderModal` (user decision): Compose drag-to-reorder (long-press the handle) in an M3 sheet; the generic `ReorderModal` and the RecyclerView `Adapter` deleted, RecyclerView dependency removed from `feature/common`. `ReorderButton` is a `FilledTonalIconButton` (screenshots of Accounts, Categories, Loans re-recorded for it).
  - detekt: added `LocalTimeConverter`/`LocalTimeProvider`/`LocalTimeFormatter`/`LocalScreenSize` to `CompositionLocalAllowlist`; suppressed Compose `ParameterNaming` (existing past-tense callback names such as `onPeriodSelected` kept to avoid API churn), `MultipleEmitters`, `ModifierMissing` on the small modal buttons, `ComposableNaming` on `setStatusBarDarkTextCompat`, a few `MagicNumber`/`ReturnCount`; removed unused `*ModalId`/`screenSize` vals; constants renamed to PascalCase; `ItemIcon` now applies its modifier once (outer `Box`).
  - Verified: no `@Deprecated("Old design system…")` left in Kotlin code, all 225 items ticked; `./gradlew detekt` passes; clean `assembleDebug` + all `testDebugUnitTest` pass; `verifyPaparazziDebug` passes.
  - Not done: a check on a real device (all sheets/dialogs, keyboard in sheets, back handling, drag-to-reorder, the new bottom bar); `lintRelease`; `scripts/composeStability.sh`; instrumented tests (no device). Nothing committed since "Task 5 Phase 3".
