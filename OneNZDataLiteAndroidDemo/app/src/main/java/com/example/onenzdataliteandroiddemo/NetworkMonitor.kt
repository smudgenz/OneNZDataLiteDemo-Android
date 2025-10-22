package com.example.onenzdataliteandroiddemo

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkCapabilities.NET_CAPABILITY_INTERNET
import android.net.NetworkCapabilities.NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED
import android.net.NetworkRequest
import android.os.Handler
import android.os.HandlerThread
import com.example.onenzdataliteandroiddemo.model.Connectivity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NetworkMonitor @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val handlerThread = HandlerThread("SatelliteNetworkMonitor").apply { start() }
    private val handler = Handler(handlerThread.looper)

    val networkStatus: Flow<Connectivity> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onLost(network: Network) {
                trySend(Connectivity.None)
            }

            override fun onCapabilitiesChanged(
                network: Network,
                nc: NetworkCapabilities
            ) {

                val connectivity = getConnectivityStatus(nc)

                trySend(connectivity)
            }
        }

        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .removeCapability(NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED)
            .build()

        connectivityManager.registerBestMatchingNetworkCallback(request, callback, handler)

        trySend(getCurrentConnectivity())

        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
            handlerThread.quitSafely()
        }
    }.distinctUntilChanged()

    private fun getConnectivityStatus(nc: NetworkCapabilities): Connectivity {
        val hasInternet = nc.hasCapability(NET_CAPABILITY_INTERNET)
        val isValidated = nc.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        val hasSatellite =
            !nc.hasCapability(NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED)
                    || nc.hasTransport(NetworkCapabilities.TRANSPORT_SATELLITE)

        val connectivity = when {
            hasInternet && isValidated -> Connectivity.Full
            hasSatellite -> Connectivity.Limited
            else -> Connectivity.None
        }
        return connectivity
    }

    private fun getCurrentConnectivity(): Connectivity {
        val network = connectivityManager.activeNetwork ?: return Connectivity.None
        val nc = connectivityManager.getNetworkCapabilities(network) ?: return Connectivity.None
        return  getConnectivityStatus(nc)
    }


}
