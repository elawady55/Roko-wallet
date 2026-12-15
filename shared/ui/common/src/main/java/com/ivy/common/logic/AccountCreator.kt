package com.ivy.common.logic

import androidx.compose.ui.graphics.toArgb
import arrow.core.raise.either
import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.repository.AccountRepository
import com.ivy.domain.logic.WalletAccountLogic
import com.ivy.domain.pure.util.nextOrderNum
import com.ivy.ui.model.CreateAccountData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject

class AccountCreator @Inject constructor(
    private val accountLogic: WalletAccountLogic,
    private val accountRepository: AccountRepository,
) {

    suspend fun createAccount(
        data: CreateAccountData,
        onRefreshUI: suspend () -> Unit
    ) {
        withContext(Dispatchers.IO) {
            val account = either {
                Account(
                    id = AccountId(value = UUID.randomUUID()),
                    name = NotBlankTrimmedString.from(data.name).bind(),
                    asset = AssetCode.from(data.currency).bind(),
                    color = ColorInt(data.color.toArgb()),
                    icon = data.icon?.let(IconAsset::from)?.getOrNull(),
                    includeInBalance = data.includeBalance,
                    orderNum = accountRepository.findMaxOrderNum().nextOrderNum(),
                )
            }.getOrNull() ?: return@withContext
            accountRepository.save(account)

            accountLogic.adjustBalance(
                account = account,
                actualBalance = 0.0,
                newBalance = data.balance
            )
        }

        onRefreshUI()
    }

    suspend fun editAccount(
        account: Account,
        newBalance: Double,
        onRefreshUI: suspend () -> Unit
    ) {
        withContext(Dispatchers.IO) {
            accountRepository.save(account)

            accountLogic.adjustBalance(
                account = account,
                actualBalance = accountLogic.calculateAccountBalance(account),
                newBalance = newBalance
            )
        }

        onRefreshUI()
    }
}
