package com.ivy.onboarding.steps

import com.ivy.ui.component.BottomFade
import androidx.compose.ui.graphics.Color
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.component.CircleIconButton
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.GradientIvy
import com.ivy.design.system.colors.IvyColors.White
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import com.ivy.ui.setStatusBarDarkTextCompat
import com.ivy.wallet.domain.data.IvyCurrency
import com.ivy.wallet.ui.theme.components.CurrencyPicker

@Composable
fun BoxWithConstraintsScope.OnboardingSetCurrency(
    preselectedCurrency: IvyCurrency,
    onSetCurrency: (IvyCurrency) -> Unit
) {
    setStatusBarDarkTextCompat(darkText = IvyTheme.variant.isLight)

    var currency by remember { mutableStateOf(preselectedCurrency) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        Spacer(Modifier.height(16.dp))

        var keyboardVisible by remember {
            mutableStateOf(false)
        }

        val backDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        CircleIconButton(
            modifier = Modifier.padding(start = 20.dp),
            icon = com.ivy.ui.R.drawable.ic_back,
            contentDescription = "back",
            containerColor = MaterialTheme.colorScheme.background,
            borderColor = MaterialTheme.colorScheme.surfaceVariant,
            iconPadding = 6.dp
        ) {
            backDispatcher?.onBackPressed()
        }

        if (!keyboardVisible) {
            Spacer(Modifier.height(24.dp))

            Text(
                modifier = Modifier.padding(horizontal = 32.dp),
                text = stringResource(R.string.set_currency),
                style = MaterialTheme.typography.headlineLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Black
                )
            )
        }

        Spacer(Modifier.height(24.dp))

        CurrencyPicker(
            modifier = Modifier
                .fillMaxSize(),
            initialSelectedCurrency = null,
            preselectedCurrency = preselectedCurrency,
            includeKeyboardShownInsetSpacer = true,
            lastItemSpacer = 120.dp,
            onKeyboardShown = { keyboardShown ->
                keyboardVisible = keyboardShown
            }
        ) {
            currency = it
        }
    }

    BottomFade(
        modifier = Modifier
            .align(Alignment.BottomCenter),
        height = 160.dp
    )

    PrimaryButton(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .align(Alignment.BottomCenter)
            .navigationBarsPadding()
            .padding(bottom = 20.dp),
        text = stringResource(R.string.set),
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = White, fontWeight = FontWeight.Bold),
        containerColor = (GradientIvy).startColor,
        iconEnd = com.ivy.ui.R.drawable.ic_onboarding_next_arrow,
        enabled = true,
        iconTint = Color.Unspecified
    ) {
        onSetCurrency(currency)
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletPreview {
        OnboardingSetCurrency(
            preselectedCurrency = IvyCurrency.getDefault()
        ) {
        }
    }
}
