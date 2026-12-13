package com.ivy.data.repository

import com.ivy.base.threading.DispatchersProvider
import com.ivy.data.db.dao.read.PlannedPaymentRuleDao
import com.ivy.data.db.dao.write.WritePlannedPaymentRuleDao
import com.ivy.data.model.AccountId
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.repository.mapper.PlannedPaymentRuleMapper
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PlannedPaymentRuleRepository @Inject constructor(
    private val mapper: PlannedPaymentRuleMapper,
    private val plannedPaymentRuleDao: PlannedPaymentRuleDao,
    private val writePlannedPaymentRuleDao: WritePlannedPaymentRuleDao,
    private val dispatchersProvider: DispatchersProvider,
) {
    suspend fun findAll(): List<PlannedPaymentRule> = withContext(dispatchersProvider.io) {
        plannedPaymentRuleDao.findAll().mapNotNull { it.toDomainOrNull() }
    }

    suspend fun findAllByOneTime(oneTime: Boolean): List<PlannedPaymentRule> =
        withContext(dispatchersProvider.io) {
            plannedPaymentRuleDao.findAllByOneTime(oneTime).mapNotNull { it.toDomainOrNull() }
        }

    suspend fun findById(id: PlannedPaymentRuleId): PlannedPaymentRule? =
        withContext(dispatchersProvider.io) {
            plannedPaymentRuleDao.findById(id.value)?.toDomainOrNull()
        }

    suspend fun save(value: PlannedPaymentRule): Unit = withContext(dispatchersProvider.io) {
        writePlannedPaymentRuleDao.save(with(mapper) { value.toEntity() })
    }

    suspend fun deleteById(id: PlannedPaymentRuleId): Unit = withContext(dispatchersProvider.io) {
        writePlannedPaymentRuleDao.deleteById(id.value)
    }

    suspend fun deleteByAccountId(accountId: AccountId): Unit = withContext(dispatchersProvider.io) {
        writePlannedPaymentRuleDao.deleteByAccountId(accountId.value)
    }

    suspend fun deleteAll(): Unit = withContext(dispatchersProvider.io) {
        writePlannedPaymentRuleDao.deleteAll()
    }

    /** Counts every stored rule, including ones that fail validation. */
    suspend fun count(): Long = withContext(dispatchersProvider.io) {
        plannedPaymentRuleDao.countPlannedPayments()
    }

    private fun com.ivy.data.db.entity.PlannedPaymentRuleEntity.toDomainOrNull(): PlannedPaymentRule? =
        with(mapper) { toDomain() }.getOrNull()
}
