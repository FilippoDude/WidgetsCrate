package com.filippodude.widgets_crate.widgets.minecraft_time
import android.content.Context
import androidx.datastore.core.DataStore
import com.filippodude.widgets_crate.widgets.base.BaseDefaultDatastoreRepository
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.MinecraftTimeWidgetState
import io.flutter.plugin.common.MethodCall

typealias WidgetInnerState = MinecraftTimeWidgetState

fun getInnerState(state: BaseWidgetState): WidgetInnerState{ return state.innerState as? WidgetInnerState ?: WidgetData.DEFAULT_STATE.innerState as WidgetInnerState }
fun getDefaultDatastore(context: Context) : DataStore<BaseWidgetState>{return BaseDefaultDatastoreRepository.getInstance(context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetData.DEFAULT_STATE, BaseWidgetState.serializer()).dataStore}

object WidgetData{
    // General
    const val CHANNEL_IDENTIFIER = "com.filippodude.widgets_crate.widgets/minecraft_time"
    const val DATASTORE_FILE_IDENTIFIER = "MINECRAFT_TIME_WIDGET_"

    // Default Widget State
    val DEFAULT_STATE = BaseWidgetState(
        false,
        false,
        false,
        MinecraftTimeWidgetState(
            backgroundId = 0
        )
    )

    object ChannelKeys{
        const val BACKGROUND_ID = "background_id"
    }
}

fun stateToChannelArguments(state: BaseWidgetState): Map<String, Any> {
    return mapOf(
        WidgetData.ChannelKeys.BACKGROUND_ID to getInnerState(state).backgroundId
    )
}
fun channelArgumentsToState(call: MethodCall, state: BaseWidgetState): BaseWidgetState{
    val backgroundId = call.argument<Int>(WidgetData.ChannelKeys.BACKGROUND_ID)
    return state.copy(
        innerState = getInnerState(state).copy(
            backgroundId = backgroundId ?: getInnerState(state).backgroundId
        )
    )
}
