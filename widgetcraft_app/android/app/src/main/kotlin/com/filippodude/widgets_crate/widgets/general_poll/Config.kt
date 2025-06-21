package com.filippodude.widgets_crate.widgets.general_poll
import android.content.Context
import androidx.datastore.core.DataStore
import com.filippodude.widgets_crate.DEVELOPMENT_MODE
import com.filippodude.widgets_crate.services.firebaseMessaging.FirebaseMessagingTopicsHandler
import com.filippodude.widgets_crate.widgets.base.BaseDefaultDatastoreRepository
import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.widgets.GeneralPollWidgetState
import io.flutter.plugin.common.MethodCall

typealias WidgetInnerState = GeneralPollWidgetState

fun getInnerState(state: BaseWidgetState): WidgetInnerState{ return state.innerState as? WidgetInnerState ?: WidgetData.DEFAULT_STATE.innerState as WidgetInnerState }
fun getDefaultDatastore(context: Context) : DataStore<BaseWidgetState>{return BaseDefaultDatastoreRepository.getInstance(context, WidgetData.DATASTORE_FILE_IDENTIFIER, WidgetData.DEFAULT_STATE, BaseWidgetState.serializer()).dataStore}

object WidgetData{
    // General
    const val CHANNEL_IDENTIFIER = "com.filippodude.widgets_crate.widgets/poll"
    const val DATASTORE_FILE_IDENTIFIER = "GENERAL_POLL_WIDGET_"
    val POLL_PERCENTAGES_API = if (DEVELOPMENT_MODE) "https://privatetesting.filippodude.cc/widgets/poll" else "https://widgetcraftappapi.filippodude.cc/widgets/poll"
    val FIREBASE_MESSAGING_TOPIC = FirebaseMessagingTopicsHandler.Topics.GENERAL_POLL

    // Default Widget State
    val DEFAULT_STATE = BaseWidgetState(
        false,
        false,
        false,
        WidgetInnerState()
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
