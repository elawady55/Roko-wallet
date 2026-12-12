package com.ivy.data.repository.mapper

import com.ivy.base.model.LoanRecordType
import com.ivy.data.db.entity.LoanEntity
import com.ivy.data.db.entity.LoanRecordEntity
import com.ivy.data.model.AccountId
import com.ivy.data.model.LoanType
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

class LoanMapperTest {
    private val mapper = LoanMapper()

    @Test
    fun `loan round trips between entity and domain`() {
        // when
        val domain = with(mapper) { ValidLoan.toDomain() }.shouldBeRight()
        val entity = with(mapper) { domain.toEntity() }

        // then
        domain.account shouldBe AccountId(AccountUuid)
        entity shouldBe ValidLoan
    }

    @Test
    fun `a blank loan note becomes no note`() {
        // when
        val res = with(mapper) { ValidLoan.copy(note = "  ").toDomain() }

        // then
        res.shouldBeRight().note shouldBe null
    }

    @Test
    fun `a loan with blank name or non-positive amount is invalid`() {
        // when
        val blankName = with(mapper) { ValidLoan.copy(name = "").toDomain() }
        val zeroAmount = with(mapper) { ValidLoan.copy(amount = 0.0).toDomain() }

        // then
        blankName.shouldBeLeft()
        zeroAmount.shouldBeLeft()
    }

    @Test
    fun `loan record round trips between entity and domain`() {
        // when
        val domain = with(mapper) { ValidRecord.toDomain() }.shouldBeRight()
        val entity = with(mapper) { domain.toEntity() }

        // then
        domain.type shouldBe LoanRecordType.INCREASE
        entity shouldBe ValidRecord
    }

    @Test
    fun `a deleted loan record is invalid`() {
        // when
        val res = with(mapper) { ValidRecord.copy(isDeleted = true).toDomain() }

        // then
        res.shouldBeLeft()
    }

    companion object {
        private val AccountUuid = UUID.fromString("2f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f")
        private val LoanUuid = UUID.fromString("3f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f")

        val ValidLoan = LoanEntity(
            name = "Car",
            amount = 1000.0,
            type = LoanType.BORROW,
            color = 42,
            icon = "car",
            orderNum = 1.0,
            accountId = AccountUuid,
            note = "Note",
            dateTime = LocalDateTime.of(2024, 1, 2, 3, 4),
            id = LoanUuid,
        )

        val ValidRecord = LoanRecordEntity(
            loanId = LoanUuid,
            amount = 100.0,
            note = null,
            dateTime = Instant.parse("2024-01-02T03:04:05Z"),
            interest = true,
            accountId = null,
            convertedAmount = 90.0,
            loanRecordType = LoanRecordType.INCREASE,
            id = UUID.fromString("4f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f"),
        )
    }
}
