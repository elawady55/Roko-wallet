package com.ivy.data.db

import com.ivy.base.model.LoanRecordType
import com.ivy.base.model.Theme
import com.ivy.base.model.TransactionType
import com.ivy.data.model.IntervalType
import com.ivy.data.model.LoanType
import com.ivy.domain.db.RoomTypeConverters
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

class RoomTypeConvertersTest {
    private val converters = RoomTypeConverters()

    @Test
    fun `dates are stored as UTC epoch millis and read back unchanged`() {
        // Given
        val dateTime = LocalDateTime.of(2024, 3, 10, 14, 30, 15)

        // When
        val stored = converters.saveDate(dateTime)

        // Then
        stored shouldBe 1_710_081_015_000L
        converters.parseDate(stored) shouldBe dateTime
        converters.saveDate(null) shouldBe null
        converters.parseDate(null) shouldBe null
    }

    @Test
    fun `instants and ids round-trip`() {
        // Given
        val instant = Instant.parse("2024-03-10T14:30:15.123Z")
        val id = UUID.randomUUID()

        // When / Then
        converters.parseInstant(converters.saveInstant(instant)) shouldBe instant
        converters.parseUUID(converters.saveUUID(id)) shouldBe id
    }

    @Test
    fun `enums are stored by name and old theme names still load`() {
        // Given / When / Then
        converters.parseTheme(converters.saveTheme(Theme.DARK)) shouldBe Theme.DARK
        converters.parseTheme("AMOLED_DARK") shouldBe Theme.DARK
        converters.parseTransactionType(converters.saveTransactionType(TransactionType.TRANSFER)) shouldBe
            TransactionType.TRANSFER
        converters.parseRecurringIntervalType(converters.saveRecurringIntervalType(IntervalType.WEEK)) shouldBe
            IntervalType.WEEK
        converters.parseLoanType(converters.saveLoanType(LoanType.LEND)) shouldBe LoanType.LEND
        converters.parseLoanRecordType(converters.saveLoanRecordType(LoanRecordType.DECREASE)) shouldBe
            LoanRecordType.DECREASE
    }
}
