package com.ivy.domain.action.exchange

import arrow.core.Option
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.domain.pure.exchange.ExchangeData
import com.ivy.domain.pure.exchange.ExchangeEffect
import com.ivy.domain.pure.exchange.exchange
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import javax.inject.Inject

class ExchangeAct @Inject constructor(
    private val exchangeRatesRepository: ExchangeRatesRepository,
) {
    suspend operator fun invoke(input: Input): Option<BigDecimal> = withContext(Dispatchers.IO) {
        exchange(
            data = input.data,
            amount = input.amount,
            getExchangeRate = { baseCurrency, currency ->
                exchangeRatesRepository.findRate(baseCurrency, currency)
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
