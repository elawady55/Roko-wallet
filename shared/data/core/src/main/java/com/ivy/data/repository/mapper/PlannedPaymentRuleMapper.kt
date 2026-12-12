package com.ivy.data.repository.mapper

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import com.ivy.data.db.entity.PlannedPaymentRuleEntity
import com.ivy.data.model.AccountId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.model.primitive.NotBlankTrimmedString
import javax.inject.Inject

class PlannedPaymentRuleMapper @Inject constructor() {
    fun PlannedPaymentRuleEntity.toDomain(): Either<String, PlannedPaymentRule> = either {
        ensure(!isDeleted) { "Planned payment rule is deleted" }
        PlannedPaymentRule(
            id = PlannedPaymentRuleId(id),
            startDate = startDate,
            intervalN = intervalN,
            intervalType = intervalType,
            oneTime = oneTime,
            type = type,
            account = AccountId(accountId),
            amount = NonNegativeDouble.from(amount).bind(),
            category = categoryId?.let(::CategoryId),
            title = title?.let(NotBlankTrimmedString::from)?.getOrNull(),
            description = description?.let(NotBlankTrimmedString::from)?.getOrNull(),
        )
    }

    fun PlannedPaymentRule.toEntity(): PlannedPaymentRuleEntity = PlannedPaymentRuleEntity(
        startDate = startDate,
        intervalN = intervalN,
        intervalType = intervalType,
        oneTime = oneTime,
        type = type,
        accountId = account.value,
        amount = amount.value,
        categoryId = category?.value,
        title = title?.value,
        description = description?.value,
        id = id.value,
    )
}
