package com.ivy.design.api

import com.ivy.base.model.Theme
import com.ivy.design.IvyContext
import com.ivy.design.l0_system.IvyColors

@Deprecated("Old design system. Use `:ivy-design` and Material3")
interface IvyDesign {
    @Deprecated("Old design system. Use `:ivy-design` and Material3")
    fun context(): IvyContext

    @Deprecated("Old design system. Use `:ivy-design` and Material3")
    fun colors(theme: Theme, isDarkModeEnabled: Boolean): IvyColors
}
