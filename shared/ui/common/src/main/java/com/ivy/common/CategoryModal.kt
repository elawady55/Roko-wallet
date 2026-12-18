package com.ivy.common

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import arrow.core.raise.either
import com.ivy.data.model.Category
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.design.system.colors.ItemColors.Ivy
import com.ivy.design.system.colors.dynamicContrast
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import com.ivy.ui.component.ItemIconMDefaultIcon
import com.ivy.ui.component.IvyFormSheet
import com.ivy.ui.component.IvyTextField
import com.ivy.ui.hideKeyboard
import com.ivy.ui.model.CreateCategoryData
import com.ivy.ui.selectEndTextFieldValue
import java.util.UUID

data class CategoryModalData(
    val category: Category?,
    val id: UUID = UUID.randomUUID(),
    val autoFocusKeyboard: Boolean = true,
)

@Composable
fun CategoryModal(
    modal: CategoryModalData?,
    onCreateCategory: (CreateCategoryData) -> Unit,
    onEditCategory: (Category) -> Unit,
    modifier: Modifier = Modifier,
    dismiss: () -> Unit,
) {
    val initialCategory = modal?.category
    var nameTextFieldValue by remember(modal) {
        mutableStateOf(selectEndTextFieldValue(initialCategory?.name?.value))
    }
    var color by remember(modal) {
        mutableStateOf(initialCategory?.color?.let { Color(it.value) } ?: Ivy)
    }
    var icon by remember(modal) {
        mutableStateOf(initialCategory?.icon)
    }

    var chooseIconModalVisible by remember(modal) {
        mutableStateOf(false)
    }

    IvyFormSheet(
        modifier = modifier,
        visible = modal != null,
        title = if (modal?.category != null) {
            stringResource(
                R.string.edit_category
            )
        } else {
            stringResource(R.string.create_category)
        },
        confirmText = if (modal?.category != null) stringResource(R.string.save) else stringResource(R.string.add),
        confirmEnabled = !nameTextFieldValue.text.isNullOrBlank(),
        dismiss = dismiss,
        onConfirm = {
            if (initialCategory != null) {
                val updatedCategory = either {
                    initialCategory.copy(
                        name = NotBlankTrimmedString.from(nameTextFieldValue.text.trim()).bind(),
                        color = ColorInt(color.toArgb()),
                        icon = icon
                    )
                }.getOrNull()

                if (updatedCategory != null) {
                    onEditCategory(updatedCategory)
                }
            } else {
                onCreateCategory(
                    CreateCategoryData(
                        name = nameTextFieldValue.text.trim(),
                        color = color,
                        icon = icon?.id
                    )
                )
            }

            dismiss()
        },
    ) {
        IconNameRow(
            hint = stringResource(R.string.category_name),
            defaultIcon = R.drawable.ic_custom_category_m,
            color = color,
            icon = icon?.id,

            autoFocusKeyboard = modal?.autoFocusKeyboard ?: true,

            nameTextFieldValue = nameTextFieldValue,
            setNameTextFieldValue = { nameTextFieldValue = it },
            showChooseIconModal = {
                chooseIconModalVisible = true
            }
        )

        Spacer(Modifier.height(40.dp))

        IvyColorPicker(
            selectedColor = color,
            onColorSelected = { color = it }
        )

        Spacer(Modifier.height(48.dp))
    }

    ChooseIconModal(
        visible = chooseIconModalVisible,
        initialIcon = icon?.id ?: "category",
        color = color,
        dismiss = { chooseIconModalVisible = false }
    ) {
        icon = it?.let { iconId -> IconAsset.unsafe(iconId) }
    }
}

@Composable
fun IconNameRow(
    hint: String,
    @DrawableRes defaultIcon: Int,
    color: Color,
    icon: String?,

    autoFocusKeyboard: Boolean,

    nameTextFieldValue: TextFieldValue,
    setNameTextFieldValue: (TextFieldValue) -> Unit,

    modifier: Modifier = Modifier,
    showChooseIconModal: () -> Unit,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val nameFocus = remember { FocusRequester() }
        LaunchedEffect(Unit) {
            if (autoFocusKeyboard) nameFocus.requestFocus()
        }

        Spacer(Modifier.width(24.dp))

        Surface(
            modifier = Modifier.testTag("modal_item_icon"),
            onClick = showChooseIconModal,
            shape = CircleShape,
            color = color,
        ) {
            ItemIconMDefaultIcon(
                iconName = icon,
                tint = color.dynamicContrast(),
                defaultIcon = defaultIcon
            )
        }

        val view = LocalView.current
        IvyTextField(
            modifier = Modifier
                .padding(start = 28.dp, end = 36.dp)
                .focusRequester(nameFocus),
            value = nameTextFieldValue,
            hint = hint,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Done,
                keyboardType = KeyboardType.Text,
                autoCorrect = true
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    hideKeyboard(view)
                }
            ),
            textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold)
        ) { newValue ->
            setNameTextFieldValue(newValue)
        }
    }
}

@Preview
@Composable
private fun PreviewCategoryModal() {
    IvyWalletPreview {
        CategoryModal(
            modal = CategoryModalData(null),
            onCreateCategory = { },
            onEditCategory = { }
        ) {
        }
    }
}

@Preview
@Composable
private fun IconNameRowPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        IconNameRow(
            hint = "Account name",
            defaultIcon = R.drawable.ic_custom_account_m,
            color = Ivy,
            icon = null,
            autoFocusKeyboard = false,
            nameTextFieldValue = TextFieldValue("Cash"),
            setNameTextFieldValue = {},
            showChooseIconModal = {},
        )
    }
}
