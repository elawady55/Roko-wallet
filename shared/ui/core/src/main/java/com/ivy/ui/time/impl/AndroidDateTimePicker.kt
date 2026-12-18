package com.ivy.ui.time.impl

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.base.time.TimeConverter
import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.DeviceTimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import com.ivy.ui.component.ComponentPreview
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset
import javax.inject.Inject
import javax.inject.Singleton

@Stable
@Singleton
class AndroidDateTimePicker @Inject constructor(
    private val timeProvider: TimeProvider,
    private val timeConverter: TimeConverter,
) : DateTimePicker {
    private var datePickerViewState by mutableStateOf<DatePickerViewState?>(null)
    private var timePickerViewState by mutableStateOf<TimePickerViewState?>(null)

    @Composable
    override fun Content() {
        datePickerViewState?.let { DatePicker(it) }
        timePickerViewState?.let { TimePicker(it) }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun DatePicker(
        viewState: DatePickerViewState,
        modifier: Modifier = Modifier
    ) {
        val pickerState = rememberDatePickerState(
            // The Material3 picker works in UTC midnights; convert from/to the local date.
            initialSelectedDateMillis = viewState.initialDate?.let {
                with(timeConverter) { it.toLocalDate() }
                    .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
            },
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val date = Instant.ofEpochMilli(utcTimeMillis).atZone(ZoneOffset.UTC).toLocalDate()
                    return (viewState.minDate == null || !date.isBefore(viewState.minDate)) &&
                        (viewState.maxDate == null || !date.isAfter(viewState.maxDate))
                }

                override fun isSelectableYear(year: Int): Boolean =
                    (viewState.minDate == null || year >= viewState.minDate.year) &&
                        (viewState.maxDate == null || year <= viewState.maxDate.year)
            },
        )
        DatePickerDialog(
            modifier = modifier,
            onDismissRequest = { datePickerViewState = null },
            confirmButton = {
                ConfirmButton(onClick = {
                    datePickerViewState = null
                    pickerState.selectedDateMillis
                        ?.let { Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate() }
                        ?.let(viewState.onDatePicked)
                })
            },
            colors = DatePickerDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            )
        ) {
            DatePicker(
                state = pickerState,
                colors = DatePickerDefaults.colors(
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    selectedDayContainerColor = MaterialTheme.colorScheme.primary,
                    todayContentColor = MaterialTheme.colorScheme.onBackground,
                    todayDateBorderColor = MaterialTheme.colorScheme.onBackground,
                    dayContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun TimePicker(
        viewState: TimePickerViewState,
        modifier: Modifier = Modifier
    ) {
        val time = viewState.initialTime ?: timeProvider.localNow().toLocalTime()
        val pickerState = rememberTimePickerState(
            initialHour = time.hour,
            initialMinute = time.minute,
        )
        DatePickerDialog(
            modifier = modifier,
            onDismissRequest = { timePickerViewState = null },
            confirmButton = {
                ConfirmButton(
                    onClick = {
                        timePickerViewState = null
                        viewState.onTimePicked(
                            LocalTime.of(pickerState.hour, pickerState.minute)
                        )
                    }
                )
            },
            colors = DatePickerDefaults.colors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            )
        ) {
            Box(modifier = Modifier.align(Alignment.CenterHorizontally)) {
                TimePicker(
                    modifier = Modifier.padding(16.dp),
                    state = pickerState,
                    colors = TimePickerDefaults.colors(
                        selectorColor = MaterialTheme.colorScheme.primary,
                        timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }

    @Composable
    fun ConfirmButton(
        modifier: Modifier = Modifier,
        onClick: () -> Unit,
    ) {
        Button(
            modifier = modifier,
            onClick = onClick
        ) {
            Text(text = "Select")
        }
    }

    override fun pickDate(
        initialDate: Instant?,
        minDate: LocalDate?,
        maxDate: LocalDate?,
        onDatePick: (LocalDate) -> Unit
    ) {
        datePickerViewState = DatePickerViewState(
            initialDate = initialDate,
            minDate = minDate,
            maxDate = maxDate,
            onDatePicked = onDatePick
        )
    }

    override fun pickTime(initialTime: LocalTime?, onTimePick: (LocalTime) -> Unit) {
        timePickerViewState = TimePickerViewState(
            initialTime = initialTime,
            onTimePicked = onTimePick
        )
    }

    @Immutable
    data class DatePickerViewState(
        val initialDate: Instant?,
        val minDate: LocalDate?,
        val maxDate: LocalDate?,
        val onDatePicked: (LocalDate) -> Unit
    )

    @Immutable
    data class TimePickerViewState(
        val initialTime: LocalTime?,
        val onTimePicked: (LocalTime) -> Unit
    )
}

private val previewPicker = DeviceTimeProvider().let { AndroidDateTimePicker(it, StandardTimeConverter(it)) }
private val previewTime = LocalTime.parse("09:30")

@Preview
@Composable
private fun DatePickerPreview() {
    ComponentPreview {
        previewPicker.DatePicker(AndroidDateTimePicker.DatePickerViewState(null, null, null) {})
    }
}

@Preview
@Composable
private fun TimePickerPreview() {
    ComponentPreview {
        previewPicker.TimePicker(AndroidDateTimePicker.TimePickerViewState(previewTime) {})
    }
}

@Preview
@Composable
private fun ConfirmButtonPreview() {
    ComponentPreview { previewPicker.ConfirmButton(onClick = {}) }
}
