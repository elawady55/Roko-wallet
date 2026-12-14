package com.ivy.domain.model

import androidx.compose.runtime.Immutable
import java.math.BigDecimal

/** Total income and expenses over some set of transactions. */
@Immutable
data class IncomeExpensePair(
    val income: BigDecimal,
    val expense: BigDecimal
) {
    companion object {
        fun zero(): IncomeExpensePair = IncomeExpensePair(BigDecimal.ZERO, BigDecimal.ZERO)
    }
}
