package com.ivy.wallet.domain.action.viewmodel.account

import arrow.core.toOption
import com.ivy.wallet.domain.action.account.CalcAccBalanceAct
import com.ivy.wallet.domain.action.account.CalcAccIncomeExpenseAct
import com.ivy.wallet.domain.action.exchange.ExchangeAct
import com.ivy.wallet.domain.pure.data.ClosedTimeRange
import com.ivy.wallet.domain.pure.exchange.ExchangeData
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AccountDataAct @Inject constructor(
    private val exchangeAct: ExchangeAct,
    private val calcAccBalanceAct: CalcAccBalanceAct,
    private val calcAccIncomeExpenseAct: CalcAccIncomeExpenseAct
) {
    suspend operator fun invoke(
        input: Input
    ): ImmutableList<com.ivy.legacy.data.model.AccountData> = withContext(Dispatchers.IO) {
        input.accounts.map { acc ->
            val balance = calcAccBalanceAct(CalcAccBalanceAct.Input(account = acc)).balance
            val balanceBaseCurrency = if (acc.asset.code != input.baseCurrency) {
                exchangeAct(
                    ExchangeAct.Input(
                        data = ExchangeData(
                            baseCurrency = input.baseCurrency,
                            fromCurrency = acc.asset.code.toOption()
                        ),
                        amount = balance
                    )
                ).getOrNull()
            } else {
                null
            }
            val incomeExpensePair = calcAccIncomeExpenseAct(
                CalcAccIncomeExpenseAct.Input(
                    account = acc,
                    range = input.range,
                    includeTransfersInCalc = input.includeTransfersInCalc
                )
            ).incomeExpensePair
            com.ivy.legacy.data.model.AccountData(
                account = acc,
                balance = balance.toDouble(),
                balanceBaseCurrency = balanceBaseCurrency?.toDouble(),
                monthlyIncome = incomeExpensePair.income.toDouble(),
                monthlyExpenses = incomeExpensePair.expense.toDouble(),
            )
        }.toImmutableList()
    }

    data class Input(
        val accounts: ImmutableList<com.ivy.data.model.Account>,
        val baseCurrency: String,
        val range: ClosedTimeRange,
        val includeTransfersInCalc: Boolean = false
    )
}
