package com.ivy.ui.time.impl

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime

@Stable
interface DateTimePicker {
    @Composable
    fun Content()

    /** [minDate] and [maxDate], when set, limit which dates can be picked (inclusive). */
    fun pickDate(
        initialDate: Instant?,
        minDate: LocalDate? = null,
        maxDate: LocalDate? = null,
        onDatePick: (LocalDate) -> Unit
    )

    fun pickTime(
        initialTime: LocalTime?,
        onTimePick: (LocalTime) -> Unit
    )
}