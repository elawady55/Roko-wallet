package com.ivy.domain.action.viewmodel.home

import com.ivy.base.time.TimeProvider
import com.ivy.data.model.Transaction
import com.ivy.domain.action.account.AccountByIdAct
import com.ivy.domain.action.exchange.ExchangeAct
import com.ivy.domain.action.transaction.DueTrnsAct
import com.ivy.domain.model.IncomeExpensePair
import com.ivy.domain.pure.data.ClosedTimeRange
import com.ivy.domain.pure.exchange.ExchangeTrnArgument
import com.ivy.domain.pure.exchange.exchangeInBaseCurrency
import com.ivy.domain.pure.transaction.expenses
import com.ivy.domain.pure.transaction.incomes
import com.ivy.domain.pure.transaction.sumTrns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject

class DueTrnsInfoAct @Inject constructor(
    private val dueTrnsAct: DueTrnsAct,
    private val accountByIdAct: AccountByIdAct,
    private val exchangeAct: ExchangeAct,
    private val timeProvider: TimeProvider
) {
    suspend operator fun invoke(input: Input): Output = withContext(Dispatchers.IO) {
        val dateNow = timeProvider.localDateNow()
        val dueTrns = dueTrnsAct(input.range).filter { input.dueFilter(it, dateNow) }
        // We have due transactions in different currencies
        val exchangeArg = ExchangeTrnArgument(
            baseCurrency = input.baseCurrency,
            exchange = exchangeAct.effect,
            getAccount = { accountByIdAct(it) }
        )
        Output(
            dueIncomeExpense = IncomeExpensePair(
                income = sumTrns(incomes(dueTrns), ::exchangeInBaseCurrency, exchangeArg),
                expense = sumTrns(expenses(dueTrns), ::exchangeInBaseCurrency, exchangeArg)
            ),
            dueTrns = dueTrns
        )
    }

    data class Input(
        val range: ClosedTimeRange,
        val baseCurrency: String,
        val dueFilter: (Transaction, LocalDate) -> Boolean
    )

    data class Output(
        val dueIncomeExpense: IncomeExpensePair,
        val dueTrns: List<Transaction>
    )
}
