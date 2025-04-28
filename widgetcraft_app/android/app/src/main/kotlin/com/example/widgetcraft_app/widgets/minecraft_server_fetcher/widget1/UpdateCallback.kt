package com.example.widgetcraft_app.widgets.minecraft_server_fetcher.widget1

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.example.widgetcraft_app.widgets.base.BaseWorkManagerRepository
import com.example.widgetcraft_app.widgets.minecraft_server_fetcher.WidgetData
import com.example.widgetcraft_app.widgets.minecraft_server_fetcher.scheduledWorker.WidgetUpdateWorker

class UpdateCallback : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        actionParameters: ActionParameters
    ) {
        BaseWorkManagerRepository(context).runWidgetWorkerNow(WidgetData.DATASTORE_FILE_IDENTIFIER, context, glanceId, WidgetUpdateWorker::class.java)
    }
}
