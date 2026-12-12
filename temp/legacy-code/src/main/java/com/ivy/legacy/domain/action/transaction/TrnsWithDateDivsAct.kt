package com.ivy.wallet.domain.action.transaction

import com.ivy.data.model.AccountId
import com.ivy.data.model.Transaction
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.TagRepository
import com.ivy.domain.model.HistoryItem
import com.ivy.legacy.domain.pure.transaction.transactionsWithDateDividers
import com.ivy.wallet.domain.action.exchange.ExchangeAct
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class TrnsWithDateDivsAct @Inject constructor(
    private val exchangeAct: ExchangeAct,
    private val tagRepository: TagRepository,
    private val accountRepository: AccountRepository,
) {
    suspend operator fun invoke(input: Input): List<HistoryItem> =
        withContext(Dispatchers.IO) {
            transactionsWithDateDividers(
                transactions = input.transactions,
                baseCurrencyCode = input.baseCurrency,
                getTags = { tagIds -> tagRepository.findByIds(tagIds) },
                getAccount = { accountRepository.findById(AccountId(it)) },
                exchange = exchangeAct.effect
            )
        }

    data class Input(
        val baseCurrency: String,
        val transactions: List<com.ivy.data.model.Transaction>
    )
}
