package com.filippodude.widgets_crate.widgets.copyclipboard.api
import android.util.Log
import okhttp3.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class ClientData(
    val clipboardText: String,
)


class ClipboardClient {
    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()


    fun sendToServer(clientData: ClientData) {
        val jsonSendAdapter = moshi.adapter(ClientData::class.java)
        val requestBody = jsonSendAdapter.toJson(clientData).toRequestBody("application/json; charset=utf-8".toMediaType())
        val request = Request.Builder().url("https://test2133123.free.beeceptor.com").post(requestBody).build()
        Log.d("SHOULD BE SENT AT THIS POINT", clientData.toString())

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
            }

            override fun onResponse(call: Call, response: Response) {
            }
        })
    }
}
