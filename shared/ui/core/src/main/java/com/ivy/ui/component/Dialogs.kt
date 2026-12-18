package com.ivy.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.ivy.design.system.IvyTheme
import com.ivy.ui.R

/**
 * Material3 confirmation dialog for a destructive action, shown while [visible].
 * [onDelete] runs when the user confirms; the caller decides when to hide the dialog.
 */
@Composable
fun DeleteDialog(
    title: String,
    description: String,
    visible: Boolean,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    buttonText: String = stringResource(R.string.delete),
    onDelete: () -> Unit,
) {
    if (!visible) return
    AlertDialog(
        modifier = modifier,
        onDismissRequest = dismiss,
        title = { Text(text = title) },
        text = { Text(text = description) },
        confirmButton = {
            TextButton(
                modifier = Modifier.testTag("modal_delete_confirm"),
                onClick = onDelete,
                colors = ButtonDefaults.textButtonColors(contentColor = IvyTheme.extraColors.expense),
            ) {
                Text(text = buttonText)
            }
        },
        dismissButton = {
            TextButton(onClick = dismiss) {
                Text(text = stringResource(android.R.string.cancel))
            }
        },
    )
}

/**
 * Like [DeleteDialog], but the user must type something (e.g. the account name) first.
 * [onInputChange] receives the typed text; [enableDeletionButton] decides whether it matches.
 */
@Composable
fun DeleteConfirmationDialog(
    title: String,
    description: String,
    visible: Boolean,
    enableDeletionButton: Boolean,
    onInputChange: (String) -> Unit,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    hint: String = stringResource(R.string.account_name),
    buttonText: String = stringResource(R.string.delete),
    onDelete: () -> Unit,
) {
    if (!visible) return
    var input by remember { mutableStateOf("") }
    AlertDialog(
        modifier = modifier,
        onDismissRequest = dismiss,
        title = { Text(text = title) },
        text = {
            Column {
                Text(text = description)
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("delete_confirmation_input"),
                    value = input,
                    onValueChange = {
                        input = it
                        onInputChange(it)
                    },
                    placeholder = { Text(text = hint) },
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDelete,
                enabled = enableDeletionButton,
                colors = ButtonDefaults.textButtonColors(contentColor = IvyTheme.extraColors.expense),
            ) {
                Text(text = buttonText)
            }
        },
        dismissButton = {
            TextButton(onClick = dismiss) {
                Text(text = stringResource(android.R.string.cancel))
            }
        },
    )
}

/** Material3 dialog with an indeterminate progress bar, for work the user has to wait for. */
@Composable
fun ProgressDialog(
    title: String,
    description: String,
    visible: Boolean,
    modifier: Modifier = Modifier,
    color: Color = IvyTheme.extraColors.warning,
    dismiss: () -> Unit = {},
) {
    if (!visible) return
    AlertDialog(
        modifier = modifier,
        onDismissRequest = dismiss,
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false),
        title = { Text(text = title) },
        text = {
            Column {
                Text(text = description)
                Spacer(Modifier.height(24.dp))
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = color,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            }
        },
        confirmButton = {},
    )
}

@Preview
@Composable
private fun DeleteDialogPreview() {
    ComponentPreview {
        DeleteDialog(
            title = "Confirm deletion",
            description = "Deleting this item can't be undone.",
            visible = true,
            dismiss = {},
            onDelete = {},
        )
    }
}

@Preview
@Composable
private fun DeleteConfirmationDialogPreview() {
    ComponentPreview {
        DeleteConfirmationDialog(
            title = "Delete account",
            description = "Type the account name to confirm.",
            visible = true,
            enableDeletionButton = false,
            onInputChange = {},
            dismiss = {},
            onDelete = {},
        )
    }
}

@Preview
@Composable
private fun ProgressDialogPreview() {
    ComponentPreview { ProgressDialog(title = "Importing", description = "Please wait…", visible = true) }
}
