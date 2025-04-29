package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1

import android.appwidget.AppWidgetManager
import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1Receiver
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.getDefaultDatastore
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.scheduledWorker.WidgetUpdateWorker

class Widget1Receiver : GlanceAppWidgetReceiver() {
    override fun onEnabled(context: Context) {
        super.onEnabled(context)
    }
    override fun onDeleted(context: Context, appWidgetIds: IntArray) {
        super.onDeleted(context, appWidgetIds)
        BaseWidget1Receiver.onDeleted(context,appWidgetIds,WidgetData.DATASTORE_FILE_IDENTIFIER)
    }
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        BaseWidget1Receiver.onUpdate(context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetUpdateWorker::class.java, Widget1::class.java, Widget1().stateDefinition, ::getDefaultDatastore)
    }
    override val glanceAppWidget: GlanceAppWidget
        get() = Widget1()


}
