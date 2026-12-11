package com.ivy.design.system.colors

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Colors a user can pick for categories, accounts, tags and loans.
 *
 * These values are stored in the user's data (and compared against it in the color picker),
 * so they must never change. They are not theme colors: for UI use `MaterialTheme.colorScheme`
 * or `IvyTheme.extraColors`.
 */
@Immutable
@Suppress("MagicNumber")
object ItemColors {
    // Primary
    val Ivy = Color(0xFF6B4DFF)
    val Purple1 = Color(0xFFC34CFF)
    val Purple2 = Color(0xFFFF4CFF)
    val Blue = Color(0xFF4CC3FF)
    val Blue2 = Color(0xFF45E6E6)
    val Blue3 = Color(0xFF457BE6)
    val Green = Color(0xFF14CC9E)
    val Green2 = Color(0xFF45E67B)
    val Green3 = Color(0xFF96E645)
    val Green4 = Color(0xFFC7E62E)
    val Yellow = Color(0xFFFFEE33)
    val Orange = Color(0xFFF29F30)
    val Orange2 = Color(0xFFE67B45)
    val Orange3 = Color(0xFFFFC34C)
    val Red = Color(0xFFFF4060)
    val Red2 = Color(0xFFE62E2E)
    val Red3 = Color(0xFFFF4CA6)

    // Light
    val IvyLight = Color(0xFFD5CCFF)
    val Purple1Light = Color(0xFFEECCFF)
    val Purple2Light = Color(0xFFFFBFFF)
    val BlueLight = Color(0xFFB3E6FF)
    val Blue2Light = Color(0xFFB3FFFF)
    val Blue3Light = Color(0xFFCCDDFF)
    val GreenLight = Color(0xFFAAF2E0)
    val Green2Light = Color(0xFF99FFBB)
    val Green3Light = Color(0xFFCCFF99)
    val Green4Light = Color(0xFFEEFF99)
    val YellowLight = Color(0xFFFFF799)
    val OrangeLight = Color(0xFFFFDEB3)
    val Orange2Light = Color(0xFFFFCCB3)
    val Orange3Light = Color(0xFFFFDC99)
    val RedLight = Color(0xFFFFCCD5)
    val Red2Light = Color(0xFFFFB3B3)
    val Red3Light = Color(0xFFFFCCE6)

    // Dark
    val IvyDark = Color(0xFF352680)
    val Purple1Dark = Color(0xFF622680)
    val Purple2Dark = Color(0xFF802680)
    val BlueDark = Color(0xFF266280)
    val Blue2Dark = Color(0xFF227373)
    val Blue3Dark = Color(0xFF223D73)
    val GreenDark = Color(0xFF0A664F)
    val Green2Dark = Color(0xFF22733D)
    val Green3Dark = Color(0xFF66804D)
    val Green4Dark = Color(0xFF637317)
    val YellowDark = Color(0xFF807719)
    val OrangeDark = Color(0xFF734B17)
    val Orange2Dark = Color(0xFF66371F)
    val Orange3Dark = Color(0xFF806226)
    val RedDark = Color(0xFF801919)
    val Red2Dark = Color(0xFF802030)
    val Red3Dark = Color(0xFF802653)

    /** The colors shown first in the color picker. */
    val free = listOf(
        Ivy, Purple1, Purple2, Blue, Blue2, Blue3,
        Green, Green2, Green3, Green4, Yellow,
        Orange, Orange2, Orange3, Red, Red2, Red3,
    )

    /** The light and dark colors shown after [free] in the color picker. */
    val premium = listOf(
        IvyLight, Purple1Light, Purple2Light, BlueLight, Blue2Light, Blue3Light,
        GreenLight, Green2Light, Green3Light, Green4Light, YellowLight,
        OrangeLight, Orange2Light, Orange3Light, RedLight, Red2Light, Red3Light,

        IvyDark, Purple1Dark, Purple2Dark, BlueDark, Blue2Dark, Blue3Dark,
        GreenDark, Green2Dark, Green3Dark, Green4Dark, YellowDark,
        OrangeDark, Orange2Dark, Orange3Dark, RedDark, Red2Dark, Red3Dark,
    )
}
