package com.ivy.domain.action.viewmodel.home

import com.ivy.base.time.INSTANT_MIN_SAFE
import com.ivy.domain.model.IncomeExpensePair
import com.ivy.domain.pure.data.ClosedTimeRange
import com.ivy.domain.pure.transaction.isOverdue
import java.time.Instant
import javax.inject.Inject

class OverdueAct @Inject constructor(
    private val dueTrnsInfoAct: DueTrnsInfoAct
) {
    suspend operator fun invoke(input: Input): Output {
        val info = dueTrnsInfoAct(
            DueTrnsInfoAct.Input(
                range = ClosedTimeRange(from = INSTANT_MIN_SAFE, to = input.toRange),
                baseCurrency = input.baseCurrency,
                dueFilter = ::isOverdue
            )
        )
        return Output(overdue = info.dueIncomeExpense, overdueTrns = info.dueTrns)
    }

    data class Input(
        val toRange: Instant,
        val baseCurrency: String
    )

    data class Output(
        val overdue: IncomeExpensePair,
        val overdueTrns: List<com.ivy.data.model.Transaction>
    )
}
