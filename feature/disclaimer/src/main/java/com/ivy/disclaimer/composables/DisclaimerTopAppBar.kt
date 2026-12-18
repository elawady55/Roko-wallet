package com.ivy.disclaimer.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisclaimerTopAppBar(
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        title = {
            Text(text = "Important User Agreement")
        }
    )
}

@Preview
@Composable
private fun DisclaimerTopAppBarPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        DisclaimerTopAppBar()
    }
}
