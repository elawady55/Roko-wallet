package com.ivy.home.customerjourney

import com.ivy.legacy.state.MainTabState
import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.ivy.base.time.TimeProvider
import com.ivy.design.system.colors.Gradient
import com.ivy.domain.RootScreen
import com.ivy.navigation.Navigation
import com.ivy.poll.data.PollRepository

@Immutable
data class CustomerJourneyCardModel(
    val id: String,
    @Suppress("MaximumLineLength", "ParameterWrapping", "MaxLineLength", "ParameterListWrapping")
    val condition: suspend (
        trnCount: Long,
        plannedPaymentsCount: Long,
        deps: CustomerJourneyDeps
    ) -> Boolean,
    val title: String,
    val description: String,
    val cta: String?,
    @DrawableRes val ctaIcon: Int,

    val hasDismiss: Boolean = true,

    val background: Gradient,
    val onAction: (Navigation, MainTabState, RootScreen) -> Unit
)

@Immutable
data class CustomerJourneyDeps(
    val pollRepository: PollRepository,
    val timeProvider: TimeProvider,
)
