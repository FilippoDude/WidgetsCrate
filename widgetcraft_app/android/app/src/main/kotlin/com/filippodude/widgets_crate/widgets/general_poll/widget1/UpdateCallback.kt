package com.filippodude.widgets_crate.widgets.general_poll.widget1

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.work.Data
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.scheduledWorker.WidgetUpdateWorker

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
