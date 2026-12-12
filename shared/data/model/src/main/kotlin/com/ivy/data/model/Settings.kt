package com.ivy.data.model

import com.ivy.base.model.Theme
import com.ivy.data.model.primitive.AssetCode

data class Settings(
    val theme: Theme,
    val baseCurrency: AssetCode,
    val bufferAmount: Double,
    val name: String,
)
