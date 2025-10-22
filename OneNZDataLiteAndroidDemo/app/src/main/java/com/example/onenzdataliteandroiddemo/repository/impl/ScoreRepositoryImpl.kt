package com.example.onenzdataliteandroiddemo.repository.impl


import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.os.Handler
import android.os.HandlerThread
import com.example.onenzdataliteandroiddemo.model.ScoreEntry
import com.example.onenzdataliteandroiddemo.repository.ScoreRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.Request
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScoreRepositoryImpl @Inject constructor(
    private val satelliteHttpClient: SatelliteHttpClient,
    private val context: Context
) : ScoreRepository {
    private var scoreIndex = 0


    override suspend fun requestScore(): ScoreEntry = withContext(Dispatchers.IO) {
        val url = "https://assets.smudge.com/warriors-score.json"
        val request = Request.Builder()
            .url(url)
            .get()
            .build()

         satelliteHttpClient.execute(request).use { response ->

            if (!response.isSuccessful) {
                throw IllegalStateException("HTTP error: ${response.code}")
            }

            val body = response.body?.string() ?: throw IllegalStateException("Empty response body")
            println("Received JSON: $body")

            val scoreEntries: List<ScoreEntry> = Json.decodeFromString(body)


            var nextScoreIndex = scoreIndex

            if (nextScoreIndex < scoreEntries.size) {
                scoreIndex += 1
            } else {
                // Reset to final score
                nextScoreIndex = scoreEntries.size - 1
            }

            return@withContext scoreEntries[nextScoreIndex]
        }
    }
}