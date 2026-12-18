package com.ivy.ui.component

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview

/**
 * Material3 [TextField] on a transparent background with an underline, for inline inputs
 * (names, titles, amounts, notes). Without [keyboardActions], Done hides the keyboard.
 */
@Suppress("ParameterNaming")
@Composable
fun IvyTextField(
    value: TextFieldValue,
    hint: String?,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    singleLine: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        autoCorrectEnabled = true,
        keyboardType = KeyboardType.Text,
        imeAction = ImeAction.Done,
        capitalization = KeyboardCapitalization.Sentences
    ),
    keyboardActions: KeyboardActions? = null,
    focusRequester: FocusRequester? = null,
    testTag: String = "base_input",
    onValueChanged: (TextFieldValue) -> Unit,
) {
    val keyboard = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val style = textStyle.copy(color = textColor)
    TextField(
        modifier = modifier
            .testTag(testTag)
            .then(if (focusRequester != null) Modifier.focusRequester(focusRequester) else Modifier),
        value = value,
        onValueChange = onValueChanged,
        textStyle = style,
        singleLine = singleLine,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions ?: KeyboardActions(
            onDone = {
                keyboard?.hide()
                focusManager.clearFocus()
            }
        ),
        placeholder = hint?.let {
            {
                Text(text = it, style = style.copy(color = MaterialTheme.colorScheme.outline))
            }
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            cursorColor = textColor,
        ),
    )
}

/** Material3 search input with a search icon and, when not empty, a clear button. */
@Suppress("ParameterNaming")
@Composable
fun IvySearchField(
    value: TextFieldValue,
    hint: String,
    modifier: Modifier = Modifier,
    focus: Boolean = true,
    showClearIcon: Boolean = true,
    onValueChanged: (TextFieldValue) -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    val keyboard = LocalSoftwareKeyboardController.current
    TextField(
        modifier = modifier
            .testTag("search_input")
            .focusRequester(focusRequester),
        value = value,
        onValueChange = onValueChanged,
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        placeholder = { Text(hint) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        trailingIcon = if (showClearIcon && value.text.isNotEmpty()) {
            {
                IconButton(onClick = { onValueChanged(TextFieldValue("", TextRange(0))) }) {
                    Icon(Icons.Default.Clear, contentDescription = "clear")
                }
            }
        } else {
            null
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { keyboard?.hide() }),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ),
    )
    if (focus) {
        LaunchedEffect(Unit) { focusRequester.requestFocus() }
    }
}

@Preview
@Composable
private fun IvyTextFieldPreview() {
    ComponentPreview { IvyTextField(value = TextFieldValue(""), hint = "Type here", onValueChanged = {}) }
}

@Preview
@Composable
private fun IvySearchFieldPreview() {
    ComponentPreview { IvySearchField(value = TextFieldValue(""), hint = "Search", focus = false, onValueChanged = {}) }
}
