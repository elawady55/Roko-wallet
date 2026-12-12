package com.ivy.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R

private const val LastDay = 31

/** Material3 sheet for picking the day a month starts on (1–31); picking a day saves and closes it. */
@Suppress("ParameterNaming")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ChooseStartDateOfMonthModal(
    visible: Boolean,
    selectedStartDateOfMonth: Int,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onStartDateOfMonthSelected: (Int) -> Unit,
) {
    if (!visible) return
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = dismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = stringResource(R.string.choose_start_date_of_month),
            style = MaterialTheme.typography.titleLarge,
        )
        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            for (day in 1..LastDay) {
                DayButton(day = day, selected = day == selectedStartDateOfMonth) {
                    onStartDateOfMonthSelected(day)
                    dismiss()
                }
            }
        }
    }
}

@Composable
private fun DayButton(
    day: Int,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .size(48.dp)
            .testTag("start_day_$day"),
        selected = selected,
        onClick = onClick,
        shape = CircleShape,
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
        border = if (selected) null else BorderStroke(2.dp, MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = day.toString(), fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletPreview {
        ChooseStartDateOfMonthModal(
            visible = true,
            selectedStartDateOfMonth = 1,
            dismiss = {}
        ) {
        }
    }
}
