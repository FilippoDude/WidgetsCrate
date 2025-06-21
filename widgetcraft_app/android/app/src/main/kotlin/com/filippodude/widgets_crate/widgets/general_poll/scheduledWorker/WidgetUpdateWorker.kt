package com.filippodude.widgets_crate.widgets.general_poll.scheduledWorker

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.filippodude.widgets_crate.services.auth.AuthService
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.WidgetInnerState
import com.filippodude.widgets_crate.widgets.general_poll.api.ClientData
import com.filippodude.widgets_crate.widgets.general_poll.api.GeneralPollApiClient
import com.filippodude.widgets_crate.widgets.general_poll.api.ServerData
import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseCalls
import com.filippodude.widgets_crate.widgets.general_poll.widget1.Widget1
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlin.collections.get
import kotlin.text.set

private suspend fun handleSwitchPage(context: Context, glanceId: GlanceId, innerState: WidgetInnerState){
    updateAppWidgetState(context = context, glanceId = glanceId, definition = Widget1().stateDefinition) {
        prev -> prev.copy(
            innerState = innerState.copy(
                votingPage = !innerState.votingPage
            )
        )
    }
    Widget1().update(context, glanceId)
}


class WidgetUpdateWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    override suspend fun doWork(): Result {
        try{
            Log.d("POLL WIDGET WORKER", "WORKING!")
            val glanceIdHash = inputData.getInt("glance_id_hash", -1)
            val glanceIds = GlanceAppWidgetManager(applicationContext).getGlanceIds(Widget1::class.java)
            val glanceId = glanceIds.find { it.hashCode() == glanceIdHash }
            if(glanceId != null){

                Log.d("POLL WIDGET ACTION_CALLBACK", "Called!")
                var state = getAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition).copy()
                if(state.loading){Result.success()}
                // Params
                val switchPage = inputData.getBoolean("switchPage", false)
                val vote = inputData.getInt("vote", -1)
                // ------
                val innerState = state.innerState as WidgetInnerState
                if(switchPage){
                    handleSwitchPage(applicationContext, glanceId, innerState)
                    return Result.success()
                }

                // Poll api/firebase interactions
                updateAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition) {
                    prev -> prev.copy(loading = true)
                }
                Widget1().update(applicationContext, glanceId)
                val db = FirebaseFirestore.getInstance()
                var pollId = innerState.currentPollId
                var question = innerState.question
                var votedOption = innerState.votedOptionOnCurrent
                val latestPoll = PollFirebaseCalls.getLatestPoll(db)
                if(latestPoll != null){
                    if(latestPoll[0] != innerState.currentPollId){
                        pollId = latestPoll[0]
                        question = latestPoll[1]
                        votedOption = -1
                    }
                }
                if(!pollId.isEmpty() && votedOption == -1) {
                    try{
                        val actualUser = AuthService.getUser()
                        if(actualUser != null) {
                            if (vote == 0 || vote == 1) {
                                try {
                                    val doc = db.collection("polls").document(pollId).collection("votes").document(actualUser.uid)
                                    val snapshot = doc.get().await()
                                    if(!snapshot.exists()){
                                        doc.set(mapOf("vote" to vote)).await()
                                        votedOption = vote
                                        Log.d("POLL", "VOTED")
                                    }
                                } catch (e: Exception) {
                                    Log.e("UserCheck", "Failed to check or set user UID", e)
                                }
                            }
                        }
                    } catch (e: Exception) {
                        Log.e("UserCheck", "Failed to log in", e)
                    }
                }

                var firstAnswerPercentage = innerState.firstAnswerPercentage
                var secondAnswerPercentage = innerState.secondAnswerPercentage
                GeneralPollApiClient().getDataOfServer(
                    ClientData(
                        poll = pollId
                    ),
                    object : GeneralPollApiClient.DataCallback {
                        override fun onDataFetched(serverData: ServerData?) {
                            CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
                                Log.d("API", serverData.toString())
                                if (serverData != null) {
                                    Log.d("API2", serverData.firstAnswerPercentage.toInt().toString())
                                    firstAnswerPercentage = serverData.firstAnswerPercentage.toInt()
                                    secondAnswerPercentage = serverData.secondAnswerPercentage.toInt()
                                }
                                updateAppWidgetState(context = applicationContext, glanceId = glanceId, definition = Widget1().stateDefinition) {
                                    prev -> prev.copy(
                                        loading = false,
                                        innerState = innerState.copy(
                                            currentPollId = pollId,
                                            votedOptionOnCurrent = votedOption,
                                            firstAnswerPercentage = firstAnswerPercentage,
                                            secondAnswerPercentage = secondAnswerPercentage,
                                            question = question
                                        )
                                    )
                                }
                                Widget1().update(applicationContext, glanceId)
                                BaseWorkManagerRepository(applicationContext).scheduleWidgetWorker(WidgetData.DATASTORE_FILE_IDENTIFIER, applicationContext, 3600, glanceId, WidgetUpdateWorker::class.java)
                            }
                        }
                    }
                )
            }
        } catch (e: Exception){
            null
        }
        return Result.success()
    }
}

