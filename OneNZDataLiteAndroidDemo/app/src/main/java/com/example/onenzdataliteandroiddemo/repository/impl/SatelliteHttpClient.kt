package com.example.onenzdataliteandroiddemo.repository.impl

import android.content.Context
import android.net.*
import com.example.onenzdataliteandroiddemo.NetworkMonitor
import com.example.onenzdataliteandroiddemo.model.Connectivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SatelliteHttpClient @Inject constructor(
    private val client: OkHttpClient,
    private val networkMonitor: NetworkMonitor
) {
    suspend fun execute(request: Request): Response = withContext(Dispatchers.IO) {
        client.newCall(request).execute()
    }

}
