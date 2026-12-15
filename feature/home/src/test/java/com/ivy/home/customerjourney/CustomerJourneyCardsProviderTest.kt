package com.ivy.home.customerjourney

import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.data.model.primitive.NonNegativeLong
import com.ivy.data.repository.PlannedPaymentRuleRepository
import com.ivy.data.repository.TransactionRepository
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test

class CustomerJourneyCardsProviderTest {
    private val transactionRepository = mockk<TransactionRepository>()
    private val plannedPaymentRuleRepository = mockk<PlannedPaymentRuleRepository>()
    private val dismissed = mutableSetOf<String>()
    private val appPreferences = mockk<AppPreferences> {
        coEvery { get(any<androidx.datastore.preferences.core.Preferences.Key<Boolean>>(), false) } answers {
            firstArg<androidx.datastore.preferences.core.Preferences.Key<Boolean>>().name in dismissed
        }
        coEvery { set(any<androidx.datastore.preferences.core.Preferences.Key<Boolean>>(), true) } just runs
    }
    private val provider = CustomerJourneyCardsProvider(
        transactionRepository = transactionRepository,
        plannedPaymentRuleRepository = plannedPaymentRuleRepository,
        appPreferences = appPreferences,
        pollRepository = mockk(),
        timeProvider = mockk(),
    )

    private suspend fun cardsFor(trnCount: Long, plannedPayments: Long): List<String> {
        coEvery { transactionRepository.countHappenedTransactions() } returns NonNegativeLong.unsafe(trnCount)
        coEvery { plannedPaymentRuleRepository.count() } returns plannedPayments
        return provider.loadCards().map { it.id }
    }

    @Test
    fun `cards follow the number of transactions and planned payments`() = runTest {
        // Given / When / Then
        cardsFor(trnCount = 0, plannedPayments = 0) shouldBe listOf("adjust_balance")
        cardsFor(trnCount = 1, plannedPayments = 0) shouldBe listOf("add_planned_payment")
        cardsFor(trnCount = 3, plannedPayments = 1) shouldBe listOf("add_transaction_widget")
        cardsFor(trnCount = 7, plannedPayments = 0) shouldBe listOf(
            "add_planned_payment",
            "add_transaction_widget",
            "expenses_pie_chart",
        )
    }

    @Test
    fun `dismissed cards are hidden using the legacy dismissed key`() = runTest {
        // Given
        dismissed += "add_transaction_widget_cj_dismissed"

        // When
        val cards = cardsFor(trnCount = 7, plannedPayments = 1)

        // Then
        cards shouldBe listOf("expenses_pie_chart")
    }

    @Test
    fun `dismissing a card stores its key`() = runTest {
        // Given
        val card = CustomerJourneyCardsProvider.didYouKnow_expensesPieChart()

        // When
        provider.dismissCard(card)

        // Then
        coVerify { appPreferences.set(AppPrefKeys.customerJourneyCardDismissed("expenses_pie_chart"), true) }
    }
}
