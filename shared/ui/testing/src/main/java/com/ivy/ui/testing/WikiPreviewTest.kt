package com.ivy.ui.testing

import android.content.Context
import android.content.ContextWrapper
import android.net.Uri
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.currentComposer
import androidx.compose.runtime.reflect.getDeclaredComposableMethod
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.android.resources.NightMode
import com.ivy.base.model.Theme
import com.ivy.domain.RootScreen
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test

/** A component and the `@Preview` function (in [previewClass], e.g. `com.ivy.home.HomeTabKt`) that shows it. */
data class WikiPreview(val component: String, val previewClass: String, val previewFunction: String)

/** Parameters for a [WikiPreviewTest]: every preview once in the light and once in the dark theme. */
fun wikiPreviews(vararg previews: WikiPreview): List<Array<Any>> = previews.flatMap {
    listOf(arrayOf<Any>(it, false, it.component), arrayOf<Any>(it, true, "${it.component}-dark"))
}

/**
 * Renders components' `@Preview` functions for the component wiki, in the light and the dark theme.
 * Run it through `wiki/scripts/render-images.sh`. It is skipped unless Gradle runs with `-Pwiki`,
 * so the images don't become screenshot-test baselines.
 *
 * Subclasses are parameterized with [wikiPreviews]; each test case snapshots one preview
 * named after its component (and `-dark` for the dark theme).
 */
abstract class WikiPreviewTest(private val preview: WikiPreview, private val dark: Boolean) {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_6_PRO.copy(nightMode = if (dark) NightMode.NIGHT else NightMode.NOTNIGHT),
        showSystemUi = false,
    )

    @Test
    @Suppress("SpreadOperator") // reflection takes varargs
    fun render() {
        assumeTrue("Runs only with -Pwiki", System.getProperty("ivy.wiki") == "true")
        val previewClass = Class.forName(preview.previewClass)
        // Previews take no parameters, or the dark flag or theme that screenshot-test hooks pass.
        val candidates = listOf<Pair<Array<Class<*>>, Array<Any?>>>(
            arrayOf<Class<*>>() to arrayOf(),
            arrayOf<Class<*>>(Boolean::class.javaPrimitiveType!!) to arrayOf(dark),
            arrayOf<Class<*>>(Theme::class.java) to arrayOf(if (dark) Theme.DARK else Theme.LIGHT),
        )
        val (method, args) = candidates.firstNotNullOfOrNull { (types, args) ->
            runCatching { previewClass.getDeclaredComposableMethod(preview.previewFunction, *types) }
                .getOrNull()?.let { it to args }
        } ?: error("No composable ${preview.previewClass}.${preview.previewFunction}")
        method.asMethod().isAccessible = true

        val view = ComposeView(paparazzi.context).apply {
            setContent {
                // Some components call rootScreen(), which casts the context to the Activity's RootScreen.
                // Render like an Android Studio preview (inspection mode), and give components that
                // call rootScreen() a context that implements RootScreen.
                CompositionLocalProvider(
                    LocalInspectionMode provides true,
                    LocalContext provides PreviewRootScreen(LocalContext.current),
                ) {
                    method.invoke(currentComposer, null, *args)
                }
            }
        }
        paparazzi.snapshot(view, "wiki", 0L)
    }
}

/** A context that also implements [RootScreen] with no-op actions. */
private class PreviewRootScreen(base: Context) : ContextWrapper(base), RootScreen {
    override val isDebug = false
    override val buildVersionName = "2026.12.17"
    override val buildVersionCode = 207
    override fun reviewIvyWallet(dismissReviewCard: Boolean): Unit = Unit
    override fun shareIvyWallet(): Unit = Unit
    override fun openUrlInBrowser(url: String): Unit = Unit
    override fun shareCSVFile(fileUri: Uri): Unit = Unit
    override fun shareZipFile(fileUri: Uri): Unit = Unit
    override fun openGooglePlayAppPage(appId: String): Unit = Unit
    override fun <T> pinWidget(widget: Class<T>): Unit = Unit
}
