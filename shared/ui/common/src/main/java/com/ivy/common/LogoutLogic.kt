package com.ivy.common

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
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
import com.ivy.navigation.MainScreen
import com.ivy.navigation.Navigation
import com.ivy.navigation.OnboardingScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LogoutLogic @Inject constructor(
    private val navigation: Navigation,
    private val dataObserver: DataObserver,
    private val dataStore: DataStore<Preferences>,
    private val accountRepository: AccountRepository,
    private val transactionRepository: TransactionRepository,
    private val categoryRepository: CategoryRepository,
    private val tagRepository: TagRepository,
    private val settingsStore: SettingsStore,
    private val plannedPaymentRuleRepository: PlannedPaymentRuleRepository,
    private val budgetRepository: BudgetRepository,
    private val loanRepository: LoanRepository,
    private val exchangeRatesRepository: ExchangeRatesRepository
) {
    suspend fun logout() {
        withContext(Dispatchers.IO) {
            deleteAllData()
            dataStore.edit {
                it.clear()
            }
        }

        dataObserver.post(DataWriteEvent.AllDataChange)
        navigation.resetBackStack()
        navigation.navigateTo(OnboardingScreen)
    }

    private suspend fun deleteAllData() {
        accountRepository.deleteAll()
        transactionRepository.deleteAll()
        categoryRepository.deleteAll()
        tagRepository.deleteAll()
        settingsStore.clear()
        plannedPaymentRuleRepository.deleteAll()
        budgetRepository.deleteAll()
        loanRepository.deleteAll()
        exchangeRatesRepository.deleteAll()
    }

    suspend fun cloudLogout() {
        navigation.navigateTo(MainScreen)
    }
}
