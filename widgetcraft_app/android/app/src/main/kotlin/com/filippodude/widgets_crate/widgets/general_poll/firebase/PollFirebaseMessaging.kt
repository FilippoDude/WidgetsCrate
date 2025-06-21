package com.filippodude.widgets_crate.widgets.general_poll.firebase

import android.content.Context
import android.util.Log
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.actionRunCallback
import com.filippodude.widgets_crate.services.firebaseMessaging.FirebaseMessagingTopicsHandler
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.scheduledWorker.WidgetUpdateWorker
import com.filippodude.widgets_crate.widgets.general_poll.widget1.UpdateCallback
import com.filippodude.widgets_crate.widgets.general_poll.widget1.Widget1
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

object PollFirebaseMessaging {
    fun subscribeToTopic() {
        FirebaseMessaging.getInstance().subscribeToTopic(WidgetData.FIREBASE_MESSAGING_TOPIC.identifier)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("FCM", "Subscribed to Poll topic successfully")
                } else {
                    Log.e("FCM", "Failed to subscribe to topic", task.exception)
                }
            }
    }
    fun handleData(context: Context) {
        Log.d("POLL MESSAGING HANDLE DATA", "Called!")
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            val manager = GlanceAppWidgetManager(context)
            val glanceIds = manager.getGlanceIds(Widget1::class.java)
            for (id in glanceIds) {
                Widget1().update(context, id)
                BaseWorkManagerRepository(context).runWidgetWorkerNow(
                    WidgetData.DATASTORE_FILE_IDENTIFIER,
                    context,
                    id,
                    WidgetUpdateWorker::class.java,
                )
            }
        }
    }
}