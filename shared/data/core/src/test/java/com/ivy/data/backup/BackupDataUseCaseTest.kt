package com.ivy.data.backup

import com.ivy.base.TestDispatchersProvider
import com.ivy.base.di.KotlinxSerializationModule
import com.ivy.base.model.Theme
import com.ivy.data.DataObserver
import com.ivy.data.datastore.AppPreferences
import com.ivy.data.datastore.InMemoryPreferencesDataStore
import com.ivy.data.datastore.StoredSettings
import com.ivy.data.db.dao.fake.FakeAccountDao
import com.ivy.data.db.dao.fake.FakeBudgetDao
import com.ivy.data.db.dao.fake.FakeCategoryDao
import com.ivy.data.db.dao.fake.FakeLoanDao
import com.ivy.data.db.dao.fake.FakeLoanRecordDao
import com.ivy.data.db.dao.fake.FakePlannedPaymentDao
import com.ivy.data.db.dao.fake.FakeSettingsStore
import com.ivy.data.db.dao.fake.FakeTagAssociationDao
import com.ivy.data.db.dao.fake.FakeTagDao
import com.ivy.data.db.dao.fake.FakeTransactionDao
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.fake.fakeRepositoryMemoFactory
import com.ivy.data.repository.mapper.AccountMapper
import com.ivy.data.testResource
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import org.junit.Test

class BackupDataUseCaseTest {
    private fun newBackupDataUseCase(
        accountDao: FakeAccountDao = FakeAccountDao(),
        categoryDao: FakeCategoryDao = FakeCategoryDao(),
        transactionDao: FakeTransactionDao = FakeTransactionDao(),
        plannedPaymentDao: FakePlannedPaymentDao = FakePlannedPaymentDao(),
        budgetDao: FakeBudgetDao = FakeBudgetDao(),
        settingsStore: FakeSettingsStore = FakeSettingsStore(),
        loanDao: FakeLoanDao = FakeLoanDao(),
        loanRecordDao: FakeLoanRecordDao = FakeLoanRecordDao(),
        tagDao: FakeTagDao = FakeTagDao(),
        tagAssociationDao: FakeTagAssociationDao = FakeTagAssociationDao()
    ): BackupDataUseCase {
        val accountMapper = AccountMapper(
            CurrencyRepository(
                settingsStore = settingsStore,
            )
        )
        return BackupDataUseCase(
            accountDao = accountDao,
            accountMapper = accountMapper,
            accountRepository = AccountRepository(
                accountDao = accountDao,
                writeAccountDao = accountDao,
                mapper = accountMapper,
                dispatchersProvider = TestDispatchersProvider,
                memoFactory = fakeRepositoryMemoFactory(),
            ),
            budgetDao = budgetDao,
            categoryDao = categoryDao,
            loanRecordDao = loanRecordDao,
            loanDao = loanDao,
            plannedPaymentRuleDao = plannedPaymentDao,
            transactionDao = transactionDao,
            transactionWriter = transactionDao,
            settingsStore = settingsStore,
            categoryWriter = categoryDao,
            budgetWriter = budgetDao,
            loanWriter = loanDao,
            loanRecordWriter = loanRecordDao,
            plannedPaymentRuleWriter = plannedPaymentDao,

            context = mockk(relaxed = true),
            appPreferences = AppPreferences(InMemoryPreferencesDataStore()),
            json = KotlinxSerializationModule.provideJson(),
            dispatchersProvider = TestDispatchersProvider,
            fileSystem = mockk(relaxed = true),
            dataObserver = DataObserver(),
            tagsReader = tagDao,
            tagsWriter = tagDao,
            tagAssociationReader = tagAssociationDao,
            tagAssociationWriter = tagAssociationDao
        )
    }

    private suspend fun backupTestCase(backupVersion: String) {
        // given
        val originalBackupUseCase = newBackupDataUseCase()
        val backupJsonData = testResource("backups/$backupVersion.json")
            .readText(Charsets.UTF_16)

        // when
        val importedDataRes = originalBackupUseCase.importJson(backupJsonData, onProgress = {})

        // then
        importedDataRes.accountsImported shouldBeGreaterThan 0
        importedDataRes.transactionsImported shouldBeGreaterThan 0
        importedDataRes.categoriesImported shouldBeGreaterThan 0
        importedDataRes.failedRows.size shouldBe 0

        // Also - exporting and re-importing the data should work
        // given
        val exportedJson = originalBackupUseCase.generateJsonBackup()

        // when
        val freshBackupUseCase = newBackupDataUseCase()
        val reImportedDataRes = freshBackupUseCase.importJson(exportedJson, onProgress = {})
        // then
        reImportedDataRes shouldBe importedDataRes

        // Finally, exporting again should yield the same result
        freshBackupUseCase.generateJsonBackup() shouldBe exportedJson
    }

    @Test
    fun `backup compatibility with 450 (150)`() = runTest {
        backupTestCase("450-150")
    }

    @Test
    fun `importing a backup restores its settings`() = runTest {
        // given
        val settingsStore = FakeSettingsStore()
        val useCase = newBackupDataUseCase(settingsStore = settingsStore)
        val backupJsonData = testResource("backups/450-150.json").readText(Charsets.UTF_16)

        // when
        useCase.importJson(backupJsonData, onProgress = {})

        // then
        settingsStore.read() shouldBe StoredSettings(
            theme = Theme.DARK,
            currency = "USD",
            bufferAmount = 1000.0,
            name = "",
        )
    }

    @Test
    fun `exported settings are restored by a fresh import`() = runTest {
        // given
        val settings = StoredSettings(
            theme = Theme.LIGHT,
            currency = "EUR",
            bufferAmount = 25.0,
            name = "Ivy",
        )
        val exportedJson = newBackupDataUseCase(settingsStore = FakeSettingsStore(settings))
            .generateJsonBackup()
        val restoredStore = FakeSettingsStore()

        // when
        newBackupDataUseCase(settingsStore = restoredStore).importJson(exportedJson)

        // then
        restoredStore.read() shouldBe settings
    }

    @Test
    fun `a backup without settings keeps the current settings`() = runTest {
        // given
        val settings = StoredSettings(
            theme = Theme.AUTO,
            currency = "BGN",
            bufferAmount = 0.0,
            name = "",
        )
        val settingsStore = FakeSettingsStore(settings)

        // when
        newBackupDataUseCase(settingsStore = settingsStore).importJson("{}")

        // then
        settingsStore.read() shouldBe settings
    }

    @Test
    fun `rows flagged as deleted in old backups are not imported`() = runTest {
        // given
        val accountDao = FakeAccountDao()
        val useCase = newBackupDataUseCase(accountDao = accountDao)
        val backupJson = """
            {"accounts": [
                {"name": "Cash", "currency": "USD", "color": 1, "isDeleted": false, "id": "8b3c6b62-5a8e-4f5e-9a9a-4a3a0d7c1b01"},
                {"name": "Old", "currency": "USD", "color": 1, "isDeleted": true, "id": "8b3c6b62-5a8e-4f5e-9a9a-4a3a0d7c1b02"}
            ]}
        """.trimIndent()

        // when
        useCase.importJson(backupJson)

        // then
        accountDao.findAll().map { it.name } shouldBe listOf("Cash")
    }

    @Test
    fun `backup compatibility with old backups that carry cloud sync fields`() = runTest {
        backupTestCase("legacy-sync-fields")
    }

    @Test
    fun `an old backup with cloud sync fields restores every live row`() = runTest {
        // given
        val accountDao = FakeAccountDao()
        val categoryDao = FakeCategoryDao()
        val transactionDao = FakeTransactionDao()
        val plannedPaymentDao = FakePlannedPaymentDao()
        val budgetDao = FakeBudgetDao()
        val loanDao = FakeLoanDao()
        val loanRecordDao = FakeLoanRecordDao()
        val tagDao = FakeTagDao()
        val tagAssociationDao = FakeTagAssociationDao()
        val settingsStore = FakeSettingsStore()
        val useCase = newBackupDataUseCase(
            accountDao = accountDao,
            categoryDao = categoryDao,
            transactionDao = transactionDao,
            plannedPaymentDao = plannedPaymentDao,
            budgetDao = budgetDao,
            settingsStore = settingsStore,
            loanDao = loanDao,
            loanRecordDao = loanRecordDao,
            tagDao = tagDao,
            tagAssociationDao = tagAssociationDao,
        )
        val backupJson = testResource("backups/legacy-sync-fields.json").readText(Charsets.UTF_16)

        // when
        val result = useCase.importJson(backupJson)

        // then
        result.accountsImported shouldBe 1
        result.categoriesImported shouldBe 1
        result.transactionsImported shouldBe 1
        accountDao.findAll().map { it.name } shouldBe listOf("Cash")
        categoryDao.findAll().map { it.name } shouldBe listOf("Food")
        transactionDao.findAll().map { it.title } shouldBe listOf("Lunch")
        budgetDao.findAll().map { it.name } shouldBe listOf("Global")
        loanDao.findAll().map { it.name } shouldBe listOf("Borrowed")
        loanRecordDao.findAll().map { it.note } shouldBe listOf("Paid back")
        plannedPaymentDao.findAll().map { it.title } shouldBe listOf("Gym")
        tagDao.findAll().map { it.name } shouldBe listOf("work")
        tagAssociationDao.findAll().size shouldBe 1
        settingsStore.read() shouldBe StoredSettings(
            theme = Theme.DARK,
            currency = "EUR",
            bufferAmount = 250.0,
            name = "Ivy",
        )
    }

    @Test
    fun `exported tags keep the fields older app versions require`() = runTest {
        // given
        val useCase = newBackupDataUseCase()
        useCase.importJson(testResource("backups/legacy-sync-fields.json").readText(Charsets.UTF_16))

        // when
        val exported = Json.parseToJsonElement(useCase.generateJsonBackup()).jsonObject

        // then
        val tagItems = exported.getValue("tags").jsonArray + exported.getValue("tagAssociations").jsonArray
        tagItems.size shouldBe 2
        tagItems.forEach { item ->
            item.jsonObject.getValue("isDeleted").jsonPrimitive.boolean shouldBe false
            item.jsonObject.getValue("lastSyncTime").jsonPrimitive.long shouldBe 0L
        }
    }
}
