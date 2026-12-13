package com.ivy.data.backup

import androidx.annotation.Keep
import com.ivy.base.model.Theme
import com.ivy.data.datastore.StoredSettings
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Settings as written in backup files. Same JSON fields as the old Room `settings` rows, minus their `id`. */
@Keep
@Serializable
data class BackupSettings(
    @SerialName("theme")
    val theme: Theme,
    @SerialName("currency")
    val currency: String,
    @SerialName("bufferAmount")
    val bufferAmount: Double,
    @SerialName("name")
    val name: String,
)

fun BackupSettings.toStored(): StoredSettings = StoredSettings(
    theme = theme,
    currency = currency,
    bufferAmount = bufferAmount,
    name = name,
)

fun StoredSettings.toBackup(): BackupSettings = BackupSettings(
    theme = theme,
    currency = currency,
    bufferAmount = bufferAmount,
    name = name,
)
