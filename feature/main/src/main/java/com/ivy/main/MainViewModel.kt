package com.ivy.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ivy.common.logic.AccountCreator
import com.ivy.data.repository.CurrencyRepository
import com.ivy.domain.usecase.exchange.SyncExchangeRatesUseCase
import com.ivy.ui.MainTab
import com.ivy.ui.MainTabState
import com.ivy.ui.model.CreateAccountData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val mainTabState: MainTabState,
    private val syncExchangeRatesUseCase: SyncExchangeRatesUseCase,
    private val accountCreator: AccountCreator,
    private val currencyRepository: CurrencyRepository,
) : ViewModel() {

    private val _currency = MutableLiveData<String>()
    val currency: LiveData<String> = _currency

    val mainTab: MainTab
        get() = mainTabState.mainTab

    fun start() {
        viewModelScope.launch {
            val baseCurrency = currencyRepository.getBaseCurrency()
            _currency.value = baseCurrency.code

            withContext(Dispatchers.IO) {
                // Sync exchange rates
                syncExchangeRatesUseCase.sync(baseCurrency)
            }
        }
    }

    fun selectTab(tab: MainTab) {
        mainTabState.selectMainTab(tab)
    }

    fun createAccount(data: CreateAccountData) {
        viewModelScope.launch {
            accountCreator.createAccount(data) {}
        }
    }
}
