package com.ivy.disclaimer.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview

@Composable
fun AgreeButton(
    enabled: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        onClick = onClick,
    ) {
        Text("I accept and agree")
    }
}

@Preview
@Composable
private fun AgreeButtonPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        AgreeButton(enabled = true, onClick = {})
    }
}
