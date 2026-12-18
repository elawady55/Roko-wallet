package com.ivy.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.ui.R
import com.ivy.ui.thenIf

/**
 * State for the app's modal bottom sheets: fully expanded, without the half-open step.
 * In previews it starts expanded, because a preview never runs the sheet's slide-in animation
 * and would otherwise show nothing.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun rememberIvySheetState(): SheetState = if (LocalInspectionMode.current) {
    rememberBottomSheetState(
        initialValue = SheetValue.Expanded,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
    )
} else {
    rememberModalBottomSheetState(skipPartiallyExpanded = true)
}

/**
 * Material3 [ModalBottomSheet] shown while [visible]. The scrollable [content] sits above an
 * actions row with a close button, optional [secondaryActions] and the [primaryAction].
 * Back, a tap outside and swiping down all call [dismiss].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IvyBottomSheet(
    visible: Boolean,
    dismiss: () -> Unit,
    primaryAction: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    secondaryActions: (@Composable () -> Unit)? = null,
    scrollState: ScrollState? = rememberScrollState(),
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!visible) return
    val focusManager = LocalFocusManager.current
    val close = {
        focusManager.clearFocus()
        dismiss()
    }
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = close,
        sheetState = rememberIvySheetState(),
        containerColor = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .thenIf(scrollState != null) { verticalScroll(scrollState!!) },
            content = content,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .navigationBarsPadding()
                .padding(top = 8.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Spacer(Modifier.width(24.dp))
            CircleIconButton(
                modifier = Modifier.testTag("modal_close_button"),
                icon = R.drawable.ic_dismiss,
                contentDescription = "close",
                containerColor = MaterialTheme.colorScheme.background,
                borderColor = MaterialTheme.colorScheme.surfaceVariant,
                iconPadding = 6.dp,
                onClick = close,
            )
            secondaryActions?.invoke()
            Spacer(Modifier.weight(1f))
            primaryAction()
            Spacer(Modifier.width(24.dp))
        }
    }
}

/** Add when the item is new, Delete when it is unchanged, Save when it was edited. */
@Composable
fun ModalDynamicPrimaryAction(
    initialEmpty: Boolean,
    initialChanged: Boolean,
    onDelete: () -> Unit,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    testTagSave: String = "tag_save",
    testTagDelete: String = "tag_delete",
    onSave: () -> Unit,
) {
    when {
        initialEmpty -> ModalAdd(modifier = modifier, testTag = testTagSave) {
            onSave()
            dismiss()
        }
        !initialChanged -> ModalDelete(modifier = modifier, testTag = testTagDelete) {
            onDelete()
            dismiss()
        }
        else -> ModalSave(modifier = modifier.testTag(testTagSave)) {
            onSave()
            dismiss()
        }
    }
}

@Composable
fun ModalSet(
    modifier: Modifier = Modifier,
    label: String = stringResource(R.string.set),
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    ModalCheck(modifier = modifier, label = label, enabled = enabled, onClick = onClick)
}

@Composable
fun ModalCheck(
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    ModalPositiveButton(
        modifier = modifier,
        text = label,
        iconStart = R.drawable.ic_check,
        enabled = enabled,
        onClick = onClick
    )
}

/** Save when [item] exists, Add otherwise. */
@Composable
fun <T> ModalAddSave(
    item: T,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    if (item != null) {
        ModalSave(enabled = enabled, onClick = onClick)
    } else {
        ModalAdd(enabled = enabled, onClick = onClick)
    }
}

@Composable
fun ModalSave(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    ModalPositiveButton(
        modifier = modifier,
        text = stringResource(R.string.save),
        iconStart = R.drawable.ic_save,
        enabled = enabled,
        onClick = onClick
    )
}

@Composable
fun ModalAdd(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = "modal_add",
    onClick: () -> Unit,
) {
    ModalPositiveButton(
        modifier = modifier.testTag(testTag),
        text = stringResource(R.string.add),
        iconStart = R.drawable.ic_plus,
        enabled = enabled,
        onClick = onClick
    )
}

@Composable
fun ModalNegativeButton(
    text: String,
    @DrawableRes iconStart: Int,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    PrimaryButton(
        text = text,
        containerColor = IvyTheme.extraColors.expense,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = IvyTheme.extraColors.onExpense,
            fontWeight = FontWeight.Bold
        ),
        iconStart = iconStart,
        enabled = enabled,
        onClick = onClick,
    )
}

@Composable
fun ModalPositiveButton(
    text: String,
    @DrawableRes iconStart: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    PrimaryButton(
        modifier = modifier,
        text = text,
        containerColor = IvyTheme.extraColors.income,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = IvyTheme.extraColors.onIncome,
            fontWeight = FontWeight.Bold
        ),
        iconStart = iconStart,
        enabled = enabled,
        onClick = onClick,
    )
}

@Composable
fun ModalDelete(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = "modal_delete",
    onClick: () -> Unit,
) {
    CircleIconButton(
        modifier = modifier
            .size(40.dp)
            .testTag(testTag),
        icon = R.drawable.ic_delete,
        containerColor = IvyTheme.extraColors.expense,
        tint = Color.White,
        iconPadding = 0.dp,
        enabled = enabled,
        onClick = onClick,
    )
}

@Composable
fun ModalTitle(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier.padding(horizontal = 32.dp),
        text = text,
        style = MaterialTheme.typography.titleLarge.copy(
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.ExtraBold
        )
    )
}

@Composable
fun ModalSkip(
    text: String = stringResource(R.string.skip),
    onClick: () -> Unit,
) {
    SecondaryButton(
        text = text,
        containerColor = MaterialTheme.colorScheme.background,
        onClick = onClick,
    )
}

@Preview
@Composable
private fun IvyBottomSheetPreview() {
    ComponentPreview {
        IvyBottomSheet(visible = true, dismiss = {}, primaryAction = { ModalSave(onClick = {}) }) {
            ModalTitle(text = "Bottom sheet")
            Text(
                text = "Sheet content goes here.",
                modifier = Modifier.padding(horizontal = 32.dp, vertical = 16.dp),
            )
        }
    }
}

@Preview
@Composable
private fun ModalDynamicPrimaryActionPreview() {
    ComponentPreview {
        ModalDynamicPrimaryAction(initialEmpty = false, initialChanged = true, onDelete = {}, dismiss = {}, onSave = {})
    }
}

@Preview
@Composable
private fun ModalSetPreview() {
    ComponentPreview { ModalSet(onClick = {}) }
}

@Preview
@Composable
private fun ModalCheckPreview() {
    ComponentPreview { ModalCheck(label = "Done", onClick = {}) }
}

@Preview
@Composable
private fun ModalSavePreview() {
    ComponentPreview { ModalSave(onClick = {}) }
}

@Preview
@Composable
private fun ModalAddPreview() {
    ComponentPreview { ModalAdd(onClick = {}) }
}

@Preview
@Composable
private fun ModalNegativeButtonPreview() {
    ComponentPreview { ModalNegativeButton(text = "Cancel", iconStart = R.drawable.ic_delete, onClick = {}) }
}

@Preview
@Composable
private fun ModalPositiveButtonPreview() {
    ComponentPreview { ModalPositiveButton(text = "Save", iconStart = R.drawable.ic_save, onClick = {}) }
}

@Preview
@Composable
private fun ModalDeletePreview() {
    ComponentPreview { ModalDelete(onClick = {}) }
}

@Preview
@Composable
private fun ModalTitlePreview() {
    ComponentPreview { ModalTitle(text = "Modal title") }
}

@Preview
@Composable
private fun ModalSkipPreview() {
    ComponentPreview { ModalSkip(onClick = {}) }
}
