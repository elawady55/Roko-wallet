package com.ivy.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.ivy.base.time.utcDateNow
import com.ivy.data.model.IntervalType
import com.ivy.design.system.IvyTheme
import com.ivy.legacy.data.model.FromToTimeRange
import com.ivy.legacy.data.model.LastNTimeRange
import com.ivy.legacy.data.model.Month
import com.ivy.legacy.data.model.Month.Companion.fromMonthValue
import com.ivy.legacy.data.model.Month.Companion.monthsList
import com.ivy.legacy.data.model.TimePeriod
import com.ivy.legacy.state.LocalPeriodState
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.LocalSystemPickers
import com.ivy.ui.LocalTimeConverter
import com.ivy.ui.LocalTimeFormatter
import com.ivy.ui.LocalTimeProvider
import com.ivy.ui.R
import com.ivy.ui.time.TimeFormatter
import java.time.LocalDateTime
import java.util.UUID
import java.util.concurrent.TimeUnit

/** Opens the period sheet; a new [id] resets the sheet's draft to [period]. */
data class ChoosePeriodModalData(
    val id: UUID = UUID.randomUUID(),
    val period: TimePeriod
)

/** A month of a given year, as shown in the period sheet. */
@Suppress("DataClassFunctions")
data class MonthYear(
    val month: Month,
    val year: Int
) {
    fun forDisplay(currentYear: Int): String =
        if (year != currentYear) "${month.name}, $year" else month.name
}

/**
 * Material3 sheet for choosing a period: a month, a custom range, the last N days/weeks/…,
 * or all time. Set stores it as the selected period and passes it to [onPeriodSelected].
 */
@Suppress("ParameterNaming")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChoosePeriodModal(
    modal: ChoosePeriodModalData?,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onPeriodSelected: (TimePeriod) -> Unit,
) {
    if (modal == null) return
    var period by remember(modal) { mutableStateOf(modal.period) }
    val periodState = LocalPeriodState.current
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = dismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier = Modifier
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            val currentYear = LocalTimeProvider.current.utcDateNow().year
            ChooseMonth(
                selectedMonthYear = period.month?.let { MonthYear(month = it, year = period.year ?: currentYear) }
            ) {
                period = TimePeriod(month = it.month, year = it.year)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp))
            FromToRange(timeRange = period.fromToRange) {
                period = TimePeriod(fromToRange = it)
            }
            Spacer(Modifier.height(24.dp))
            LastNPeriod(lastNTimeRange = period.lastNRange) {
                period = TimePeriod(lastNRange = it)
            }
            Spacer(Modifier.height(24.dp))
            AllTime(timeRange = period.fromToRange) {
                period = TimePeriod(fromToRange = it)
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = dismiss) {
                Text(stringResource(android.R.string.cancel))
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier.testTag("modal_set"),
                enabled = period.isValid(),
                onClick = {
                    periodState.updateSelectedPeriod(period)
                    dismiss()
                    onPeriodSelected(period)
                },
            ) {
                Text(stringResource(R.string.set))
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String, active: Boolean) {
    Text(
        modifier = Modifier.padding(horizontal = 24.dp),
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = if (active) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline,
    )
}

@Suppress("ParameterNaming")
@Composable
private fun ChooseMonth(
    selectedMonthYear: MonthYear?,
    modifier: Modifier = Modifier,
    onSelected: (MonthYear) -> Unit,
) {
    Column(modifier = modifier) {
        SectionTitle(text = stringResource(R.string.choose_month), active = selectedMonthYear != null)
        Spacer(Modifier.height(12.dp))

        val today = LocalTimeProvider.current.utcDateNow()
        val currentYear = today.year
        val months = remember(currentYear) {
            (currentYear - 1..currentYear + 1).flatMap { year -> monthsList().map { MonthYear(it, year) } }
        }
        val state = rememberLazyListState()
        LaunchedEffect(months) {
            val target = selectedMonthYear ?: MonthYear(fromMonthValue(today.monthValue), currentYear)
            val index = months.indexOf(target)
            if (index != -1) state.scrollToItem(index)
        }
        LazyRow(
            state = state,
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(items = months) { monthYear ->
                FilterChip(
                    selected = monthYear == selectedMonthYear,
                    onClick = { onSelected(monthYear) },
                    label = { Text(monthYear.forDisplay(currentYear = currentYear)) },
                )
            }
        }
    }
}

@Suppress("ParameterNaming")
@Composable
private fun ColumnScope.FromToRange(
    timeRange: FromToTimeRange?,
    onSelected: (FromToTimeRange?) -> Unit,
) {
    SectionTitle(text = stringResource(R.string.or_custom_range), active = timeRange != null)
    Spacer(Modifier.height(12.dp))
    val converter = LocalTimeConverter.current
    IntervalFromToDate(
        border = IntervalBorder.FROM,
        dateTime = with(converter) { timeRange?.from?.toLocalDateTime() },
        otherEndDateTime = with(converter) { timeRange?.to?.toLocalDateTime() }
    ) { from ->
        onSelected(
            if (from == null && timeRange?.to == null) {
                null
            } else {
                timeRange?.copy(from = with(converter) { from?.toUTC() })
                    ?: FromToTimeRange(from = with(converter) { from?.toUTC() }, to = null)
            }
        )
    }
    Spacer(Modifier.height(8.dp))
    IntervalFromToDate(
        border = IntervalBorder.TO,
        dateTime = with(converter) { timeRange?.to?.toLocalDateTime() },
        otherEndDateTime = with(converter) { timeRange?.from?.toLocalDateTime() },
    ) { to ->
        onSelected(
            if (timeRange?.from == null && to == null) {
                null
            } else {
                timeRange?.copy(to = with(converter) { to?.plusDays(1)?.minusNanos(1)?.toUTC() })
                    ?: FromToTimeRange(from = null, to = with(converter) { to?.toUTC() })
            }
        )
    }
}

@Suppress("ParameterNaming")
@Composable
private fun IntervalFromToDate(
    border: IntervalBorder,
    dateTime: LocalDateTime?,
    otherEndDateTime: LocalDateTime?,
    onSelected: (LocalDateTime?) -> Unit
) {
    val systemPickers = LocalSystemPickers.current
    OutlinedCard(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth(),
        onClick = {
            systemPickers.datePicker(
                minDate = if (border == IntervalBorder.TO) otherEndDateTime?.toLocalDate()?.plusDays(1) else null,
                maxDate = if (border == IntervalBorder.FROM) otherEndDateTime?.toLocalDate()?.minusDays(1) else null,
                initialDate = dateTime?.toLocalDate()
            ) {
                onSelected(it.atStartOfDay())
            }
        },
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Row(
            modifier = Modifier.padding(start = 24.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier.padding(vertical = 16.dp),
                text = if (border == IntervalBorder.FROM) {
                    stringResource(
                        R.string.from
                    )
                } else {
                    stringResource(R.string.to)
                },
                fontWeight = FontWeight.ExtraBold,
                color = if (dateTime != null) IvyTheme.extraColors.income else MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.width(16.dp))
            Text(
                modifier = Modifier.weight(1f),
                text = dateTime?.let {
                    with(LocalTimeFormatter.current) { it.format(TimeFormatter.Style.DateOnly(includeWeekDay = false)) }
                } ?: stringResource(R.string.add_date),
                fontWeight = FontWeight.Bold,
                color = if (dateTime != null) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.outline
                },
            )
            if (dateTime != null) {
                IconButton(onClick = { onSelected(null) }) {
                    Icon(painter = painterResource(R.drawable.ic_dismiss), contentDescription = "clear")
                }
            }
        }
    }
}

private enum class IntervalBorder {
    FROM, TO
}

@Suppress("ParameterNaming")
@Composable
private fun LastNPeriod(
    lastNTimeRange: LastNTimeRange?,
    modifier: Modifier = Modifier,
    onSelected: (LastNTimeRange) -> Unit,
) {
    Column(modifier = modifier) {
        SectionTitle(text = stringResource(R.string.or_in_the_last), active = lastNTimeRange != null)
        Spacer(Modifier.height(12.dp))
        IntervalPickerRow(
            intervalN = lastNTimeRange?.periodN ?: 0,
            intervalType = lastNTimeRange?.periodType ?: IntervalType.WEEK,
            onSetIntervalN = {
                onSelected(
                    lastNTimeRange?.copy(periodN = it) ?: LastNTimeRange(periodN = it, periodType = IntervalType.WEEK)
                )
            },
            onSetIntervalType = {
                onSelected(lastNTimeRange?.copy(periodType = it) ?: LastNTimeRange(periodN = 1, periodType = it))
            }
        )
    }
}

@Suppress("MagicNumber", "ParameterNaming")
@Composable
private fun AllTime(
    timeRange: FromToTimeRange?,
    modifier: Modifier = Modifier,
    onSelected: (FromToTimeRange?) -> Unit,
) {
    Column(modifier = modifier) {
        val timeProvider = LocalTimeProvider.current
        val active = timeRange != null && timeRange.from == null &&
            timeRange.to != null && timeRange.to!!.isAfter(timeProvider.utcNow())
        SectionTitle(text = stringResource(R.string.or_all_time), active = active)
        Spacer(Modifier.height(12.dp))
        FilterChip(
            modifier = Modifier.padding(horizontal = 24.dp),
            selected = active,
            onClick = {
                onSelected(
                    if (active) {
                        null
                    } else {
                        FromToTimeRange(
                            from = null,
                            to = timeProvider.utcNow().plusSeconds(TimeUnit.HOURS.toSeconds(24L))
                        )
                    }
                )
            },
            label = {
                Text(
                    if (active) stringResource(R.string.unselect_all_time) else stringResource(R.string.select_all_time)
                )
            },
        )
        Spacer(Modifier.height(16.dp))
    }
}

@Preview
@Composable
private fun Preview_MonthSelected() {
    IvyWalletPreview {
        ChoosePeriodModal(
            modal = ChoosePeriodModalData(period = TimePeriod(month = fromMonthValue(3))),
            dismiss = {}
        ) {
        }
    }
}

@Preview
@Composable
private fun Preview_LastN() {
    IvyWalletPreview {
        ChoosePeriodModal(
            modal = ChoosePeriodModalData(
                period = TimePeriod(lastNRange = LastNTimeRange(periodN = 1, periodType = IntervalType.WEEK))
            ),
            dismiss = {}
        ) {
        }
    }
}
