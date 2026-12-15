package com.ivy.common

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import com.ivy.data.DataObserver
import com.ivy.data.DataWriteEvent
import com.ivy.data.datastore.SettingsStore
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.BudgetRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.data.repository.LoanRepository
import com.ivy.data.repository.PlannedPaymentRuleRepository
import com.ivy.data.repository.TagRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.navigation.Navigation
import com.ivy.navigation.OnboardingScreen
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class LogoutLogicTest {
    private val navigation = mockk<Navigation>(relaxed = true)
    private val dataObserver = mockk<DataObserver>(relaxed = true)
    private val dataStore = mockk<DataStore<Preferences>> {
        coEvery { updateData(any()) } returns emptyPreferences()
    }
    private val accountRepository = mockk<AccountRepository>(relaxed = true)
    private val transactionRepository = mockk<TransactionRepository>(relaxed = true)
    private val categoryRepository = mockk<CategoryRepository>(relaxed = true)
    private val tagRepository = mockk<TagRepository>(relaxed = true)
    private val settingsStore = mockk<SettingsStore>(relaxed = true)
    private val plannedPaymentRuleRepository = mockk<PlannedPaymentRuleRepository>(relaxed = true)
    private val budgetRepository = mockk<BudgetRepository>(relaxed = true)
    private val loanRepository = mockk<LoanRepository>(relaxed = true)
    private val exchangeRatesRepository = mockk<ExchangeRatesRepository>(relaxed = true)

    @Test
    fun `logout deletes all data, clears preferences and returns to onboarding`() = runTest {
        // Given
        val logic = LogoutLogic(
            navigation = navigation,
            dataObserver = dataObserver,
            dataStore = dataStore,
            accountRepository = accountRepository,
            transactionRepository = transactionRepository,
            categoryRepository = categoryRepository,
            tagRepository = tagRepository,
            settingsStore = settingsStore,
            plannedPaymentRuleRepository = plannedPaymentRuleRepository,
            budgetRepository = budgetRepository,
            loanRepository = loanRepository,
            exchangeRatesRepository = exchangeRatesRepository,
        )

        // When
        logic.logout()

        // Then
        coVerify {
            accountRepository.deleteAll()
            transactionRepository.deleteAll()
            categoryRepository.deleteAll()
            tagRepository.deleteAll()
            settingsStore.clear()
            plannedPaymentRuleRepository.deleteAll()
            budgetRepository.deleteAll()
            loanRepository.deleteAll()
            exchangeRatesRepository.deleteAll()
            dataStore.updateData(any())
        }
        coVerify { dataObserver.post(DataWriteEvent.AllDataChange) }
        coVerifyOrder {
            navigation.resetBackStack()
            navigation.navigateTo(OnboardingScreen)
        }
    }
}
