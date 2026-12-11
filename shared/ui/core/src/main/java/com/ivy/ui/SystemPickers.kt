package com.ivy.ui

import android.net.Uri
import androidx.compose.runtime.staticCompositionLocalOf
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

/**
 * System pickers that need an Activity: the date picker and the document create/open pickers.
 * `RootActivity` installs the implementations when it starts.
 */
@Singleton
class SystemPickers @Inject constructor() {
    private var showDatePicker: (
        minDate: LocalDate?,
        maxDate: LocalDate?,
        initialDate: LocalDate?,
        onDatePicked: (LocalDate) -> Unit
    ) -> Unit = { _, _, _, _ -> }
    private var createFile: (fileName: String, onCreated: (Uri) -> Unit) -> Unit = { _, _ -> }
    private var openFile: (onOpened: (Uri) -> Unit) -> Unit = {}

    fun installDatePicker(
        datePicker: (LocalDate?, LocalDate?, LocalDate?, (LocalDate) -> Unit) -> Unit
    ) {
        showDatePicker = datePicker
    }

    fun installFilePickers(
        createFile: (String, (Uri) -> Unit) -> Unit,
        openFile: ((Uri) -> Unit) -> Unit,
    ) {
        this.createFile = createFile
        this.openFile = openFile
    }

    fun datePicker(
        minDate: LocalDate? = null,
        maxDate: LocalDate? = null,
        initialDate: LocalDate?,
        onDatePicked: (LocalDate) -> Unit
    ) {
        showDatePicker(minDate, maxDate, initialDate, onDatePicked)
    }

    fun createNewFile(fileName: String, onCreated: (Uri) -> Unit) {
        createFile(fileName, onCreated)
    }

    fun openFile(onOpened: (Uri) -> Unit) {
        openFile.invoke(onOpened)
    }
}

val LocalSystemPickers = staticCompositionLocalOf { SystemPickers() }
