package com.filippodude.widgets_crate.widgets.general_poll.widget1

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.Data
import com.filippodude.widgets_crate.services.auth.AuthService
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.WidgetInnerState
import com.filippodude.widgets_crate.widgets.general_poll.api.ClientData
import com.filippodude.widgets_crate.widgets.general_poll.api.ServerData
import com.filippodude.widgets_crate.widgets.general_poll.api.GeneralPollApiClient
import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseCalls
import com.filippodude.widgets_crate.widgets.general_poll.scheduledWorker.WidgetUpdateWorker
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlin.collections.get

class UpdateCallback : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        actionParameters: ActionParameters
    ) {
        val workDataBuilder = Data.Builder()
        val switchPageKey = "switchPage"
        val switchPage = actionParameters[ActionParameters.Key<Boolean>(switchPageKey)]
        if(switchPage != null) workDataBuilder.putBoolean(switchPageKey, switchPage)
        val voteKey = "vote"
        val vote = actionParameters[ActionParameters.Key<Int>(voteKey)]
        if(vote != null) workDataBuilder.putInt(voteKey, vote)
        BaseWorkManagerRepository(context).runWidgetWorkerNow(
            WidgetData.DATASTORE_FILE_IDENTIFIER,
            context,
            glanceId,
            WidgetUpdateWorker::class.java,
            customInputDataBuilder = workDataBuilder
        )
    }
}
