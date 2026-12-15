package com.ivy.base.kotlinxserilzation

import io.kotest.matchers.shouldBe
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Test
import java.time.LocalDateTime

class KSerializerLocalDateTimeTest {
    @Serializable
    private data class Holder(
        @Serializable(with = KSerializerLocalDateTime::class)
        val dateTime: LocalDateTime,
    )

    @Test
    fun `local date-times are written as UTC epoch millis, like backups expect`() {
        // Given
        val holder = Holder(LocalDateTime.of(2024, 3, 10, 14, 30, 15))

        // When
        val json = Json.encodeToString(Holder.serializer(), holder)

        // Then
        json shouldBe """{"dateTime":1710081015000}"""
        Json.decodeFromString(Holder.serializer(), json) shouldBe holder
    }
}
