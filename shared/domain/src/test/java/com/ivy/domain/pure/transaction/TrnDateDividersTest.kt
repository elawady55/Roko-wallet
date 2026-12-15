package com.ivy.domain.pure.transaction

import arrow.core.Some
import com.ivy.domain.TestData
import com.ivy.domain.model.HistoryItem
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.ZoneId
import java.time.temporal.ChronoUnit

class TrnDateDividersTest {
    private val usd = TestData.account(currency = "USD")

    @Test
    fun `no transactions give no items`() = runTest {
        // Given / When
        val result = transactionsWithDateDividers(
            transactions = emptyList(),
            baseCurrencyCode = "USD",
            getAccount = { usd },
            exchange = { _, amount -> Some(amount) },
        )

        // Then
        result shouldBe emptyList()
    }

    @Test
    fun `transactions are grouped by day, newest day first, with daily totals`() = runTest {
        // Given
        val day1 = TestData.Now
        val day2 = TestData.Now.plus(1, ChronoUnit.DAYS)
        val trns = listOf(
            TestData.income(10.0, usd, time = day1),
            TestData.expense(3.0, usd, time = day1),
            TestData.expense(2.0, usd, time = day2),
        )

        // When
        val result = transactionsWithDateDividers(
            transactions = trns,
            baseCurrencyCode = "USD",
            getAccount = { usd },
            exchange = { _, amount -> Some(amount) },
        )

        // Then
        result shouldHaveSize 5
        val newest = result[0].shouldBeInstanceOf<HistoryItem.DateDivider>()
        newest.date shouldBe day2.atZone(ZoneId.systemDefault()).toLocalDate()
        newest.income shouldBe 0.0
        newest.expenses shouldBe 2.0
        result[1].shouldBeInstanceOf<HistoryItem.TransactionItem>()
        val older = result[2].shouldBeInstanceOf<HistoryItem.DateDivider>()
        older.income shouldBe 10.0
        older.expenses shouldBe 3.0
    }
}
