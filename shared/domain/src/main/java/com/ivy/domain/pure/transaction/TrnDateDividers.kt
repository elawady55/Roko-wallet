package com.ivy.domain.pure.transaction

import arrow.core.Option
import com.ivy.data.model.Account
import com.ivy.data.model.Tag
import com.ivy.data.model.TagId
import com.ivy.data.model.Transaction
import com.ivy.domain.model.HistoryItem
import com.ivy.domain.pure.exchange.ExchangeData
import com.ivy.domain.pure.exchange.ExchangeTrnArgument
import com.ivy.domain.pure.exchange.exchangeInBaseCurrency
import java.math.BigDecimal
import java.time.ZoneOffset
import java.util.UUID

suspend fun transactionsWithDateDividers(
    transactions: List<Transaction>,
    baseCurrencyCode: String,

    getAccount: suspend (accountId: UUID) -> Account?,

    exchange: suspend (ExchangeData, BigDecimal) -> Option<BigDecimal>,

    getTags: suspend (tagIds: List<TagId>) -> List<Tag> = { emptyList() },
): List<HistoryItem> {
    if (transactions.isEmpty()) return emptyList()
    return transactions
        .groupBy { it.time.atZone(java.time.ZoneId.systemDefault()).toLocalDate() }
        .filterKeys { it != null }
        .toSortedMap { date1, date2 ->
            if (date1 == null || date2 == null) return@toSortedMap 0 // this case shouldn't happen
            val epochSecond2 = date2.atStartOfDay().toEpochSecond(ZoneOffset.UTC)
            val epochSecond1 = date1.atStartOfDay().toEpochSecond(ZoneOffset.UTC)
            (epochSecond2 - epochSecond1).toInt()
        }
        .flatMap { (date, transactionsForDate) ->
            val arg = ExchangeTrnArgument(
                baseCurrency = baseCurrencyCode,
                getAccount = getAccount,
                exchange = exchange
            )

            val transactionItems = transactionsForDate.map {
                HistoryItem.TransactionItem(transaction = it, tags = getTags(it.tags))
            }
            listOf<HistoryItem>(
                HistoryItem.DateDivider(
                    date = date!!,
                    income = sumTrns(
                        incomes(transactionsForDate),
                        ::exchangeInBaseCurrency,
                        arg
                    ).toDouble(),
                    expenses = sumTrns(
                        expenses(transactionsForDate),
                        ::exchangeInBaseCurrency,
                        arg
                    ).toDouble()
                ),
            ).plus(transactionItems)
        }
}
