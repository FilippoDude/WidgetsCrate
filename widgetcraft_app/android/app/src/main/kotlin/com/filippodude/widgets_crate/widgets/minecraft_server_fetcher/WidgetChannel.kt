package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher

import android.content.Context
import com.filippodude.widgets_crate.services.analytics.WidgetAddAnalytics
import com.filippodude.widgets_crate.widgets.base.BaseWidgetChannel
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.scheduledWorker.WidgetUpdateWorker
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1.Widget1
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1.Widget1Receiver
import io.flutter.plugin.common.BinaryMessenger
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// FLUTTER -> ANDROID CHANNEL
// THIS INITIALIZED THE DATA (BEFORE ALL EMPTY)
class WidgetChannel(messenger: BinaryMessenger, private val context: Context) {
    private val channel = MethodChannel(messenger, WidgetData.CHANNEL_IDENTIFIER)
    init {
        channel.setMethodCallHandler { call: MethodCall, result: MethodChannel.Result ->
            when (call.method) {
                "updateWidgetsDefaults" -> { CoroutineScope(SupervisorJob() + Dispatchers.Default).launch { getDefaultDatastore(context).updateData { prev -> channelArgumentsToState(call, prev) } } }
                "getWidgetsDefaults" -> { CoroutineScope(SupervisorJob() + Dispatchers.Default).launch { withContext(Dispatchers.Main) {result.success(stateToChannelArguments(getDefaultDatastore(context).data.first()))} } }
                "updateWidget" -> { BaseWidgetChannel.updateWidget(call, context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetUpdateWorker::class.java, Widget1().stateDefinition, Widget1(), ::channelArgumentsToState); result.success(null) }
                "getWidgetData" -> { CoroutineScope(SupervisorJob() + Dispatchers.Default).launch { BaseWidgetChannel.getWidgetStateFromId(call, context, Widget1().stateDefinition)?.let { result.success(stateToChannelArguments(it)) } ?: result.success(null) } }
                "addWidget" -> {
                    BaseWidgetChannel.addWidget(receiver = Widget1Receiver::class.java, context = context);
                    result.success(null);
                    WidgetAddAnalytics.sendAnalytic(WidgetAddAnalytics.ClientData(widget = WidgetAddAnalytics.WidgetType.MINECRAFT))
                }
                "getCurrentWidgets" -> { CoroutineScope(SupervisorJob() + Dispatchers.Default).launch { result.success(BaseWidgetChannel.getCurrentWidgets(context, Widget1::class.java, Widget1().stateDefinition)) } }
                "deactivateWidget" -> { BaseWidgetChannel.deactivateWidget(call, context, Widget1().stateDefinition, Widget1()); result.success(null) }
            }
        }
    }
}
