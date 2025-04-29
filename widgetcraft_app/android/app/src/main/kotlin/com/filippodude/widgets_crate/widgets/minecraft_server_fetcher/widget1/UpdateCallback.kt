package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.scheduledWorker.WidgetUpdateWorker

class UpdateCallback : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        actionParameters: ActionParameters
    ) {
        BaseWorkManagerRepository(context).runWidgetWorkerNow(WidgetData.DATASTORE_FILE_IDENTIFIER, context, glanceId, WidgetUpdateWorker::class.java)
    }
}
