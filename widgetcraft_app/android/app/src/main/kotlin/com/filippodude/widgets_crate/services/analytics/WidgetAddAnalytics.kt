package com.filippodude.widgets_crate.services.analytics

import android.util.Log
import com.filippodude.widgets_crate.ApiEndpoints
import com.filippodude.widgets_crate.auth
import com.filippodude.widgets_crate.services.auth.AuthService
import com.google.firebase.auth.FirebaseUser
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import java.io.IOException


object WidgetAddAnalytics {

    enum class WidgetType() {
        MINECRAFT,
        SIGN;
    }

    data class ClientData(
        var widget: WidgetType
    )

    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    fun sendAnalytic(clientData: ClientData) {
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            try {
                val user = AuthService.getUser()
                if (user != null) {

                    // Suspend until token is ready
                    val tokenResult = user.getIdToken(false).await()
                    val token = tokenResult.token


                    // Continue sending analytics
                    val jsonSendAdapter = moshi.adapter(ClientData::class.java)
                    val requestBody = jsonSendAdapter.toJson(clientData)
                        .toRequestBody("application/json; charset=utf-8".toMediaType())
                    val request = Request.Builder()
                        .url(ApiEndpoints.WIDGET_ADD_ANALYTICS_URL)
                        .header("auth_token", token ?: "")
                        .post(requestBody)
                        .build()

                    client.newCall(request).enqueue(object : Callback {
                        override fun onFailure(call: Call, e: IOException) { }
                        override fun onResponse(call: Call, response: Response) { }
                    })
                }
            } catch (e: Exception) {
                Log.e("Analytics", "ERROR: ", e)
            }
        }
    }
}