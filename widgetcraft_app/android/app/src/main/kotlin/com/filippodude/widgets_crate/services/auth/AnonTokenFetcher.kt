package com.filippodude.widgets_crate.services.auth
import com.filippodude.widgets_crate.ApiEndpoints
import okhttp3.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class ServerData(
    val uid: String,
    val token: String,
)

class AnonTokenFetcherApiClient {
    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    interface DataCallback {
        fun onDataFetched(serverData: ServerData?)
    }

    fun getDataOfServer( callback: DataCallback) {
        val request = Request.Builder().url(ApiEndpoints.ANON_TOKEN_FETCHER_URL).get().build()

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
