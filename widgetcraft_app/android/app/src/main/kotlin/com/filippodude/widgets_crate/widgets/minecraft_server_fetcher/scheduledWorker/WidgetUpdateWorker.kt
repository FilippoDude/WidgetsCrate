package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.scheduledWorker

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1.Widget1
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetInnerState
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.api.ClientData
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.api.MinecraftApiClient
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.api.ServerData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
                CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
                    updateAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition){ prev -> prev.copy(loading = true) }
                    Widget1().update(applicationContext, glanceId)
                    var state = getAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition).copy()
                    val innerState = state.innerState as WidgetInnerState
                    MinecraftApiClient().getDataOfServer(
                        ClientData(
                            serverIp = innerState.serverIp,
                            serverPort = innerState.serverPort
                        ),
                        object : MinecraftApiClient.DataCallback {
                            override fun onDataFetched(serverData: ServerData?) {
                                CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
                                    if (serverData != null) {
                                        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
                                        val currentTime: String = sdf.format(Date())
                                        updateAppWidgetState(
                                            applicationContext,
                                            Widget1().stateDefinition,
                                            glanceId
                                        ) { prevState ->
                                            val innerState = prevState.innerState as WidgetInnerState
                                            prevState.copy(
                                                innerState = innerState.copy(
                                                    playersNumber = serverData.serverPlayers.toInt(),
                                                    playerMaxNumber = serverData.serverMaxPlayers.toInt(),
                                                    serverVersion = serverData.serverVersion,
                                                    serverDescription = serverData.serverDescription,
                                                    serverIcon = serverData.serverIconBase64,
                                                    lastUpdateTime = currentTime,
                                                    old = false
                                                )
                                            )
                                        }
                                    } else {
                                        updateAppWidgetState(
                                            applicationContext,
                                            Widget1().stateDefinition,
                                            glanceId
                                        ) { prevState ->
                                            val innerState = prevState.innerState as WidgetInnerState
                                            prevState.copy(
                                                innerState = innerState.copy(
                                                    old = true
                                                )
                                            )
                                        }
                                    }
                                    updateAppWidgetState(
                                        applicationContext,
                                        Widget1().stateDefinition,
                                        glanceId
                                    ) { prevState ->
                                        prevState.copy(
                                            loading = false
                                        )
                                    }
                                    Widget1().update(applicationContext, glanceId)

                                }
                            }
                        }
                    )
                }
                Widget1().update(applicationContext, glanceId)
                var state = getAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition).copy()
                val innerState = state.innerState as WidgetInnerState
                BaseWorkManagerRepository(applicationContext).scheduleWidgetWorker(WidgetData.DATASTORE_FILE_IDENTIFIER, applicationContext, innerState.updateTime.toLong(), glanceId, WidgetUpdateWorker::class.java)

            }
        } catch (e: Exception){
            null
        }
        return Result.success()
    }
}

