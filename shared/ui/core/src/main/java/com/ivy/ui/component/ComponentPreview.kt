package com.ivy.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyMaterial3Theme

/**
 * Preview wrapper for this module's components: centers [content] on the theme background, in the
 * theme that follows the system setting. (Other modules use `IvyWalletComponentPreview`, which this
 * module can't depend on.)
 */
@Composable
internal fun ComponentPreview(content: @Composable () -> Unit) {
    IvyMaterial3Theme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}
