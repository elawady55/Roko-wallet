package com.ivy.common

import com.ivy.ui.testing.WikiPreview
import com.ivy.ui.testing.WikiPreviewTest
import com.ivy.ui.testing.wikiPreviews
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

/** Component wiki images for this module; see [WikiPreviewTest] and wiki/scripts/render-images.sh. */
@RunWith(Parameterized::class)
class WikiPreviewsTest(
    preview: WikiPreview,
    dark: Boolean,
    @Suppress("UnusedPrivateProperty") name: String,
) : WikiPreviewTest(preview, dark) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{2}")
        fun previews() = wikiPreviews(
            WikiPreview("AccountModal", "com.ivy.common.AccountModalKt", "Preview"),
            WikiPreview("AddOrEditTagModal", "com.ivy.common.AddOrEditTagModalKt", "AddOrEditTagModalPreview"),
            WikiPreview("AddTagButton", "com.ivy.common.AddTagButtonKt", "AddTagButtonPreview"),
            WikiPreview("AmountModal", "com.ivy.common.AmountModalKt", "Preview"),
            WikiPreview("AmountCurrency-common", "com.ivy.common.AmountModalKt", "AmountCurrencyPreview"),
            WikiPreview("AmountInput", "com.ivy.common.AmountModalKt", "AmountInputPreview"),
            WikiPreview("AmountKeyboard", "com.ivy.common.AmountModalKt", "AmountKeyboardPreview"),
            WikiPreview("CircleNumberButton", "com.ivy.common.AmountModalKt", "CircleNumberButtonPreview"),
            WikiPreview("KeypadCircleButton", "com.ivy.common.AmountModalKt", "KeypadCircleButtonPreview"),
            WikiPreview("BalanceRowMedium", "com.ivy.common.BalanceRowKt", "Preview_Medium"),
            WikiPreview("BalanceRowMini", "com.ivy.common.BalanceRowKt", "Preview_Mini"),
            WikiPreview("BalanceRow", "com.ivy.common.BalanceRowKt", "Preview_Default"),
            WikiPreview("CalculatorModal", "com.ivy.common.CalculatorModalKt", "Preview"),
            WikiPreview("CategoryModal", "com.ivy.common.CategoryModalKt", "PreviewCategoryModal"),
            WikiPreview("IconNameRow", "com.ivy.common.CategoryModalKt", "IconNameRowPreview"),
            WikiPreview("ChooseIconModal", "com.ivy.common.ChooseIconModalKt", "Preview"),
            WikiPreview("ChoosePeriodModal", "com.ivy.common.ChoosePeriodModalKt", "Preview_MonthSelected"),
            WikiPreview("CurrencyModal", "com.ivy.common.CurrencyModalKt", "CurrencyModalPreview"),
            WikiPreview("CurrencyPicker", "com.ivy.common.CurrencyPickerKt", "Preview"),
            WikiPreview("IncomeExpensesCards", "com.ivy.common.IncomeExpenseCardsKt", "IncomeExpensesCardsPreview"),
            WikiPreview("IntervalPickerRow", "com.ivy.common.IntervalPickerRowKt", "Preview"),
            WikiPreview("ItemStatisticToolbar", "com.ivy.common.ItemStatisticToolbarKt", "ItemStatisticToolbarPreview"),
            WikiPreview("IvyColorPicker", "com.ivy.common.IvyColorPickerKt", "IvyColorPickerPreview"),
            WikiPreview("ModalAmountSection", "com.ivy.common.IvyModalDomainComponentsKt", "ModalAmountSectionPreview"),
            WikiPreview("PeriodSelector", "com.ivy.common.PeriodSelectorKt", "Preview"),
            WikiPreview("ReorderButton", "com.ivy.common.ReorderModalKt", "ReorderButtonPreview"),
            WikiPreview("ShowTagModal", "com.ivy.common.ShowTagModalKt", "ShowTagModalPreview"),
            WikiPreview("Category", "com.ivy.transactioneditor.CategoryKt", "CategoryPreview"),
            WikiPreview(
                "ChangeTransactionTypeModal",
                "com.ivy.transactioneditor.ChangeTransactionTypeModalKt",
                "Preview",
            ),
            WikiPreview(
                "ChooseCategoryModal",
                "com.ivy.transactioneditor.ChooseCategoryModalKt",
                "PreviewChooseCategoryModal",
            ),
            WikiPreview("AddNewButton", "com.ivy.transactioneditor.ChooseCategoryModalKt", "AddNewButtonPreview"),
            WikiPreview("Description", "com.ivy.transactioneditor.DescriptionKt", "PreviewDescription_withText"),
            WikiPreview("DueDate", "com.ivy.transactioneditor.DueDateKt", "Preview_OneTime"),
            WikiPreview("EditBottomSheet", "com.ivy.transactioneditor.EditBottomSheetKt", "Preview"),
            WikiPreview("Title", "com.ivy.transactioneditor.TitleKt", "PreviewTitleWithSuggestions"),
            WikiPreview("Toolbar", "com.ivy.transactioneditor.ToolbarKt", "ToolbarPreview"),
            WikiPreview("TransactionDateTime", "com.ivy.transactioneditor.TransactionDateTimeKt", "Preview"),
            WikiPreview("HistoryDateDivider", "com.ivy.transactionlist.HistoryDateDividerKt", "Preview_Today"),
            WikiPreview("TransactionCard", "com.ivy.transactionlist.TransactionCardKt", "PreviewNormalExpense"),
            WikiPreview(
                "CategoryBadgeDisplay",
                "com.ivy.transactionlist.TransactionCardKt",
                "CategoryBadgeDisplayPreview",
            ),
            WikiPreview("TypeAmountCurrency", "com.ivy.transactionlist.TransactionCardKt", "TypeAmountCurrencyPreview"),
            WikiPreview(
                "SectionDivider",
                "com.ivy.transactionlist.TransactionSectionDividerKt",
                "Preview_Income_Expenses",
            ),
            WikiPreview("AmountCurrency-core", "com.ivy.ui.component.AmountCurrencyKt", "AmountCurrencyPreview"),
            WikiPreview(
                "AddPrimaryAttributeButton",
                "com.ivy.ui.component.AttributeCardsKt",
                "AddPrimaryAttributeButtonPreview",
            ),
            WikiPreview(
                "PrimaryAttributeColumn",
                "com.ivy.ui.component.AttributeCardsKt",
                "PrimaryAttributeColumnPreview",
            ),
            WikiPreview("BackActionsBar", "com.ivy.ui.component.BackActionsBarKt", "BackActionsBarPreview"),
            WikiPreview("BackButton", "com.ivy.ui.component.BackButtonKt", "BackButtonPreview"),
            WikiPreview("BottomFade", "com.ivy.ui.component.BottomFadeKt", "BottomFadePreview"),
            WikiPreview("IvyBottomSheet", "com.ivy.ui.component.BottomSheetKt", "IvyBottomSheetPreview"),
            WikiPreview(
                "ModalDynamicPrimaryAction",
                "com.ivy.ui.component.BottomSheetKt",
                "ModalDynamicPrimaryActionPreview",
            ),
            WikiPreview("ModalSet", "com.ivy.ui.component.BottomSheetKt", "ModalSetPreview"),
            WikiPreview("ModalCheck", "com.ivy.ui.component.BottomSheetKt", "ModalCheckPreview"),
            WikiPreview("ModalSave", "com.ivy.ui.component.BottomSheetKt", "ModalSavePreview"),
            WikiPreview("ModalAdd", "com.ivy.ui.component.BottomSheetKt", "ModalAddPreview"),
            WikiPreview("ModalNegativeButton", "com.ivy.ui.component.BottomSheetKt", "ModalNegativeButtonPreview"),
            WikiPreview("ModalPositiveButton", "com.ivy.ui.component.BottomSheetKt", "ModalPositiveButtonPreview"),
            WikiPreview("ModalDelete", "com.ivy.ui.component.BottomSheetKt", "ModalDeletePreview"),
            WikiPreview("ModalTitle", "com.ivy.ui.component.BottomSheetKt", "ModalTitlePreview"),
            WikiPreview("ModalSkip", "com.ivy.ui.component.BottomSheetKt", "ModalSkipPreview"),
            WikiPreview("PrimaryButton", "com.ivy.ui.component.ButtonsKt", "PrimaryButtonPreview"),
            WikiPreview("SecondaryButton", "com.ivy.ui.component.ButtonsKt", "SecondaryButtonPreview"),
            WikiPreview("CircleIconButton", "com.ivy.ui.component.ButtonsKt", "CircleIconButtonPreview"),
            WikiPreview("CheckboxWithText", "com.ivy.ui.component.ButtonsKt", "CheckboxWithTextPreview"),
            WikiPreview("SelectableChip", "com.ivy.ui.component.ButtonsKt", "SelectableChipPreview"),
            WikiPreview("DeleteDialog", "com.ivy.ui.component.DialogsKt", "DeleteDialogPreview"),
            WikiPreview(
                "DeleteConfirmationDialog",
                "com.ivy.ui.component.DialogsKt",
                "DeleteConfirmationDialogPreview",
            ),
            WikiPreview("ProgressDialog", "com.ivy.ui.component.DialogsKt", "ProgressDialogPreview"),
            WikiPreview("ItemIconM", "com.ivy.ui.component.ItemIconKt", "ItemIconMPreview"),
            WikiPreview("ItemIconS", "com.ivy.ui.component.ItemIconKt", "ItemIconSPreview"),
            WikiPreview("ItemIconMDefaultIcon", "com.ivy.ui.component.ItemIconKt", "ItemIconMDefaultIconPreview"),
            WikiPreview("ItemIconSDefaultIcon", "com.ivy.ui.component.ItemIconKt", "ItemIconSDefaultIconPreview"),
            WikiPreview("IvyFormSheet", "com.ivy.ui.component.IvyFormSheetKt", "IvyFormSheetPreview"),
            WikiPreview("IvyTopBar", "com.ivy.ui.component.IvyTopBarKt", "IvyTopBarPreview"),
            WikiPreview("SpendingMeter", "com.ivy.ui.component.SpendingMeterKt", "SpendingMeterPreview"),
            WikiPreview("IvyTextField", "com.ivy.ui.component.TextFieldsKt", "IvyTextFieldPreview"),
            WikiPreview("IvySearchField", "com.ivy.ui.component.TextFieldsKt", "IvySearchFieldPreview"),
            WikiPreview("TextInputSheet", "com.ivy.ui.component.TextInputSheetKt", "TextInputSheetPreview"),
            WikiPreview("DatePicker", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "DatePickerPreview"),
            WikiPreview("TimePicker", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "TimePickerPreview"),
            WikiPreview("ConfirmButton", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "ConfirmButtonPreview"),
        )
    }
}
