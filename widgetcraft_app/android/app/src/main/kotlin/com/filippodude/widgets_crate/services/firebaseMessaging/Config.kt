package com.filippodude.widgets_crate.services.firebaseMessaging

import android.content.Context
import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseMessaging

data class TopicHandler(
    val identifier: String,
    val handleData: (context: Context) -> Unit
)

object FirebaseMessagingTopicsHandler{
    object Topics {
        val GENERAL_POLL = TopicHandler(
            identifier = "general_poll_widget",
            handleData = {context: Context -> PollFirebaseMessaging.handleData(context) }
        )
    }
}