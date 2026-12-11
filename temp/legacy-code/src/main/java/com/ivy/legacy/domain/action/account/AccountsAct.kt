package com.ivy.wallet.domain.action.account

import com.ivy.data.db.dao.read.AccountDao
import com.ivy.legacy.datamodel.Account
import com.ivy.legacy.datamodel.temp.toLegacyDomain
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AccountsAct @Inject constructor(
    private val accountDao: AccountDao
) {
    suspend operator fun invoke(): ImmutableList<Account> = withContext(Dispatchers.IO) {
        accountDao.findAll().map { it.toLegacyDomain() }.toImmutableList()
    }
}
