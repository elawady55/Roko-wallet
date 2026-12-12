package com.ivy.wallet.domain.deprecated.logic.model

import com.ivy.data.model.AccountId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble

data class CreateBudgetData(
    val name: NotBlankTrimmedString,
    val amount: PositiveDouble,
    val categoryIds: List<CategoryId>,
    val accountIds: List<AccountId>,
)
