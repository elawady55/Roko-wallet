package com.ivy.home

import com.ivy.ui.testing.WikiPreview
import com.ivy.ui.testing.WikiPreviewTest
import com.ivy.ui.testing.wikiPreviews
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

/** Component wiki images for this module; see [WikiPreviewTest] and wiki/scripts/render-images.sh. */
@RunWith(Parameterized::class)
class WikiPreviewsTest(
    preview: WikiPreview,
    dark: Boolean,
    @Suppress("UnusedPrivateProperty") name: String,
) : WikiPreviewTest(preview, dark) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{2}")
        fun previews() = wikiPreviews(
            WikiPreview("BufferBattery", "com.ivy.home.BufferBatteryKt", "BufferBatteryPreview"),
            WikiPreview("CashFlowInfo", "com.ivy.home.HomeHeaderKt", "CashFlowInfoPreview"),
            WikiPreview("CustomerJourney", "com.ivy.home.customerjourney.CustomerJourneyKt", "CustomerJourneyPreview"),
            WikiPreview("CustomerJourneyCard", "com.ivy.home.customerjourney.CustomerJourneyKt", "PreviewCard"),
            WikiPreview("HomeHeader", "com.ivy.home.HomeHeaderKt", "HomeHeaderPreview"),
            WikiPreview("HomeLazyColumn", "com.ivy.home.HomeTabKt", "HomeLazyColumnPreview"),
            WikiPreview("MoreMenu", "com.ivy.home.HomeMoreMenuKt", "MoreMenuPreview"),
        )
    }
}
