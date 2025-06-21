package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.api
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetData
import okhttp3.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class ClientData(
    val serverIp: String,
    val serverPort: String
)

data class ServerData(
    val serverVersion: String,
    val serverPlayers: String,
    val serverMaxPlayers: String,
    val serverDescription: String,
    val serverIconBase64: String
)

class MinecraftApiClient {

    private val client = OkHttpClient()
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()

    interface DataCallback {
        fun onDataFetched(serverData: ServerData?)
    }

    fun getDataOfServer(clientData: ClientData, callback: DataCallback) {
        val jsonSendAdapter = moshi.adapter(ClientData::class.java)
        val requestBody = jsonSendAdapter.toJson(clientData).toRequestBody("application/json; charset=utf-8".toMediaType())
        val request = Request.Builder().url(WidgetData.SERVER_INFO_API).post(requestBody).build()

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

    /*interface SuccessfullPingCallback{
        fun successfullPing(ping: Boolean)
    }

    fun pingMinecraftServer(clientData: ClientData, callback: SuccessfullPingCallback) {
        val jsonSendAdapter = moshi.adapter(ClientData::class.java)
        val requestBody = jsonSendAdapter.toJson(clientData).toRequestBody("application/json; charset=utf-8".toMediaType())
        val request = Request.Builder().url("https://privatetesting.filippodude.cc/widgets/minecraft_ping").post(requestBody).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback.successfullPing(false)
            }
            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    callback.successfullPing(true)
                } else {
                    callback.successfullPing(false)
                }
            }
        })
    }*/
}
