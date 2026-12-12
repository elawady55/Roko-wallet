package com.ivy.wallet.domain.action.exchange

import arrow.core.Option
import com.ivy.data.db.dao.read.ExchangeRatesDao
import com.ivy.data.repository.mapper.ExchangeRateMapper
import com.ivy.wallet.domain.pure.exchange.ExchangeData
import com.ivy.wallet.domain.pure.exchange.ExchangeEffect
import com.ivy.wallet.domain.pure.exchange.exchange
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import javax.inject.Inject

class ExchangeAct @Inject constructor(
    private val exchangeRatesDao: ExchangeRatesDao,
    private val mapper: ExchangeRateMapper,
) {
    suspend operator fun invoke(input: Input): Option<BigDecimal> = withContext(Dispatchers.IO) {
        exchange(
            data = input.data,
            amount = input.amount,
            getExchangeRate = { baseCurrency, currency ->
                exchangeRatesDao.findByBaseCurrencyAndCurrency(baseCurrency, currency)
                    ?.let { with(mapper) { it.toDomain() }.getOrNull() }
            }
        )
    }

    /** This action as an [ExchangeEffect] for the pure exchange functions. */
    val effect: ExchangeEffect = { data, amount -> this(Input(data, amount)) }

    data class Input(
        val data: ExchangeData,
        val amount: BigDecimal
    )
}

fun actInput(
    data: ExchangeData,
    amount: BigDecimal
): ExchangeAct.Input = ExchangeAct.Input(
    data = data,
    amount = amount
)
