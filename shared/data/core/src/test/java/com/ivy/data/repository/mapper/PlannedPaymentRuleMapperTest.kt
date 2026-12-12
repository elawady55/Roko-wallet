package com.ivy.data.repository.mapper

import com.ivy.base.model.TransactionType
import com.ivy.data.db.entity.PlannedPaymentRuleEntity
import com.ivy.data.model.IntervalType
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.time.Instant
import java.util.UUID

class PlannedPaymentRuleMapperTest {
    private val mapper = PlannedPaymentRuleMapper()

    @Test
    fun `rule round trips between entity and domain`() {
        // when
        val domain = with(mapper) { ValidEntity.toDomain() }.shouldBeRight()
        val entity = with(mapper) { domain.toEntity() }

        // then
        entity shouldBe ValidEntity
    }

    @Test
    fun `a zero amount is valid`() {
        // when
        val res = with(mapper) { ValidEntity.copy(amount = 0.0).toDomain() }

        // then
        res.shouldBeRight().amount.value shouldBe 0.0
    }

    @Test
    fun `a negative amount or deleted rule is invalid`() {
        // when
        val negative = with(mapper) { ValidEntity.copy(amount = -1.0).toDomain() }
        val deleted = with(mapper) { ValidEntity.copy(isDeleted = true).toDomain() }

        // then
        negative.shouldBeLeft()
        deleted.shouldBeLeft()
    }

    @Test
    fun `blank title and description become null`() {
        // when
        val res = with(mapper) { ValidEntity.copy(title = " ", description = "").toDomain() }

        // then
        res.shouldBeRight().title shouldBe null
        res.shouldBeRight().description shouldBe null
    }

    companion object {
        val ValidEntity = PlannedPaymentRuleEntity(
            startDate = Instant.parse("2024-01-02T03:04:05Z"),
            intervalN = 1,
            intervalType = IntervalType.MONTH,
            oneTime = false,
            type = TransactionType.EXPENSE,
            accountId = UUID.fromString("2f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f"),
            amount = 25.0,
            categoryId = null,
            title = "Rent",
            description = "Flat",
            id = UUID.fromString("5f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f"),
        )
    }
}
