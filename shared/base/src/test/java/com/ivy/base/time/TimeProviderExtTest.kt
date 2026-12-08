package com.ivy.base.time

import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime

class TimeProviderExtTest {
    private val timeProvider = mockk<TimeProvider> {
        every { utcNow() } returns Instant.parse("2025-01-01T00:30:00Z")
    }

    @Test
    fun `UTC date and time come from the provider`() {
        timeProvider.utcDateTimeNow() shouldBe LocalDateTime.of(2025, 1, 1, 0, 30)
    }

    @Test
    fun `UTC date comes from the provider`() {
        timeProvider.utcDateNow() shouldBe LocalDate.of(2025, 1, 1)
    }
}
