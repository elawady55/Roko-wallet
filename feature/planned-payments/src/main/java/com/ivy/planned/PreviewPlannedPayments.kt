package com.ivy.planned

import com.ivy.base.model.TransactionType
import com.ivy.data.model.AccountId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.IntervalType
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.model.primitive.NotBlankTrimmedString
import java.time.Instant
import java.util.UUID

/** Builds a domain [PlannedPaymentRule] from plain values. For previews only. */
@Suppress("LongParameterList")
internal fun previewPlannedPaymentRule(
    accountId: UUID,
    title: String?,
    categoryId: UUID?,
    amount: Double,
    startDate: Instant?,
    oneTime: Boolean,
    intervalType: IntervalType?,
    intervalN: Int?,
    type: TransactionType,
): PlannedPaymentRule = PlannedPaymentRule(
    id = PlannedPaymentRuleId(UUID.randomUUID()),
    startDate = startDate,
    intervalN = intervalN,
    intervalType = intervalType,
    oneTime = oneTime,
    type = type,
    account = AccountId(accountId),
    amount = NonNegativeDouble.unsafe(amount),
    category = categoryId?.let(::CategoryId),
    title = title?.let(NotBlankTrimmedString::unsafe),
    description = null,
)
