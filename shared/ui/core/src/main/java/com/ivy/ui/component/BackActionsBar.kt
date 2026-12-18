package com.ivy.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.colors.gradientCutBackgroundTop
import com.ivy.ui.R

/** Bottom bar with a back button on the left and the screen's main [primaryAction] on the right. */
@Suppress("MagicNumber")
@Composable
fun BackActionsBar(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    primaryAction: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .gradientCutBackgroundTop(MaterialTheme.colorScheme.background, LocalDensity.current)
            .navigationBarsPadding()
            .padding(bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(20.dp))
        CircleIconButton(
            modifier = Modifier.rotate(180f),
            icon = R.drawable.ic_arrow_right,
            contentDescription = "back",
            containerColor = MaterialTheme.colorScheme.background,
            borderColor = MaterialTheme.colorScheme.surfaceVariant,
            iconPadding = 6.dp,
            onClick = onBack,
        )
        Spacer(Modifier.weight(1f))
        primaryAction()
        Spacer(Modifier.width(20.dp))
    }
}

@Preview
@Composable
private fun BackActionsBarPreview() {
    ComponentPreview {
        BackActionsBar(onBack = {}) {
            PrimaryButton(text = "Add budget", iconStart = R.drawable.ic_plus, onClick = {})
        }
    }
}
