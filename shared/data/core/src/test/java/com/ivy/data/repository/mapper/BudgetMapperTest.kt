package com.ivy.data.repository.mapper

import com.ivy.data.db.entity.BudgetEntity
import com.ivy.data.model.AccountId
import com.ivy.data.model.Budget
import com.ivy.data.model.BudgetId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.util.UUID

class BudgetMapperTest {
    private val mapper = BudgetMapper()

    @Test
    fun `maps a valid entity to domain`() {
        // given
        val entity = ValidEntity

        // when
        val res = with(mapper) { entity.toDomain() }

        // then
        res.shouldBeRight() shouldBe ValidBudget
    }

    @Test
    fun `skips ids that cannot be parsed`() {
        // given
        val entity = ValidEntity.copy(categoryIdsSerialized = "$CategoryUuid,not-a-uuid,")

        // when
        val res = with(mapper) { entity.toDomain() }

        // then
        res.shouldBeRight().categoryIds shouldBe listOf(CategoryId(CategoryUuid))
    }

    @Test
    fun `null ids mean all categories and accounts`() {
        // given
        val entity = ValidEntity.copy(categoryIdsSerialized = null, accountIdsSerialized = null)

        // when
        val res = with(mapper) { entity.toDomain() }

        // then
        res.shouldBeRight().categoryIds shouldBe emptyList()
        res.shouldBeRight().accountIds shouldBe emptyList()
    }

    @Test
    fun `a blank name or non-positive amount is invalid`() {
        // when
        val blankName = with(mapper) { ValidEntity.copy(name = " ").toDomain() }
        val zeroAmount = with(mapper) { ValidEntity.copy(amount = 0.0).toDomain() }
        val deleted = with(mapper) { ValidEntity.copy(isDeleted = true).toDomain() }

        // then
        blankName.shouldBeLeft()
        zeroAmount.shouldBeLeft()
        deleted.shouldBeLeft()
    }

    @Test
    fun `domain to entity round trips`() {
        // when
        val entity = with(mapper) { ValidBudget.toEntity() }

        // then
        entity shouldBe ValidEntity
    }

    companion object {
        private val BudgetUuid = UUID.fromString("8f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f")
        private val CategoryUuid = UUID.fromString("1f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f")
        private val AccountUuid = UUID.fromString("2f3c5b9e-1d2a-4c6b-9e7f-0a1b2c3d4e5f")

        val ValidEntity = BudgetEntity(
            name = "Groceries",
            amount = 500.0,
            categoryIdsSerialized = "$CategoryUuid",
            accountIdsSerialized = "$AccountUuid",
            orderId = 2.0,
            id = BudgetUuid,
        )

        val ValidBudget = Budget(
            id = BudgetId(BudgetUuid),
            name = NotBlankTrimmedString.unsafe("Groceries"),
            amount = PositiveDouble.unsafe(500.0),
            categoryIds = listOf(CategoryId(CategoryUuid)),
            accountIds = listOf(AccountId(AccountUuid)),
            orderNum = 2.0,
        )
    }
}
