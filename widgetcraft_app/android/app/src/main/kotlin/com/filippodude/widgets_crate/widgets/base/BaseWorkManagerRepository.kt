package com.filippodude.widgets_crate.widgets.base

import android.content.Context
import androidx.glance.GlanceId
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.ListenableWorker
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkInfo
import androidx.work.WorkManager

import java.util.concurrent.TimeUnit

class BaseWorkManagerRepository(context: Context) {
    private val workManager = WorkManager.getInstance(context)
    fun <T : ListenableWorker> scheduleWidgetWorker(datastoreFileIdentifier: String, context: Context, delayInMillis: Long, glanceId: GlanceId, workerClass: Class<T>) {
        val workRequest = OneTimeWorkRequest.Builder(workerClass)
            .setInitialDelay(delayInMillis, TimeUnit.MINUTES)
            .setInputData(Data.Builder().putInt("glance_id_hash",glanceId.hashCode()).build())
            .addTag(datastoreFileIdentifier + glanceId.hashCode())
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            datastoreFileIdentifier + glanceId.hashCode(),
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }

    fun cancelWorker(widgetId: Int, datastoreFileIdentifier: String){
        workManager.cancelUniqueWork(datastoreFileIdentifier + widgetId.toString())
    }

    fun <T : ListenableWorker> runWidgetWorkerNowIfNotRunning(
        datastoreFileIdentifier: String,
        context: Context,
        glanceId: GlanceId,
        workerClass: Class<T>
    ) {
        val tag = datastoreFileIdentifier + glanceId.hashCode()
        val workManager = WorkManager.getInstance(context)

        workManager.getWorkInfosByTag(tag).get().let { workInfos ->
            val isRunning = workInfos.any { info ->
                info.state == WorkInfo.State.RUNNING || info.state == WorkInfo.State.ENQUEUED
            }

            if (!isRunning) {
                val workRequest = OneTimeWorkRequest.Builder(workerClass)
                    .addTag(tag)
                    .setInputData(Data.Builder().putInt("glance_id_hash",glanceId.hashCode()).build())
                    .build()

                workManager.enqueueUniqueWork(
                    tag,
                    ExistingWorkPolicy.REPLACE,
                    workRequest
                )
            }
        }
    }

    fun <T : ListenableWorker> runWidgetWorkerNow(
        datastoreFileIdentifier: String,
        context: Context,
        glanceId: GlanceId,
        workerClass: Class<T>,
        customInputDataBuilder: Data.Builder = Data.Builder()
    ) {
        val workRequest = OneTimeWorkRequest.Builder(workerClass)
            .addTag(datastoreFileIdentifier + glanceId.hashCode())
            .setInputData(customInputDataBuilder.putInt("glance_id_hash",glanceId.hashCode()).build())
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            datastoreFileIdentifier + glanceId.hashCode(),
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }


}
