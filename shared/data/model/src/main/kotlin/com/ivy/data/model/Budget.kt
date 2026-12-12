package com.ivy.data.model

import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.model.sync.Identifiable
import com.ivy.data.model.sync.UniqueId
import java.util.UUID

@JvmInline
value class BudgetId(override val value: UUID) : UniqueId

/**
 * A spending limit. Empty [categoryIds] means all categories,
 * empty [accountIds] means all accounts.
 */
data class Budget(
    override val id: BudgetId,
    val name: NotBlankTrimmedString,
    val amount: PositiveDouble,
    val categoryIds: List<CategoryId>,
    val accountIds: List<AccountId>,
    override val orderNum: Double,
) : Identifiable<BudgetId>, Reorderable
