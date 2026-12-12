package com.ivy.domain.model

import androidx.compose.runtime.Immutable
import com.ivy.data.model.Tag
import com.ivy.data.model.Transaction
import java.time.LocalDate

/** One row of a transaction history list: a transaction or the date header above a day's transactions. */
@Immutable
sealed interface HistoryItem {
    @Immutable
    data class TransactionItem(
        val transaction: Transaction,
        val tags: List<Tag>,
    ) : HistoryItem

    /** [income] and [expenses] are the day's totals in the base currency. */
    @Immutable
    data class DateDivider(
        val date: LocalDate,
        val income: Double,
        val expenses: Double,
    ) : HistoryItem
}
