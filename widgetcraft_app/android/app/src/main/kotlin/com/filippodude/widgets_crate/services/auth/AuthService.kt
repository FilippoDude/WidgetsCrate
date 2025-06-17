package com.filippodude.widgets_crate.services.auth

import android.util.Log
import com.filippodude.widgets_crate.api.AnonTokenFetcherApiClient
import com.filippodude.widgets_crate.api.ClientData
import com.filippodude.widgets_crate.api.ServerData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.auth.User
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

object AuthService {
    suspend fun getUser(): FirebaseUser? {
        val auth = FirebaseAuth.getInstance()
        auth.currentUser?.let { return it }
        return try {
            val customToken = fetchCustomTokenFromApi()
            val result = auth.signInWithCustomToken(customToken).await()
            result.user
        } catch (e: Exception) {
            Log.e("Auth", "Failed to get or create Firebase user", e)
            null
        }
    }

    private suspend fun fetchCustomTokenFromApi(): String = suspendCoroutine { cont ->
        AnonTokenFetcherApiClient().getDataOfServer(
            ClientData(poll = "pollId"),
            object : AnonTokenFetcherApiClient.DataCallback {
                override fun onDataFetched(serverData: ServerData?) {
                    if (serverData != null) {
                        val token = serverData.token
                        cont.resume(token)
                    } else {
                        cont.resumeWithException(Exception("Server data is null"))
                    }
                }
            }
        )
    }
}