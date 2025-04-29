package com.filippodude.widgets_crate.widgets.base.widget1

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.state.GlanceStateDefinition
import androidx.work.ListenableWorker
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

object BaseWidget1Receiver {
    fun onDeleted(context: Context, appWidgetIds: IntArray, datastoreFileIdentifier: String){
        for (widgetId in appWidgetIds) { BaseWorkManagerRepository(context).cancelWorker(widgetId, datastoreFileIdentifier) }
    }
    fun <T: ListenableWorker> onUpdate(context: Context, datastoreFileIdentifier: String, workerClass: Class<T>, widgetClass: Class<out GlanceAppWidget>, stateDefinition: GlanceStateDefinition<BaseWidgetState>, getDefaultDatastore: (Context) -> DataStore<BaseWidgetState>){
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            val glanceIds = GlanceAppWidgetManager(context).getGlanceIds(widgetClass)
            glanceIds.forEach{id ->
                val state = getAppWidgetState(context, stateDefinition, id);
                if(!state.deactivated){
                    BaseWorkManagerRepository(context).runWidgetWorkerNowIfNotRunning(datastoreFileIdentifier, context, id, workerClass)
                    // SET NEW WIDGET WITH DEFAULTS

                    if(!state.initialized){
                        val defaultState = getDefaultDatastore(context).data.first()
                        updateAppWidgetState(context, stateDefinition, id){ _ -> defaultState.copy(initialized = true) }
                        widgetClass.getDeclaredConstructor().newInstance().update(context,id)
                    }
                }
            }
        }
    }
}