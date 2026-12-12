package com.ivy.data.model

import com.ivy.base.model.TransactionType
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.sync.Identifiable
import com.ivy.data.model.sync.UniqueId
import java.time.Instant
import java.util.UUID

@JvmInline
value class PlannedPaymentRuleId(override val value: UUID) : UniqueId

/**
 * A rule that generates planned (due) transactions: one at [startDate] when [oneTime],
 * otherwise every [intervalN] [intervalType] from [startDate].
 */
data class PlannedPaymentRule(
    override val id: PlannedPaymentRuleId,
    val startDate: Instant?,
    val intervalN: Int?,
    val intervalType: IntervalType?,
    val oneTime: Boolean,
    val type: TransactionType,
    val account: AccountId,
    val amount: NonNegativeDouble,
    val category: CategoryId?,
    val title: NotBlankTrimmedString?,
    val description: NotBlankTrimmedString?,
) : Identifiable<PlannedPaymentRuleId>
