package com.ivy.ui

import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import java.util.UUID

/** Builds a domain [Account] from plain values. For previews and screenshot tests only. */
fun previewAccount(
    name: String,
    color: Int,
    icon: String? = null,
    currency: String = "USD",
    includeInBalance: Boolean = true,
    orderNum: Double = 0.0,
    id: UUID = UUID.randomUUID(),
): Account = Account(
    id = AccountId(id),
    name = NotBlankTrimmedString.unsafe(name),
    asset = AssetCode.unsafe(currency),
    color = ColorInt(color),
    icon = icon?.let(IconAsset::unsafe),
    includeInBalance = includeInBalance,
    orderNum = orderNum,
)
