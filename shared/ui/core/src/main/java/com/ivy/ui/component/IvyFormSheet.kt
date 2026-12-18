package com.ivy.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/**
 * Material3 bottom sheet for a form, shown while [visible]: a [title], scrollable [content], and a
 * row with optional [extraActions] on the left, Cancel and the [confirmText] button on the right.
 * [onConfirm] runs on confirm; the caller closes the sheet (usually by calling [dismiss]).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Suppress("LongParameterList")
@Composable
fun IvyFormSheet(
    visible: Boolean,
    title: String?,
    confirmText: String,
    onConfirm: () -> Unit,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    confirmEnabled: Boolean = true,
    confirmTestTag: String = "modal_save",
    extraActions: @Composable RowScope.() -> Unit = {},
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
    ) {
        if (title != null) {
            Text(
                modifier = Modifier.padding(horizontal = 24.dp),
                text = title,
                style = MaterialTheme.typography.titleLarge,
            )
            Spacer(Modifier.height(16.dp))
        }
        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState()),
            content = content,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            extraActions()
            Spacer(Modifier.weight(1f))
            TextButton(onClick = close) {
                Text(stringResource(android.R.string.cancel))
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier.testTag(confirmTestTag),
                enabled = confirmEnabled,
                onClick = onConfirm,
            ) {
                Text(confirmText)
            }
        }
    }
}

@Preview
@Composable
private fun IvyFormSheetPreview() {
    ComponentPreview {
        IvyFormSheet(visible = true, title = "Form sheet", confirmText = "Save", onConfirm = {}, dismiss = {}) {
            Text("Form fields go here.", modifier = Modifier.padding(vertical = 16.dp))
        }
    }
}
