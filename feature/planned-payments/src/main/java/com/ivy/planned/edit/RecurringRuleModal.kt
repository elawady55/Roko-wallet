package com.ivy.planned.edit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.common.IntervalPickerRow
import com.ivy.data.model.IntervalType
import com.ivy.legacy.utils.closeDay
import com.ivy.legacy.utils.formatLocal
import com.ivy.legacy.utils.formatNicely
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.LocalSystemPickers
import com.ivy.ui.LocalTimeProvider
import com.ivy.ui.R
import com.ivy.ui.SystemPickers
import com.ivy.ui.component.IvyFormSheet
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/** Opens the recurring rule sheet with these starting values; a new [id] resets the draft. */
data class RecurringRuleModalData(
    val initialStartDate: LocalDateTime?,
    val initialIntervalN: Int?,
    val initialIntervalType: IntervalType?,
    val initialOneTime: Boolean = false,
    val id: UUID = UUID.randomUUID()
)

/**
 * Material3 sheet that sets when a planned payment happens: once on a date, or from a start
 * date every N days/weeks/months/years. Set passes the rule to [onRuleChanged].
 */
@Suppress("ParameterNaming")
@Composable
fun RecurringRuleModal(
    modal: RecurringRuleModalData?,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onRuleChanged: (LocalDateTime, oneTime: Boolean, Int?, IntervalType?) -> Unit,
) {
    val timeProvider = LocalTimeProvider.current
    var startDate by remember(modal) { mutableStateOf(modal?.initialStartDate ?: timeProvider.localNow()) }
    var oneTime by remember(modal) { mutableStateOf(modal?.initialOneTime ?: false) }
    var intervalN by remember(modal) { mutableStateOf(modal?.initialIntervalN ?: 1) }
    var intervalType by remember(modal) { mutableStateOf(modal?.initialIntervalType ?: IntervalType.MONTH) }

    IvyFormSheet(
        modifier = modifier,
        visible = modal != null,
        title = stringResource(R.string.plan_for),
        confirmText = stringResource(R.string.set),
        confirmEnabled = validate(oneTime, intervalN, intervalType),
        confirmTestTag = "recurringModalSet",
        dismiss = dismiss,
        onConfirm = {
            dismiss()
            onRuleChanged(startDate, oneTime, intervalN, intervalType)
        },
    ) {
        TimesSelector(oneTime = oneTime) { oneTime = it }
        Spacer(Modifier.height(24.dp))
        if (oneTime) {
            DateRow(dateTime = startDate) { startDate = it }
            Spacer(Modifier.height(24.dp))
        } else {
            SectionLabel(text = stringResource(R.string.starts_on))
            DateRow(dateTime = startDate) { startDate = it }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp))
            SectionLabel(text = stringResource(R.string.repeats_every_text))
            IntervalPickerRow(
                intervalN = intervalN,
                intervalType = intervalType,
                onSetIntervalN = { intervalN = it },
                onSetIntervalType = { intervalType = it },
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TimesSelector(
    oneTime: Boolean,
    onSetOneTime: (Boolean) -> Unit
) {
    SingleChoiceSegmentedButtonRow(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth()
    ) {
        SegmentedButton(
            selected = oneTime,
            onClick = { onSetOneTime(true) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
        ) {
            Text(stringResource(R.string.one_time))
        }
        SegmentedButton(
            selected = !oneTime,
            onClick = { onSetOneTime(false) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
        ) {
            Text(stringResource(R.string.multiple_times))
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        modifier = Modifier.padding(start = 24.dp, bottom = 12.dp),
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.ExtraBold,
    )
}

@Suppress("ParameterNaming")
@Composable
private fun DateRow(
    dateTime: LocalDateTime,
    onDatePicked: (LocalDateTime) -> Unit
) {
    val systemPickers = LocalSystemPickers.current
    val pick = { systemPickers.pickDate(dateTime.toLocalDate(), onDatePicked) }
    OutlinedCard(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth(),
        onClick = pick,
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val date = dateTime.toLocalDate()
            val timeProvider = LocalTimeProvider.current
            val closeDay = date.closeDay(timeProvider)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = closeDay ?: date.formatNicely(timeProvider = timeProvider, pattern = "EEEE, dd MMM"),
                    style = MaterialTheme.typography.titleLarge,
                )
                if (closeDay != null) {
                    Text(
                        text = date.formatLocal("EEEE, dd MMM"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline,
                    )
                }
            }
            FilledIconButton(
                modifier = Modifier.testTag("recurring_modal_pick_date"),
                onClick = pick,
            ) {
                Icon(painter = painterResource(R.drawable.ic_calendar), contentDescription = null)
            }
        }
    }
}

private fun SystemPickers.pickDate(
    initialDate: LocalDate,
    onDatePicked: (LocalDateTime) -> Unit
) {
    datePicker(initialDate = initialDate) {
        onDatePicked(it.atTime(12, 0))
    }
}

private fun validate(
    oneTime: Boolean,
    intervalN: Int?,
    intervalType: IntervalType?
): Boolean = oneTime || intervalN != null && intervalN > 0 && intervalType != null

@Preview
@Composable
private fun Preview_oneTime() {
    IvyWalletPreview {
        RecurringRuleModal(
            modal = RecurringRuleModalData(
                initialStartDate = null,
                initialIntervalN = null,
                initialIntervalType = null,
                initialOneTime = true
            ),
            dismiss = {},
            onRuleChanged = { _, _, _, _ -> }
        )
    }
}
