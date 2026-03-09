package net.bobdb.endnotetool

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

object ApiClient {
    private val client = OkHttpClient()
    private const val BASE_URL = "http://10.0.2.2:8080"

    suspend fun getTodo(): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val request = Request.Builder()
                .url("$BASE_URL/endnote/random-todo")
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) error("HTTP ${response.code}")
                response.body?.string() ?: error("Empty response")
            }
        }
    }
}
