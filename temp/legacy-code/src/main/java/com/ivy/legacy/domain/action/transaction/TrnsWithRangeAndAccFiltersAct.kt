package com.ivy.wallet.domain.action.transaction

import com.ivy.ui.period.FromToTimeRange

import com.ivy.data.model.Transaction
import com.ivy.data.model.Transfer
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.temp.migration.getAccountId
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject

class TrnsWithRangeAndAccFiltersAct @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(input: Input): List<Transaction> = withContext(Dispatchers.IO) {
        transactionRepository.findAllBetween(input.range.from(), input.range.to())
            .filter {
                input.accountIdFilterSet.contains(it.getAccountId()) ||
                    (it is Transfer && input.accountIdFilterSet.contains(it.toAccount.value))
            }
    }

    data class Input(
        val range: FromToTimeRange,
        val accountIdFilterSet: Set<UUID>
    )
}
