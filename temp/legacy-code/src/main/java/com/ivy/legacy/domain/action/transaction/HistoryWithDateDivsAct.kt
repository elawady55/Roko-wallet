package com.ivy.wallet.domain.action.transaction

import com.ivy.base.legacy.TransactionHistoryItem
import com.ivy.wallet.domain.pure.data.ClosedTimeRange
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import javax.inject.Inject

class HistoryWithDateDivsAct @Inject constructor(
    private val historyTrnsAct: HistoryTrnsAct,
    private val trnsWithDateDivsAct: TrnsWithDateDivsAct
) {
    suspend operator fun invoke(input: Input): ImmutableList<TransactionHistoryItem> {
        val trns = historyTrnsAct(input.range)
        return trnsWithDateDivsAct(
            TrnsWithDateDivsAct.Input(baseCurrency = input.baseCurrency, transactions = trns)
        ).toImmutableList()
    }

    data class Input(
        val range: ClosedTimeRange,
        val baseCurrency: String
    )
}
