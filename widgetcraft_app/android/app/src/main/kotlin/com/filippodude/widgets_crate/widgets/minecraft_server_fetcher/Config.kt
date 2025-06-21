package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher
import android.content.Context
import androidx.datastore.core.DataStore
import com.filippodude.widgets_crate.DEVELOPMENT_MODE
import com.filippodude.widgets_crate.widgets.base.BaseDefaultDatastoreRepository
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.MinecraftServerFetcherWidgetState
import io.flutter.plugin.common.MethodCall
import kotlin.Int

typealias WidgetInnerState = MinecraftServerFetcherWidgetState

fun getInnerState(state: BaseWidgetState): WidgetInnerState{ return state.innerState as? WidgetInnerState ?: WidgetData.DEFAULT_STATE.innerState as WidgetInnerState }
fun getDefaultDatastore(context: Context) : DataStore<BaseWidgetState>{return BaseDefaultDatastoreRepository.getInstance(context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetData.DEFAULT_STATE, BaseWidgetState.serializer()).dataStore}

object WidgetData{
    // General
    const val CHANNEL_IDENTIFIER = "com.filippodude.widgets_crate.widgets/minecraft_server_fetcher"
    const val DATASTORE_FILE_IDENTIFIER = "MINECRAFT_SERVER_FETCHER_WIDGET_"
    val SERVER_INFO_API = if(DEVELOPMENT_MODE) "https://privatetesting.filippodude.cc/widgets/minecraft" else "https://widgetcraftappapi.filippodude.cc/widgets/minecraft"

    // Default Widget State
    val DEFAULT_STATE = BaseWidgetState(
        false,
        false,
        false,
        MinecraftServerFetcherWidgetState(
            updateTime = 3600,
            backgroundId = 0,
            serverIp = "",
            serverPort = "",
            serverDescription = "",
            serverVersion = "",
            playersNumber = 0,
            playerMaxNumber = 0,
            lastUpdateTime = "",
            old = false,
            serverIcon = ""
        )
    )

    object ChannelKeys{
        const val BACKGROUND_ID = "background_id"
        const val UPDATE_TIME = "update_time"
        const val SERVER_IP = "server_ip"
        const val SERVER_PORT = "server_port"

    }
}

fun stateToChannelArguments(state: BaseWidgetState): Map<String, Any> {
    return mapOf(
        WidgetData.ChannelKeys.BACKGROUND_ID to getInnerState(state).backgroundId,
        WidgetData.ChannelKeys.UPDATE_TIME to getInnerState(state).updateTime,
        WidgetData.ChannelKeys.SERVER_IP to getInnerState(state).serverIp,
        WidgetData.ChannelKeys.SERVER_PORT to getInnerState(state).serverPort
    )
}
fun channelArgumentsToState(call: MethodCall, state: BaseWidgetState): BaseWidgetState{
    val backgroundId = call.argument<Int>(WidgetData.ChannelKeys.BACKGROUND_ID)
    val updateTime = call.argument<Int>(WidgetData.ChannelKeys.UPDATE_TIME)
    val serverIp = call.argument<String>(WidgetData.ChannelKeys.SERVER_IP)
    val serverPort = call.argument<String>(WidgetData.ChannelKeys.SERVER_PORT)

    return state.copy(
        innerState = getInnerState(state).copy(
            backgroundId = backgroundId ?: getInnerState(state).backgroundId,
            updateTime = updateTime ?: getInnerState(state).updateTime,
            serverPort = serverPort ?: getInnerState(state).serverPort,
            serverIp = serverIp ?: getInnerState(state).serverIp,
        )
    )
}
