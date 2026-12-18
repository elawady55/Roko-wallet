package com.ivy.common

import com.ivy.ui.testing.WikiPreview
import com.ivy.ui.testing.WikiPreviewTest
import com.ivy.ui.testing.wikiPreviews
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

/** Component wiki images for shared/ui/core and shared/ui/common; see [WikiPreviewTest]. */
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
            WikiPreview("AddNewButton", "com.ivy.transactioneditor.ChooseCategoryModalKt", "AddNewButtonPreview"),
            WikiPreview(
                "AddPrimaryAttributeButton",
                "com.ivy.ui.component.AttributeCardsKt",
                "AddPrimaryAttributeButtonPreview",
            ),
            WikiPreview("AddTagButton", "com.ivy.common.AddTagButtonKt", "AddTagButtonPreview"),
            WikiPreview("AmountCurrency-common", "com.ivy.common.AmountModalKt", "AmountCurrencyPreview"),
            WikiPreview("AmountCurrency-core", "com.ivy.ui.component.AmountCurrencyKt", "AmountCurrencyPreview"),
            WikiPreview("BackActionsBar", "com.ivy.ui.component.BackActionsBarKt", "BackActionsBarPreview"),
            WikiPreview("BackButton", "com.ivy.ui.component.BackButtonKt", "BackButtonPreview"),
            WikiPreview("BalanceRow", "com.ivy.common.BalanceRowKt", "Preview_Default"),
            WikiPreview("BalanceRowMedium", "com.ivy.common.BalanceRowKt", "Preview_Medium"),
            WikiPreview("BalanceRowMini", "com.ivy.common.BalanceRowKt", "Preview_Mini"),
            WikiPreview("BottomFade", "com.ivy.ui.component.BottomFadeKt", "BottomFadePreview"),
            WikiPreview("Category", "com.ivy.transactioneditor.CategoryKt", "CategoryPreview"),
            WikiPreview(
                "CategoryBadgeDisplay",
                "com.ivy.transactionlist.TransactionCardKt",
                "CategoryBadgeDisplayPreview",
            ),
            WikiPreview("CheckboxWithText", "com.ivy.ui.component.ButtonsKt", "CheckboxWithTextPreview"),
            WikiPreview("CircleIconButton", "com.ivy.ui.component.ButtonsKt", "CircleIconButtonPreview"),
            WikiPreview("CircleNumberButton", "com.ivy.common.AmountModalKt", "CircleNumberButtonPreview"),
            WikiPreview("ConfirmButton", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "ConfirmButtonPreview"),
            WikiPreview("CurrencyPicker", "com.ivy.common.CurrencyPickerKt", "Preview"),
            WikiPreview("DatePicker", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "DatePickerPreview"),
            WikiPreview(
                "DeleteConfirmationDialog",
                "com.ivy.ui.component.DialogsKt",
                "DeleteConfirmationDialogPreview",
            ),
            WikiPreview("DeleteDialog", "com.ivy.ui.component.DialogsKt", "DeleteDialogPreview"),
            WikiPreview("Description", "com.ivy.transactioneditor.DescriptionKt", "PreviewDescription_withText"),
            WikiPreview("DueDate", "com.ivy.transactioneditor.DueDateKt", "Preview_OneTime"),
            WikiPreview("EditBottomSheet", "com.ivy.transactioneditor.EditBottomSheetKt", "Preview"),
            WikiPreview("HistoryDateDivider", "com.ivy.transactionlist.HistoryDateDividerKt", "Preview_Today"),
            WikiPreview("IconNameRow", "com.ivy.common.CategoryModalKt", "IconNameRowPreview"),
            WikiPreview("IncomeExpensesCards", "com.ivy.common.IncomeExpenseCardsKt", "IncomeExpensesCardsPreview"),
            WikiPreview("IntervalPickerRow", "com.ivy.common.IntervalPickerRowKt", "Preview"),
            WikiPreview("ItemIconM", "com.ivy.ui.component.ItemIconKt", "ItemIconMPreview"),
            WikiPreview("ItemIconMDefaultIcon", "com.ivy.ui.component.ItemIconKt", "ItemIconMDefaultIconPreview"),
            WikiPreview("ItemIconS", "com.ivy.ui.component.ItemIconKt", "ItemIconSPreview"),
            WikiPreview("ItemIconSDefaultIcon", "com.ivy.ui.component.ItemIconKt", "ItemIconSDefaultIconPreview"),
            WikiPreview("ItemStatisticToolbar", "com.ivy.common.ItemStatisticToolbarKt", "ItemStatisticToolbarPreview"),
            WikiPreview("IvyColorPicker", "com.ivy.common.IvyColorPickerKt", "IvyColorPickerPreview"),
            WikiPreview("IvySearchField", "com.ivy.ui.component.TextFieldsKt", "IvySearchFieldPreview"),
            WikiPreview("IvyTextField", "com.ivy.ui.component.TextFieldsKt", "IvyTextFieldPreview"),
            WikiPreview("IvyTopBar", "com.ivy.ui.component.IvyTopBarKt", "IvyTopBarPreview"),
            WikiPreview("KeypadCircleButton", "com.ivy.common.AmountModalKt", "KeypadCircleButtonPreview"),
            WikiPreview("ModalAdd", "com.ivy.ui.component.BottomSheetKt", "ModalAddPreview"),
            WikiPreview("ModalAmountSection", "com.ivy.common.IvyModalDomainComponentsKt", "ModalAmountSectionPreview"),
            WikiPreview("ModalCheck", "com.ivy.ui.component.BottomSheetKt", "ModalCheckPreview"),
            WikiPreview("ModalDelete", "com.ivy.ui.component.BottomSheetKt", "ModalDeletePreview"),
            WikiPreview(
                "ModalDynamicPrimaryAction",
                "com.ivy.ui.component.BottomSheetKt",
                "ModalDynamicPrimaryActionPreview",
            ),
            WikiPreview("ModalNegativeButton", "com.ivy.ui.component.BottomSheetKt", "ModalNegativeButtonPreview"),
            WikiPreview("ModalPositiveButton", "com.ivy.ui.component.BottomSheetKt", "ModalPositiveButtonPreview"),
            WikiPreview("ModalSave", "com.ivy.ui.component.BottomSheetKt", "ModalSavePreview"),
            WikiPreview("ModalSet", "com.ivy.ui.component.BottomSheetKt", "ModalSetPreview"),
            WikiPreview("ModalSkip", "com.ivy.ui.component.BottomSheetKt", "ModalSkipPreview"),
            WikiPreview("ModalTitle", "com.ivy.ui.component.BottomSheetKt", "ModalTitlePreview"),
            WikiPreview("PeriodSelector", "com.ivy.common.PeriodSelectorKt", "Preview"),
            WikiPreview(
                "PrimaryAttributeColumn",
                "com.ivy.ui.component.AttributeCardsKt",
                "PrimaryAttributeColumnPreview",
            ),
            WikiPreview("PrimaryButton", "com.ivy.ui.component.ButtonsKt", "PrimaryButtonPreview"),
            WikiPreview("ProgressDialog", "com.ivy.ui.component.DialogsKt", "ProgressDialogPreview"),
            WikiPreview("ReorderButton", "com.ivy.common.ReorderModalKt", "ReorderButtonPreview"),
            WikiPreview("SecondaryButton", "com.ivy.ui.component.ButtonsKt", "SecondaryButtonPreview"),
            WikiPreview(
                "SectionDivider",
                "com.ivy.transactionlist.TransactionSectionDividerKt",
                "Preview_Income_Expenses",
            ),
            WikiPreview("SelectableChip", "com.ivy.ui.component.ButtonsKt", "SelectableChipPreview"),
            WikiPreview("SpendingMeter", "com.ivy.ui.component.SpendingMeterKt", "SpendingMeterPreview"),
            WikiPreview("TimePicker", "com.ivy.ui.time.impl.AndroidDateTimePickerKt", "TimePickerPreview"),
            WikiPreview("Title", "com.ivy.transactioneditor.TitleKt", "PreviewTitleWithSuggestions"),
            WikiPreview("Toolbar", "com.ivy.transactioneditor.ToolbarKt", "ToolbarPreview"),
            WikiPreview("TransactionCard", "com.ivy.transactionlist.TransactionCardKt", "PreviewNormalExpense"),
            WikiPreview("TransactionDateTime", "com.ivy.transactioneditor.TransactionDateTimeKt", "Preview"),
            WikiPreview("TypeAmountCurrency", "com.ivy.transactionlist.TransactionCardKt", "TypeAmountCurrencyPreview"),
        )
    }
}
