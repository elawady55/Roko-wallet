package com.ivy.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.ivy.base.model.Theme
import com.ivy.base.resource.AndroidResourceProvider
import com.ivy.base.time.impl.DeviceTimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import com.ivy.ui.IvyAppContent
import com.ivy.ui.time.impl.AndroidDevicePreferences
import com.ivy.ui.time.impl.IvyTimeFormatter

/**
 * Preview (and screenshot test) wrapper for a whole screen, set up like the running app.
 * The default [theme] follows the system, so previews show dark mode when the preview's UI mode is night.
 */
@Composable
fun IvyWalletPreview(
    theme: Theme = Theme.AUTO,
    content: @Composable BoxWithConstraintsScope.() -> Unit
) {
    val context = LocalContext.current
    val timeProvider = DeviceTimeProvider()
    val timeConverter = StandardTimeConverter(timeProvider)
    IvyAppContent(
        theme = theme,
        timeConverter = timeConverter,
        timeProvider = timeProvider,
        timeFormatter = IvyTimeFormatter(
            resourceProvider = AndroidResourceProvider(context),
            timeProvider = timeProvider,
            converter = timeConverter,
            devicePreferences = AndroidDevicePreferences(context)
        ),
    ) {
        NavigationRoot(navigation = Navigation()) {
            content()
        }
    }
}

/** Like [IvyWalletPreview], with the [content] centered on the background color. */
@Composable
fun IvyWalletComponentPreview(
    modifier: Modifier = Modifier,
    theme: Theme = Theme.AUTO,
    content: @Composable BoxScope.() -> Unit
) {
    IvyWalletPreview(theme = theme) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}
