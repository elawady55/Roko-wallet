package com.ivy.home.customerjourney

import com.ivy.base.model.TransactionType
import com.ivy.base.time.TimeProvider
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.data.repository.PlannedPaymentRuleRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.GreenLight
import com.ivy.design.system.colors.ItemColors.Ivy
import com.ivy.design.system.colors.ItemColors.Orange
import com.ivy.design.system.colors.ItemColors.Red
import com.ivy.legacy.data.model.MainTab
import com.ivy.navigation.EditPlannedScreen
import com.ivy.navigation.PieChartStatisticScreen
import com.ivy.poll.data.PollRepository
import com.ivy.ui.R
import com.ivy.widget.transaction.AddTransactionWidgetCompact
import javax.inject.Inject

class CustomerJourneyCardsProvider @Inject constructor(
    private val transactionRepository: TransactionRepository,
    private val plannedPaymentRuleRepository: PlannedPaymentRuleRepository,
    private val appPreferences: AppPreferences,
    private val pollRepository: PollRepository,
    private val timeProvider: TimeProvider,
) {

    suspend fun loadCards(): List<CustomerJourneyCardModel> {
        val trnCount = transactionRepository.countHappenedTransactions().value
        val plannedPaymentsCount = plannedPaymentRuleRepository.count()
        val deps = CustomerJourneyDeps(
            pollRepository = pollRepository,
            timeProvider = timeProvider,
        )

        return ACTIVE_CARDS
            .filter {
                it.condition(
                    trnCount,
                    plannedPaymentsCount,
                    deps
                ) && !isCardDismissed(it)
            }
    }

    private suspend fun isCardDismissed(cardData: CustomerJourneyCardModel): Boolean {
        return appPreferences.get(AppPrefKeys.customerJourneyCardDismissed(cardData.id), false)
    }

    suspend fun dismissCard(cardData: CustomerJourneyCardModel) {
        appPreferences.set(AppPrefKeys.customerJourneyCardDismissed(cardData.id), true)
    }

    companion object {
        val ACTIVE_CARDS = listOf(
            adjustBalanceCard(),
            addPlannedPaymentCard(),
            didYouKnow_pinAddTransactionWidgetCard(),
            didYouKnow_expensesPieChart(),
        )

        fun adjustBalanceCard() = CustomerJourneyCardModel(
            id = "adjust_balance",
            condition = { trnCount, _, _ ->
                trnCount == 0L
            },
            title = R.string.adjust_initial_balance,
            description = R.string.adjust_initial_balance_description,
            cta = R.string.to_accounts,
            ctaIcon = R.drawable.ic_custom_account_s,
            background = Gradient.solid(Ivy),
            hasDismiss = false,
            onAction = { _, mainTabState, _ ->
                mainTabState.selectMainTab(MainTab.ACCOUNTS)
            }
        )

        fun addPlannedPaymentCard() = CustomerJourneyCardModel(
            id = "add_planned_payment",
            condition = { trnCount, plannedPaymentCount, _ ->
                trnCount >= 1 && plannedPaymentCount == 0L
            },
            title = R.string.create_first_planned_payment,
            description = R.string.create_first_planned_payment_description,
            cta = R.string.add_planned_payment,
            ctaIcon = R.drawable.ic_planned_payments,
            background = Gradient.solid(Orange),
            hasDismiss = true,
            onAction = { navigation, _, _ ->
                navigation.navigateTo(
                    EditPlannedScreen(
                        type = TransactionType.EXPENSE,
                        plannedPaymentRuleId = null
                    )
                )
            }
        )

        fun didYouKnow_pinAddTransactionWidgetCard() = CustomerJourneyCardModel(
            id = "add_transaction_widget",
            condition = { trnCount, _, _ ->
                trnCount >= 3
            },
            title = R.string.did_you_know,
            description = R.string.widget_description,
            cta = R.string.add_widget,
            ctaIcon = R.drawable.ic_custom_atom_s,
            background = Gradient.solid(GreenLight),
            hasDismiss = true,
            onAction = { _, _, ivyActivity ->
                ivyActivity.pinWidget(AddTransactionWidgetCompact::class.java)
            }
        )

        fun didYouKnow_expensesPieChart() = CustomerJourneyCardModel(
            id = "expenses_pie_chart",
            condition = { trnCount, _, _ ->
                trnCount >= 7
            },
            title = R.string.did_you_know,
            description = R.string.you_can_see_a_piechart,
            cta = R.string.expenses_piechart,
            ctaIcon = R.drawable.ic_custom_bills_s,
            background = Gradient.solid(Red),
            hasDismiss = true,
            onAction = { navigation, _, _ ->
                navigation.navigateTo(PieChartStatisticScreen(type = TransactionType.EXPENSE))
            }
        )

        fun rateUsCard() = CustomerJourneyCardModel(
            id = "rate_us",
            condition = { trnCount, _, _ ->
                trnCount >= 10
            },
            title = R.string.review_ivy_wallet,
            description = R.string.review_ivy_wallet_description,
            cta = R.string.rate_us_on_google_play,
            ctaIcon = R.drawable.ic_custom_star_s,
            background = Gradient.solid(Green),
            hasDismiss = true,
            onAction = { _, _, ivyActivity ->
                ivyActivity.reviewIvyWallet(dismissReviewCard = true)
            }
        )
    }
}
