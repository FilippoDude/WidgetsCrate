package com.filippodude.widgets_crate.widgets.general_poll.widget1

import android.content.Context
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import com.filippodude.widgets_crate.widgets.base.BaseWorkManagerRepository
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.WidgetInnerState
import com.filippodude.widgets_crate.widgets.general_poll.api.ClientData
import com.filippodude.widgets_crate.widgets.general_poll.api.GeneralPollApiClient
import com.filippodude.widgets_crate.widgets.general_poll.api.ServerData
import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseCalls
import com.filippodude.widgets_crate.widgets.general_poll.scheduledWorker.WidgetUpdateWorker
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class UpdateCallback : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        actionParameters: ActionParameters
    ) {
        val switchPageKey = ActionParameters.Key<Boolean>("switchPage")
        val switchPage = actionParameters[switchPageKey]
        var state = getAppWidgetState(context = context, glanceId = glanceId, definition = Widget1().stateDefinition).copy()
        val innerState = state.innerState as WidgetInnerState
        if(switchPage == true){
            updateAppWidgetState(context = context, glanceId = glanceId, definition = Widget1().stateDefinition) {
                prev -> prev.copy(
                    innerState = innerState.copy(
                        votingPage = !innerState.votingPage
                    )
                )
            }
            Widget1().update(context, glanceId)
            return
        }

        val voteKey = ActionParameters.Key<Int>("vote")
        val vote = actionParameters[voteKey]

        val db = FirebaseFirestore.getInstance()

        updateAppWidgetState(context = context, glanceId = glanceId, definition = Widget1().stateDefinition) {
                prev -> prev.copy(
                loading = true
            )
        }
        Widget1().update(context, glanceId)

        var pollId = innerState.currentPollId
        var votedOption = innerState.votedOptionOnCurrent
        var firstAnswerPercentage = innerState.firstAnswerPercentage
        var secondAnswerPercentage = innerState.secondAnswerPercentage

        // Make sure poll is the latest
        val latestPoll = PollFirebaseCalls.getLatestPoll(db)
        if(latestPoll != null){
            if(!latestPoll.equals(innerState.currentPollId)){
                pollId = latestPoll
                votedOption = -1
            }
        }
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
                        
                        if(!pollId.isEmpty() && votedOption == -1) {
                            try{
                                val auth = FirebaseAuth.getInstance()
                                val user = auth.signInAnonymously().await()
                                val actualUser = user.user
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

                        updateAppWidgetState(context = context, glanceId = glanceId, definition = Widget1().stateDefinition) {
                                prev -> prev.copy(
                            loading = false,
                            innerState = innerState.copy(
                                currentPollId = pollId,
                                votedOptionOnCurrent = votedOption,
                                firstAnswerPercentage = firstAnswerPercentage,
                                secondAnswerPercentage = secondAnswerPercentage
                            )
                        )
                        }

                        BaseWorkManagerRepository(context).runWidgetWorkerNow(WidgetData.DATASTORE_FILE_IDENTIFIER, context, glanceId, WidgetUpdateWorker::class.java)

                    }
                }
            }
        )
    }
}
