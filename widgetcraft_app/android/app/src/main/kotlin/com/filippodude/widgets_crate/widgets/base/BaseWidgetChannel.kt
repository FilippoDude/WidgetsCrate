package com.filippodude.widgets_crate.widgets.base

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.state.GlanceStateDefinition
import androidx.work.ListenableWorker
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.WIDGET_ID_KEY

import io.flutter.plugin.common.MethodCall

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

object BaseWidgetChannel {
    fun addWidget(context: Context, receiver: Class<out GlanceAppWidgetReceiver>){
        val appWidgetManager = AppWidgetManager.getInstance(context.applicationContext)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (appWidgetManager.isRequestPinAppWidgetSupported) {
                val componentName = ComponentName(context, receiver)
                appWidgetManager.requestPinAppWidget(componentName, null, null)
            } else {
                Log.e("WidgetChannelDefaults", "Pinning widgets is not supported on this device.")
            }
        } else {
            Log.e("WidgetChannelDefaults", "Android version too low.")
        }
    }
    suspend fun getCurrentWidgets(context: Context, widgetClass: Class<out GlanceAppWidget>, stateDefinition: GlanceStateDefinition<BaseWidgetState>): MutableList<Int> {
        val widgetIds = mutableListOf<Int>()
        val glanceIds = GlanceAppWidgetManager(context).getGlanceIds(widgetClass)
        for (glanceId in glanceIds) {
            val state = getAppWidgetState(context, stateDefinition, glanceId)
            if (!state.deactivated) {

                widgetIds.add(GlanceAppWidgetManager(context).getAppWidgetId(glanceId))
            }
        }
        return widgetIds
    }
    fun deactivateWidget(call: MethodCall, context: Context, stateDefinition: GlanceStateDefinition<BaseWidgetState>, glanceAppWidget: GlanceAppWidget){
        val widgetId = call.argument<Int>(WIDGET_ID_KEY)
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            if (widgetId != null) {
                val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId)
                updateAppWidgetState(context, stateDefinition, glanceId) { currentState ->
                    currentState.copy(
                        deactivated = true
                    )
                }
                glanceAppWidget.update(context, glanceId)
            }
        }
    }
    suspend fun getWidgetStateFromId(call: MethodCall, context: Context, stateDefinition: GlanceStateDefinition<BaseWidgetState>): BaseWidgetState?{
        val widgetId = call.argument<Int>(WIDGET_ID_KEY)
        if(widgetId != null) {
            try {
                // NEED TO HANDLE EXCEPTION
                val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId)
                val state = getAppWidgetState(context,stateDefinition, glanceId)
                return state
            } catch (_: Exception){}
        }
        return null
    }
    // ONLY ONE THAT REPLACES OLD SCHEDULE
    fun <T: ListenableWorker>updateWidget(call: MethodCall, context: Context, datastoreFileIdentifier: String, workerClass: Class<T>, stateDefinition: GlanceStateDefinition<BaseWidgetState>, glanceAppWidget: GlanceAppWidget, channelArgumentsToState: (MethodCall, BaseWidgetState) -> BaseWidgetState){
        val widgetId = call.argument<Int>(WIDGET_ID_KEY)
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            if(widgetId != null) {
                val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId)
                val state = getAppWidgetState(context = context, glanceId = glanceId, definition = stateDefinition)
                if(!state.deactivated) {
                    updateAppWidgetState(context, stateDefinition, glanceId) { prev -> channelArgumentsToState(call, prev) }
                    glanceAppWidget.update(context, glanceId)
                    BaseWorkManagerRepository(context).runWidgetWorkerNow(datastoreFileIdentifier, context, glanceId, workerClass)
                }
            }

        }
    }
}