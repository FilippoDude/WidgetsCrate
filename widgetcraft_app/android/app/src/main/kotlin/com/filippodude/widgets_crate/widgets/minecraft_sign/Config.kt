package com.filippodude.widgets_crate.widgets.minecraft_sign
import android.content.Context
import androidx.datastore.core.DataStore
import com.filippodude.widgets_crate.widgets.base.BaseDefaultDatastoreRepository
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.MinecraftSignWidgetState
import com.filippodude.widgets_crate.widgets.MinecraftTimeWidgetState
import io.flutter.plugin.common.MethodCall

typealias WidgetInnerState = MinecraftSignWidgetState

fun getInnerState(state: BaseWidgetState): WidgetInnerState{ return state.innerState as? WidgetInnerState ?: WidgetData.DEFAULT_STATE.innerState as WidgetInnerState }
fun getDefaultDatastore(context: Context) : DataStore<BaseWidgetState>{return BaseDefaultDatastoreRepository.getInstance(context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetData.DEFAULT_STATE, BaseWidgetState.serializer()).dataStore}

object WidgetData{
    // General
    const val CHANNEL_IDENTIFIER = "com.filippodude.widgets_crate.widgets/minecraft_sign"
    const val DATASTORE_FILE_IDENTIFIER = "MINECRAFT_SIGN_WIDGET_"

    // Default Widget State
    val DEFAULT_STATE = BaseWidgetState(
        false,
        false,
        false,
        WidgetInnerState(
            backgroundId = 0,
            row1 = "",
            row2 = "",
            row3 = "",
            row4 = "",
            rowsNumber = 0
        )
    )

    object ChannelKeys{
        const val BACKGROUND_ID = "background_id"
        const val ROW_1 = "row_1"
        const val ROW_2 = "row_2"
        const val ROW_3 = "row_3"
        const val ROW_4 = "row_4"
        const val ROWS_NUMBER = "rows_number"
    }
}

fun stateToChannelArguments(state: BaseWidgetState): Map<String, Any> {
    return mapOf(
        WidgetData.ChannelKeys.BACKGROUND_ID to getInnerState(state).backgroundId,
        WidgetData.ChannelKeys.ROW_1 to getInnerState(state).row1,
        WidgetData.ChannelKeys.ROW_2 to getInnerState(state).row2,
        WidgetData.ChannelKeys.ROW_3 to getInnerState(state).row3,
        WidgetData.ChannelKeys.ROW_4 to getInnerState(state).row4,
        WidgetData.ChannelKeys.ROWS_NUMBER to getInnerState(state).rowsNumber,

    )
}
fun channelArgumentsToState(call: MethodCall, state: BaseWidgetState): BaseWidgetState{
    val backgroundId = call.argument<Int>(WidgetData.ChannelKeys.BACKGROUND_ID)
    val row1 = call.argument<String>(WidgetData.ChannelKeys.ROW_1)
    val row2 = call.argument<String>(WidgetData.ChannelKeys.ROW_2)
    val row3 = call.argument<String>(WidgetData.ChannelKeys.ROW_3)
    val row4 = call.argument<String>(WidgetData.ChannelKeys.ROW_4)
    val rowsNumber = call.argument<Int>(WidgetData.ChannelKeys.ROWS_NUMBER)

    return state.copy(
        innerState = getInnerState(state).copy(
            backgroundId = backgroundId ?: getInnerState(state).backgroundId,
            row1 = row1 ?: getInnerState(state).row1,
            row2 = row2 ?: getInnerState(state).row2,
            row3 = row3 ?: getInnerState(state).row3,
            row4 = row4 ?: getInnerState(state).row4,
            rowsNumber = rowsNumber ?: getInnerState(state).rowsNumber,

        )
    )
}
