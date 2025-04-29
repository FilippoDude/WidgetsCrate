package com.filippodude.widgets_crate.widgets.minecraft_sign.scheduledWorker

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.minecraft_sign.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_sign.widget1.Widget1

class WidgetUpdateWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        try{
            val glanceIdHash = inputData.getInt("glance_id_hash", -1)
            val glanceIds = GlanceAppWidgetManager(applicationContext).getGlanceIds(Widget1::class.java)
            val glanceId = glanceIds.find { it.hashCode() == glanceIdHash }
            if(glanceId != null){

                // CODE HERE
                Widget1().update(applicationContext, glanceId)
                //BaseWorkManagerRepository(applicationContext).scheduleWidgetWorker(WidgetData.DATASTORE_FILE_IDENTIFIER, applicationContext, 3600, glanceId, WidgetUpdateWorker::class.java)

            }
        } catch (e: Exception){
            null
        }
        return Result.success()
    }
}

