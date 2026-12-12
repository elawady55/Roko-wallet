package com.ivy.wallet.domain.action.wallet

import arrow.core.toOption
import com.ivy.data.repository.AccountRepository
import com.ivy.wallet.domain.action.account.CalcAccBalanceAct
import com.ivy.wallet.domain.action.exchange.ExchangeAct
import com.ivy.wallet.domain.pure.data.ClosedTimeRange
import com.ivy.wallet.domain.pure.exchange.ExchangeData
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import javax.inject.Inject

class CalcWalletBalanceAct @Inject constructor(
    private val accountRepository: AccountRepository,
    private val calcAccBalanceAct: CalcAccBalanceAct,
    private val exchangeAct: ExchangeAct,
) {
    suspend operator fun invoke(input: Input): BigDecimal = withContext(Dispatchers.IO) {
        accountRepository.findAll().toImmutableList()
            .filter { input.withExcluded || it.includeInBalance }
            .map { account ->
                val accBalance = calcAccBalanceAct(
                    CalcAccBalanceAct.Input(
                        account = account,
                        range = input.range
                    )
                )
                exchangeAct(
                    ExchangeAct.Input(
                        data = ExchangeData(
                            baseCurrency = input.baseCurrency,
                            fromCurrency = accBalance.account.asset.code.toOption(),
                            toCurrency = input.balanceCurrency
                        ),
                        amount = accBalance.balance
                    )
                ).getOrNull() ?: BigDecimal.ZERO
            }
            .fold(BigDecimal.ZERO, BigDecimal::add)
    }

    @Suppress("DataClassDefaultValues")
    data class Input(
        val baseCurrency: String,
        val balanceCurrency: String = baseCurrency,
        val range: ClosedTimeRange? = null,
        val withExcluded: Boolean = false
    )
}
