package com.ivy.data.repository.mapper

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import com.ivy.data.db.entity.BudgetEntity
import com.ivy.data.model.AccountId
import com.ivy.data.model.Budget
import com.ivy.data.model.BudgetId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import java.util.UUID
import javax.inject.Inject

class BudgetMapper @Inject constructor() {
    fun BudgetEntity.toDomain(): Either<String, Budget> = either {
        ensure(!isDeleted) { "Budget is deleted" }
        Budget(
            id = BudgetId(id),
            name = NotBlankTrimmedString.from(name).bind(),
            amount = PositiveDouble.from(amount).bind(),
            categoryIds = parseIds(categoryIdsSerialized).map(::CategoryId),
            accountIds = parseIds(accountIdsSerialized).map(::AccountId),
            orderNum = orderId,
        )
    }

    fun Budget.toEntity(): BudgetEntity = BudgetEntity(
        name = name.value,
        amount = amount.value,
        categoryIdsSerialized = serializeIds(categoryIds.map { it.value }),
        accountIdsSerialized = serializeIds(accountIds.map { it.value }),
        orderId = orderNum,
        id = id.value,
    )

    /** Unparsable ids are skipped, like the old model did, so a budget never disappears for this. */
    private fun parseIds(serialized: String?): List<UUID> =
        serialized.orEmpty()
            .split(",")
            .mapNotNull { raw -> raw.trim().takeIf { it.isNotEmpty() }?.let(::parseUuid) }

    private fun parseUuid(raw: String): UUID? = try {
        UUID.fromString(raw)
    } catch (_: IllegalArgumentException) {
        null
    }

    private fun serializeIds(ids: List<UUID>): String = ids.joinToString(separator = ",")
}
