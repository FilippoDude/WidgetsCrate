package com.filippodude.widgets_crate.services.firebaseMessaging
import android.annotation.SuppressLint
import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseMessaging

class ThisFirebaseMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        Log.d("MESSAGING SERVICE", message.toString())
        if(message.data.isNotEmpty()){
            val topic = message.data["topic"]
            when (topic) {
                FirebaseMessagingTopicsHandler.Topics.GENERAL_POLL.identifier -> FirebaseMessagingTopicsHandler.Topics.GENERAL_POLL.handleData(applicationContext)
                else -> Log.w("FCM", "Unknown topic or missing topic key")
            }
        }
        super.onMessageReceived(message)
    }
}