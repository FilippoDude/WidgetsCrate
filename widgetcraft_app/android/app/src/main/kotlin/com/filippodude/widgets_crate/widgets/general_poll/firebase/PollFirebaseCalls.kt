package com.filippodude.widgets_crate.widgets.general_poll.firebase

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

object PollFirebaseCalls{
    suspend fun getLatestPoll(db: FirebaseFirestore): List<String>? {
        return try {
            val documents = db.collection("polls")
                .orderBy("creationDate", Query.Direction.DESCENDING)
                .limit(1)
                .get()
                .await()

            if (documents.isEmpty) {
                null // No poll found
            } else {
                val doc = documents.documents[0]
                val question = doc.getString("question")
                val pollId = doc.id
                if(question != null) listOf(pollId, question) else null
            }
        } catch (e: Exception) {
            Log.e("Poll", "Failed to fetch latest poll", e)
            null
        }
    }

}