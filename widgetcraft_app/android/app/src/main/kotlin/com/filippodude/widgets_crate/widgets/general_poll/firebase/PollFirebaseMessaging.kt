package com.filippodude.widgets_crate.widgets.general_poll.firebase

import android.util.Log
import androidx.glance.appwidget.action.actionRunCallback
import com.filippodude.widgets_crate.widgets.general_poll.widget1.UpdateCallback
import com.google.firebase.messaging.FirebaseMessaging

object PollFirebaseMessaging {
    fun subscribeToTopic() {
        FirebaseMessaging.getInstance().subscribeToTopic("general_poll_widget")
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("FCM", "Subscribed to Poll topic successfully")
                } else {
                    Log.e("FCM", "Failed to subscribe to topic", task.exception)
                }
            }
    }

    fun handleData() {
        actionRunCallback<UpdateCallback>()
    }
}