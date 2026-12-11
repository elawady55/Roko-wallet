package com.ivy.legacy.state

import com.ivy.design.IvyContext
import javax.inject.Inject
import javax.inject.Singleton

/** The app's single [IvyContext] (theme and screen size for the old design system). */
@Singleton
class AppIvyContext @Inject constructor() : IvyContext()
