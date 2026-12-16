package com.ivy.common

import androidx.compose.ui.platform.LocalLocale
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.data.model.IntervalType
import com.ivy.ui.period.forDisplay
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.selectEndTextFieldValue

private const val RepeatIntervalCharLimit = 5

/** Picks "every N <days|weeks|months|years>": a number field and a Material3 segmented button row. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntervalPickerRow(
    intervalN: Int,
    intervalType: IntervalType,
    onSetIntervalN: (Int) -> Unit,
    modifier: Modifier = Modifier,
    onSetIntervalType: (IntervalType) -> Unit,
) {
    Row(
        modifier = modifier.padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        var text by remember(intervalN) { mutableStateOf(selectEndTextFieldValue(intervalN.toString())) }
        OutlinedTextField(
            modifier = Modifier
                .width(80.dp)
                .testTag("base_number_input"),
            value = text,
            onValueChange = {
                val filtered = it.text.filter(Char::isDigit).take(RepeatIntervalCharLimit)
                if (filtered != text.text) {
                    filtered.toIntOrNull()?.let(onSetIntervalN)
                }
                text = it.copy(text = filtered)
            },
            isError = intervalN <= 0,
            singleLine = true,
            placeholder = { Text("0") },
            textStyle = androidx.compose.material3.LocalTextStyle.current.copy(textAlign = TextAlign.Center),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
        Spacer(Modifier.width(12.dp))
        val types = IntervalType.entries
        SingleChoiceSegmentedButtonRow(modifier = Modifier.weight(1f)) {
            types.forEachIndexed { index, type ->
                SegmentedButton(
                    modifier = Modifier.testTag("interval_type_${type.name}"),
                    selected = type == intervalType,
                    onClick = { onSetIntervalType(type) },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = types.size),
                    icon = {},
                ) {
                    Text(
                        text = type.forDisplay(intervalN)
                            .replaceFirstChar { it.titlecase(LocalLocale.current.platformLocale) },
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletComponentPreview {
        IntervalPickerRow(
            intervalN = 1,
            intervalType = IntervalType.WEEK,
            onSetIntervalN = {}
        ) {
        }
    }
}
