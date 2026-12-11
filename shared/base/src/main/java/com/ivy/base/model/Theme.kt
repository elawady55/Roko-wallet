package com.ivy.base.model

import androidx.annotation.Keep
import androidx.compose.runtime.Immutable
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * The app's theme setting. [AUTO] follows the system.
 */
@Immutable
@Serializable(with = ThemeSerializer::class)
enum class Theme {
    LIGHT, DARK, AUTO;

    companion object {
        /**
         * Parses a stored theme name. Older versions also stored "AMOLED_DARK",
         * which is now [DARK]. Unknown names fall back to [AUTO].
         */
        fun fromName(name: String): Theme = when (name) {
            "AMOLED_DARK" -> DARK
            else -> entries.firstOrNull { it.name == name } ?: AUTO
        }
    }
}

@Keep
object ThemeSerializer : KSerializer<Theme> {
    override val descriptor = PrimitiveSerialDescriptor("Theme", PrimitiveKind.STRING)

    override fun deserialize(decoder: Decoder): Theme = Theme.fromName(decoder.decodeString())

    override fun serialize(encoder: Encoder, value: Theme) {
        encoder.encodeString(value.name)
    }
}
