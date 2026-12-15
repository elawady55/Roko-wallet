package com.ivy.widget.balance

import android.appwidget.AppWidgetManager
import android.content.Context
import android.icu.text.DecimalFormat
import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.currentState
import androidx.glance.state.PreferencesGlanceStateDefinition
import com.ivy.base.model.TransactionType
import com.ivy.base.time.TimeConverter
import com.ivy.base.time.TimeProvider
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.SettingsRepository
import com.ivy.domain.AppStarter
import com.ivy.domain.action.wallet.CalcIncomeExpenseAct
import com.ivy.domain.action.wallet.CalcWalletBalanceAct
import com.ivy.domain.model.toCloseTimeRange
import com.ivy.ui.amount.shortenAmount
import com.ivy.ui.period.PeriodState
import com.ivy.widgets.WidgetBase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.math.abs

const val THOUSAND = 1000

object PrefsKey {
    const val APP_LOCKED = "appLocked"
    const val BALANCE = "balance_v2"
    const val CURRENCY = "currency"
    const val INCOME = "income_v2"
    const val EXPENSE = "expense_v2"
}

class WalletBalanceWidget(
    private val getAppStarter: () -> AppStarter,
) : GlanceAppWidget() {
    @Composable
    fun formatBalance(balance: Double): String {
        val formattedBalance = remember(balance) {
            if (abs(balance) < THOUSAND) {
                DecimalFormat("###,###.##").format(balance)
            } else {
                shortenAmount(balance)
            }
        }
        return formattedBalance
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = currentState<Preferences>()
            val appLocked = prefs[booleanPreferencesKey(PrefsKey.APP_LOCKED)] ?: false
            val balance = prefs[doublePreferencesKey(PrefsKey.BALANCE)] ?: 0.00
            val currency = prefs[stringPreferencesKey(PrefsKey.CURRENCY)] ?: "USD"
            val income = prefs[doublePreferencesKey(PrefsKey.INCOME)] ?: 0.00
            val expense = prefs[doublePreferencesKey(PrefsKey.EXPENSE)] ?: 0.00

            WalletBalanceWidgetContent(
                appLocked = appLocked,
                balance = formatBalance(balance),
                currency = currency,
                income = shortenAmount(income),
                expense = shortenAmount(expense),
                // Start the activity directly instead of from a callback, which
                // Android 15+ may block as a background activity launch.
                onIncomeClick = actionStartActivity(
                    getAppStarter().addTransactionStartIntent(TransactionType.INCOME)
                ),
                onExpenseClick = actionStartActivity(
                    getAppStarter().addTransactionStartIntent(TransactionType.EXPENSE)
                ),
                onTransferClick = actionStartActivity(
                    getAppStarter().addTransactionStartIntent(TransactionType.TRANSFER)
                ),
                onWidgetClick = actionStartActivity(getAppStarter().defaultStartIntent()),
            )
        }
    }
}

@Keep
@AndroidEntryPoint
class WalletBalanceWidgetReceiver : GlanceAppWidgetReceiver() {
    companion object {
        fun updateBroadcast(context: Context) {
            WidgetBase.updateBroadcast(context, WalletBalanceWidgetReceiver::class.java)
        }
    }

    override val glanceAppWidget: GlanceAppWidget = WalletBalanceWidget(
        getAppStarter = { appStarter }
    )
    private val coroutineScope = MainScope()

    @Inject
    lateinit var appStarter: AppStarter

    @Inject
    lateinit var walletBalanceAct: CalcWalletBalanceAct

    @Inject
    lateinit var settingsRepository: SettingsRepository

    @Inject
    lateinit var accountRepository: AccountRepository

    @Inject
    lateinit var calcIncomeExpenseAct: CalcIncomeExpenseAct

    @Inject
    lateinit var periodState: PeriodState

    @Inject
    lateinit var appPreferences: AppPreferences

    @Inject
    lateinit var timeProvider: TimeProvider

    @Inject
    lateinit var timeConverter: TimeConverter

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        updateData(context)
    }

    private fun updateData(context: Context) {
        coroutineScope.launch {
            val settings = settingsRepository.getSettings()
            val appLocked = withContext(Dispatchers.IO) {
                appPreferences.get(
                    AppPrefKeys.APP_LOCK_ENABLED,
                    false
                )
            }
            val currency = settings.baseCurrency.code
            val balance = walletBalanceAct(CalcWalletBalanceAct.Input(baseCurrency = currency))
            val accounts = accountRepository.findAll().toImmutableList()
            val period = periodState.selectedPeriod
            val incomeExpense = calcIncomeExpenseAct(
                CalcIncomeExpenseAct.Input(
                    baseCurrency = settings.baseCurrency.code,
                    accounts = accounts,
                    range = period.toRange(
                        startDateOfMonth = periodState.startDayOfMonth,
                        timeConverter = timeConverter,
                        timeProvider = timeProvider,

                    ).toCloseTimeRange()
                )
            )

            GlanceAppWidgetManager(context).getGlanceIds(WalletBalanceWidget::class.java)
                .forEach {
                    updateAppWidgetState(
                        context,
                        PreferencesGlanceStateDefinition,
                        it
                    ) { pref ->
                        pref.toMutablePreferences().apply {
                            this[booleanPreferencesKey(PrefsKey.APP_LOCKED)] = appLocked
                            this[doublePreferencesKey(PrefsKey.BALANCE)] =
                                balance.toDouble()
                            this[stringPreferencesKey(PrefsKey.CURRENCY)] = currency
                            this[doublePreferencesKey(PrefsKey.INCOME)] =
                                incomeExpense.income.toDouble()
                            this[doublePreferencesKey(PrefsKey.EXPENSE)] =
                                incomeExpense.expense.toDouble()
                        }
                    }
                    glanceAppWidget.update(context, it)
                }
        }
    }
}
