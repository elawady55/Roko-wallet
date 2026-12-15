package com.ivy.ui.notification

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class TransactionReminderLogic @Inject constructor(
    @ApplicationContext
    private val appContext: Context,
    private val appPreferences: AppPreferences,
) {
    companion object {
        private const val UNIQUE_WORK_NAME_V1 = "transaction_reminder_work"
        private const val UNIQUE_WORK_NAME_V2 = "transaction_reminder_work_v2"
        private const val UNIQUE_WORK_NAME_TEST = "transaction_reminder_work_test"
    }

    fun testNow() {
        val workBuilder = PeriodicWorkRequestBuilder<TransactionReminderWorker>(5, TimeUnit.MINUTES)

        WorkManager
            .getInstance(appContext)
            .enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME_TEST,
                ExistingPeriodicWorkPolicy.REPLACE,
                workBuilder.build()
            )
    }

    suspend fun scheduleReminder() {
        if (!fetchShowNotifications()) {
            return
        }

        val timeNowLocal = LocalDateTime.now()
        val today8PM = LocalDateTime.now()
            .withHour(20)
            .withMinute(0)

        val initialDelaySeconds = if (today8PM.isAfter(timeNowLocal)) {
            // 8 PM is in the future, we can start reminder today
            today8PM.toEpochSecond(ZoneOffset.UTC) - timeNowLocal.toEpochSecond(ZoneOffset.UTC)
        } else {
            // 8 PM has passed, we'll start reminding from tomorrow
            today8PM.plusDays(1).toEpochSecond(ZoneOffset.UTC) - timeNowLocal.toEpochSecond(ZoneOffset.UTC)
        }

        val workBuilder = PeriodicWorkRequestBuilder<TransactionReminderWorker>(24, TimeUnit.HOURS)
        if (initialDelaySeconds > 0) {
            workBuilder.setInitialDelay(initialDelaySeconds, TimeUnit.SECONDS)
        }

        WorkManager
            .getInstance(appContext)
            .enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME_V2,
                ExistingPeriodicWorkPolicy.KEEP,
                workBuilder.build()
            )
    }

    private suspend fun fetchShowNotifications(): Boolean =
        appPreferences.get(AppPrefKeys.SHOW_NOTIFICATIONS, true)
}
