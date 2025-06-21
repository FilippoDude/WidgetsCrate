package com.filippodude.widgets_crate.widgets.general_poll.api
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import okhttp3.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class ClientData(
    val poll: String,
)

data class ServerData(
    val firstAnswerPercentage: Int,
    val secondAnswerPercentage: Int,
)

class GeneralPollApiClient {

    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    interface DataCallback {
        fun onDataFetched(serverData: ServerData?)
    }

    fun getDataOfServer(clientData: ClientData, callback: DataCallback) {
        val jsonSendAdapter = moshi.adapter(ClientData::class.java)
        val requestBody = jsonSendAdapter.toJson(clientData).toRequestBody("application/json; charset=utf-8".toMediaType())
        val request = Request.Builder().url(WidgetData.POLL_PERCENTAGES_API).post(requestBody).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback.onDataFetched(null)
            }

            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    val responseBody = response.body?.string()
                    if (responseBody != null) {
                        val jsonResponseAdapter = moshi.adapter(ServerData::class.java)
                        val parsedBody = jsonResponseAdapter.fromJson(responseBody)
                        if (parsedBody != null) {
                            callback.onDataFetched(parsedBody)
                        } else {
                            callback.onDataFetched(null)
                        }
                    } else {
                        callback.onDataFetched(null)
                    }
                } else {
                    callback.onDataFetched(null)
                }
            }
        })
    }
}
