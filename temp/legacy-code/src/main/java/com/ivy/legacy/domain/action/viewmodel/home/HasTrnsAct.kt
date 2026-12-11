package com.ivy.wallet.domain.action.viewmodel.home

import com.ivy.data.db.dao.read.TransactionDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HasTrnsAct @Inject constructor(
    private val transactionDao: TransactionDao
) {
    suspend operator fun invoke(): Boolean = withContext(Dispatchers.IO) {
        transactionDao.findAll_LIMIT_1().isNotEmpty()
    }
}
