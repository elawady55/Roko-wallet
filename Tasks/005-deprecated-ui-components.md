# Replace deprecated UI components

Status: in-progress

Old design system and legacy composables. Replace one component at a time and check it on a device.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## feature/budgets

`com/ivy/budgets/BudgetModal.kt`

- [ ] `BudgetModalData` (class), line 55
- [ ] `BoxWithConstraintsScope.BudgetModal` (fun), line 67

## feature/main

`com/ivy/main/MainBottomBar.kt`

- [ ] `BoxWithConstraintsScope.BottomBar` (fun), line 75

## temp/legacy-code

`com/ivy/legacy/IvyComposeApp.kt`

- [x] `ivyWalletCtx` (fun), line 27
- [x] `rootView` (fun), line 31
- [x] `rootActivity` (fun), line 35
- [x] `IvyWalletComponentPreview` (fun), line 42
- [x] `IvyWalletPreview` (fun), line 62
- [x] `appDesign` (fun), line 79

`com/ivy/legacy/legacy/ui/theme/components/AddPrimaryAttributeButton.kt`

- [ ] `AddPrimaryAttributeButton` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/components/BackBottomBar.kt`

- [ ] `BoxWithConstraintsScope.BackBottomBar` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/BalanceRow.kt`

- [ ] `BalanceRowMedium` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/components/BudgetBattery.kt`

- [ ] `BudgetBattery` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/components/BufferBattery.kt`

- [ ] `BufferBattery` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/ChangeTransactionTypeModal.kt`

- [ ] `BoxWithConstraintsScope.ChangeTransactionTypeModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/components/CircleButtons.kt`

- [ ] `CloseButton` (fun), line 23
- [ ] `CircleButton` (fun), line 37
- [ ] `CircleButtonFilled` (fun), line 61
- [ ] `CircleButtonFilledGradient` (fun), line 84
- [ ] `BackButton` (fun), line 107

`com/ivy/legacy/legacy/ui/theme/components/CurrencyPicker.kt`

- [ ] `CurrencyPicker` (fun), line 64
- [ ] `SearchInput` (fun), line 139

`com/ivy/legacy/legacy/ui/theme/components/CustomExchangeRateCard.kt`

- [ ] `CustomExchangeRateCard` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/DeleteButton.kt`

- [ ] `DeleteButton` (fun), line 12

`com/ivy/legacy/legacy/ui/theme/components/GradientCut.kt`

- [ ] `BoxWithConstraintsScope.GradientCutBottom` (fun), line 20

`com/ivy/legacy/legacy/ui/theme/components/IntervalPickerRow.kt`

- [ ] `IntervalPickerRow` (fun), line 41

`com/ivy/legacy/legacy/ui/theme/components/ItemIcon.kt`

- [ ] `ItemIconMDefaultIcon` (fun), line 43
- [ ] `ItemIconM` (fun), line 66
- [ ] `ItemIconSDefaultIcon` (fun), line 86
- [ ] `ItemIconS` (fun), line 109
- [ ] `ItemIcon` (fun), line 129
- [ ] `getCustomIconIdS` (fun), line 184
- [ ] `getCustomIconId` (fun), line 199
- [ ] `IconInfo` (class), line 246
- [ ] `IconStyle` (class), line 254
- [ ] `fallbackToNewIconFormat` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/components/IvyBasicTextField.kt`

- [ ] `IvyBasicTextField` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyBorderButton.kt`

- [ ] `IvyBorderButton` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/components/IvyButton.kt`

- [ ] `IvyButton` (fun), line 37

`com/ivy/legacy/legacy/ui/theme/components/IvyCheckbox.kt`

- [ ] `IvyCheckbox` (fun), line 28
- [ ] `IvyCheckboxWithText` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/components/IvyCircleButton.kt`

- [ ] `IvyCircleButton` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/IvyComponents.kt`

- [ ] `ActionsRow` (fun), line 15

`com/ivy/legacy/legacy/ui/theme/components/IvyDescriptionTextField.kt`

- [ ] `IvyDescriptionTextField` (fun), line 32

`com/ivy/legacy/legacy/ui/theme/components/IvyDivider.kt`

- [x] `IvyDividerLine` (fun), line 14
- [x] `IvyDividerLineRounded` (fun), line 27

`com/ivy/legacy/legacy/ui/theme/components/IvyDividerDot.kt`

- [ ] `IvyDividerDot` (fun), line 14

`com/ivy/legacy/legacy/ui/theme/components/IvyIcon.kt`

- [x] `IvyIcon` (fun), line 11

`com/ivy/legacy/legacy/ui/theme/components/IvyNameTextFieldValue.kt`

- [ ] `IvyNameTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyNumberTextField.kt`

- [ ] `IvyNumberTextField` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedButton.kt`

- [ ] `IvyOutlinedButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/IvyOutlinedTextField.kt`

- [ ] `IvyOutlinedTextField` (fun), line 33

`com/ivy/legacy/legacy/ui/theme/components/IvySwitch.kt`

- [x] `IvySwitch` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/components/IvyTitleTextField.kt`

- [ ] `ColumnScope.IvyTitleTextField` (fun), line 38

`com/ivy/legacy/legacy/ui/theme/components/IvyToolbar.kt`

- [ ] `BackButtonType` (class), line 13
- [ ] `IvyToolbar` (fun), line 18

`com/ivy/legacy/legacy/ui/theme/components/ListItem.kt`

- [ ] `ListItem` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/components/OnboardingComponents.kt`

- [ ] `OnboardingButton` (fun), line 31

`com/ivy/legacy/legacy/ui/theme/components/ProgressBar.kt`

- [ ] `ProgressBar` (fun), line 19

`com/ivy/legacy/legacy/ui/theme/components/ReorderModal.kt`

- [ ] `BoxScope.ReorderModalSingleType` (fun), line 36
- [ ] `BoxScope.ReorderModal` (fun), line 78
- [ ] `Adapter<T>` (class), line 180

`com/ivy/legacy/legacy/ui/theme/components/WrapContentRow.kt`

- [ ] `WrapContentRow` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/modal/AddKeywordModal.kt`

- [ ] `BoxWithConstraintsScope.AddKeywordModal` (fun), line 29

`com/ivy/legacy/legacy/ui/theme/modal/BufferModal.kt`

- [ ] `BufferModalData` (class), line 17
- [ ] `BoxWithConstraintsScope.BufferModal` (fun), line 25

`com/ivy/legacy/legacy/ui/theme/modal/ChooseIconModal.kt`

- [ ] `ICON_PICKER_ICONS_PER_ROW` (val), line 49
- [ ] `BoxWithConstraintsScope.ChooseIconModal` (fun), line 52

`com/ivy/legacy/legacy/ui/theme/modal/ChoosePeriodModal.kt`

- [ ] `ChoosePeriodModalData` (class), line 66
- [ ] `BoxWithConstraintsScope.ChoosePeriodModal` (fun), line 73
- [ ] `MonthYear` (class), line 240

`com/ivy/legacy/legacy/ui/theme/modal/ChooseStartDateOfMonthModal.kt`

- [ ] `BoxWithConstraintsScope.ChooseStartDateOfMonthModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/CurrencyModal.kt`

- [ ] `BoxWithConstraintsScope.CurrencyModal` (fun), line 30

`com/ivy/legacy/legacy/ui/theme/modal/DeleteModal.kt`

- [ ] `BoxWithConstraintsScope.DeleteModal` (fun), line 34

`com/ivy/legacy/legacy/ui/theme/modal/IvyModal.kt`

- [ ] `DURATION_BACKGROUND_BLUR_ANIM` (val), line 64
- [ ] `DURATION_MODAL_ANIM` (val), line 67
- [ ] `BoxScope.IvyModal` (fun), line 70
- [ ] `ModalBackHandling` (fun), line 198
- [ ] `AddModalBackHandling` (fun), line 214
- [ ] `ModalActionsRow` (fun), line 259

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalComponents.kt`

- [ ] `ModalDynamicPrimaryAction` (fun), line 23
- [ ] `ModalSet` (fun), line 65
- [ ] `ModalCheck` (fun), line 81
- [ ] `ModalAddSave` (fun), line 98
- [ ] `ModalSave` (fun), line 118
- [ ] `ModalAdd` (fun), line 134
- [ ] `ModalNegativeButton` (fun), line 150
- [ ] `ModalPositiveButton` (fun), line 167
- [ ] `ModalDelete` (fun), line 186
- [ ] `ModalTitle` (fun), line 205
- [ ] `ModalSkip` (fun), line 220

`com/ivy/legacy/legacy/ui/theme/modal/IvyModalDomainComponents.kt`

- [ ] `ModalAmountSection` (fun), line 24

`com/ivy/legacy/legacy/ui/theme/modal/LoanModal.kt`

- [ ] `LoanModalData` (class), line 76
- [ ] `BoxWithConstraintsScope.LoanModal` (fun), line 88

`com/ivy/legacy/legacy/ui/theme/modal/LoanRecordModal.kt`

- [ ] `LoanRecordModalData` (class), line 65
- [ ] `BoxWithConstraintsScope.LoanRecordModal` (fun), line 78

`com/ivy/legacy/legacy/ui/theme/modal/NameModal.kt`

- [ ] `BoxWithConstraintsScope.NameModal` (fun), line 26

`com/ivy/legacy/legacy/ui/theme/modal/ProgressModal.kt`

- [ ] `BoxWithConstraintsScope.ProgressModal` (fun), line 21

`com/ivy/legacy/legacy/ui/theme/modal/RecurringRuleModal.kt`

- [ ] `RecurringRuleModalData` (class), line 65
- [ ] `BoxWithConstraintsScope.RecurringRuleModal` (fun), line 74

`com/ivy/legacy/legacy/ui/theme/modal/edit/AccountModal.kt`

- [ ] `AccountModalData` (class), line 53
- [ ] `BoxWithConstraintsScope.AccountModal` (fun), line 64

`com/ivy/legacy/legacy/ui/theme/modal/edit/AmountModal.kt`

- [ ] `BoxWithConstraintsScope.AmountModal` (fun), line 65

`com/ivy/legacy/legacy/ui/theme/modal/edit/CalculatorModal.kt`

- [ ] `BoxWithConstraintsScope.CalculatorModal` (fun), line 40

`com/ivy/legacy/legacy/ui/theme/modal/edit/CategoryModal.kt`

- [ ] `CategoryModalData` (class), line 59
- [ ] `BoxWithConstraintsScope.CategoryModal` (fun), line 66

`com/ivy/legacy/legacy/ui/theme/modal/edit/ChooseCategoryModal.kt`

- [ ] `BoxWithConstraintsScope.ChooseCategoryModal` (fun), line 58
- [ ] `AddNewButton` (fun), line 263
- [ ] `AddNewCategory` (class), line 284

`com/ivy/legacy/legacy/ui/theme/modal/edit/DescriptionModal.kt`

- [ ] `BoxWithConstraintsScope.DescriptionModal` (fun), line 42

`com/ivy/legacy/legacy/ui/theme/wallet/AmountCurrency.kt`

- [ ] `AmountCurrencyB2Row` (fun), line 22

`com/ivy/legacy/legacy/ui/theme/wallet/PeriodSelector.kt`

- [ ] `PeriodSelector` (fun), line 35

`com/ivy/legacy/ui/SearchInput.kt`

- [ ] `SearchInput` (fun), line 25

`com/ivy/legacy/ui/component/IncomeExpenseCards.kt`

- [ ] `IncomeExpensesCards` (fun), line 40

`com/ivy/legacy/ui/component/ItemStatisticToolbar.kt`

- [ ] `ItemStatisticToolbar` (fun), line 22

`com/ivy/legacy/ui/component/edit/PrimaryAttributeColumn.kt`

- [ ] `PrimaryAttributeColumn` (fun), line 31

`com/ivy/legacy/ui/component/edit/TransactionDateTime.kt`

- [ ] `TransactionDateTime` (fun), line 32

`com/ivy/legacy/ui/component/edit/core/Category.kt`

- [ ] `Category` (fun), line 20

`com/ivy/legacy/ui/component/edit/core/Description.kt`

- [ ] `Description` (fun), line 22

`com/ivy/legacy/ui/component/edit/core/DueDate.kt`

- [ ] `DueDate` (fun), line 30

`com/ivy/legacy/ui/component/edit/core/EditBottomSheet.kt`

- [ ] `SWIPE_UP_EXPANDED_THRESHOLD` (val), line 94
- [ ] `BoxWithConstraintsScope.EditBottomSheet` (fun), line 98

`com/ivy/legacy/ui/component/edit/core/Title.kt`

- [ ] `ColumnScope.Title` (fun), line 38

`com/ivy/legacy/ui/component/edit/core/Toolbar.kt`

- [ ] `Toolbar` (fun), line 32

`com/ivy/legacy/ui/component/transaction/HistoryDateDivider.kt`

- [ ] `HistoryDateDivider` (fun), line 30

`com/ivy/legacy/ui/component/transaction/TransactionCard.kt`

- [ ] `TransactionCard` (fun), line 95

`com/ivy/legacy/ui/component/transaction/TransactionSectionDivider.kt`

- [ ] `SectionDivider` (fun), line 35

`com/ivy/legacy/ui/component/transaction/Transactions.kt`

- [ ] `LazyListScope.transactions` (fun), line 40

`com/ivy/legacy/ui/component/transaction/TransactionsDividerLine.kt`

- [ ] `TransactionsDividerLine` (fun), line 12

`com/ivy/legacy/ui/component/transaction/Utils.kt`

- [ ] `category` (fun), line 9
- [ ] `account` (fun), line 19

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

- [ ] `IvyColor` (class), line 43
- [ ] `ColumnScope.IvyColorPicker` (fun), line 49

## Notes

- 2026-12-12: Started. Nothing changed yet; picking the first component.
- 2026-12-12: Phase 1 (old design system) done. The whole `temp/old-design` module is deleted (removed from `settings.gradle.kts` and every module's dependencies). Replacements, not deprecated: `IvyAppContent` (was `IvyUI`: theme, `Surface`, time locals, new `LocalScreenSize` that replaces `ivyContext().screenWidth/Height`), `AppThemeState` (was `IvyContext`/`AppIvyContext`, theme setting), `LocalTimeConverter`/`LocalTimeProvider`/`LocalTimeFormatter` moved to `com.ivy.ui`, and `ComposeExt.kt`, `KeyboardExt.kt`, `StatusBar.kt` (one copy of the modifier, density, insets, lerp, keyboard and status bar helpers that were duplicated between old-design and legacy), all in `shared/ui/core`; `onScreenStart`, `IvyWalletPreview` and `IvyWalletComponentPreview` are in `shared/ui/navigation`. Inlined: `SpacerVer`/`SpacerHor`/`SpacerWeight` → `Spacer`, `IvyText` → `Text`, `DividerW`, `ColumnRoot`, `IvyIconScaled` (a private `SettingsIcon` in Settings), `thenWhen`, `openUrl` → `uriHandler.openUri`. Unused ones deleted (`l2_components`, `Background`, `IvyPadding`/`padding`, `onEvent`). The Transactions screen status bar now follows the real theme (`IvyTheme.variant.isLight`) instead of `theme == LIGHT`, which was wrong under System. Re-recorded the Search `[Dark]` Paparazzi baseline: it was rendered light before (old preview bug), now dark.
- 2026-12-12: Phase 2 (legacy utils and simple components) done. Deleted legacy `ComposeExt.kt`, `UIExt.kt` and the deprecated parts of `IvyComposeApp.kt` (only `rootScreen()` is left). `IvySwitch` → Material3 `Switch`, `IvyDividerLine`/`IvyDividerLineRounded` → `HorizontalDivider` (same 2dp `surfaceVariant`), `IvyIcon` (61 calls) → `Icon` with the same default tint (`onBackground`); the old files are deleted.
- 2026-12-12: Not replaced yet, still `@Deprecated` and unticked (123 items): the larger legacy components and modals (buttons, text fields, `ItemIcon`, `IvyModal` and every modal on it, `EditBottomSheet`, `TransactionCard`, `ReorderModal`, `IvyColorPicker`, …) plus `BudgetModal` and `MainBottomBar`. These have no Material3 drop-in and replacing them changes how screens look, so they need a replacement chosen one at a time. (I removed their annotations for a short time without replacing them; the user asked me to put them back, and they are restored on the same declarations as before.)
- 2026-12-12: Verified: `assembleDebug`, all `testDebugUnitTest`, `verifyPaparazziDebug`. Not run: detekt, lint, compose stability script, a device check. `CLAUDE.md` no longer lists `temp/old-design`.
