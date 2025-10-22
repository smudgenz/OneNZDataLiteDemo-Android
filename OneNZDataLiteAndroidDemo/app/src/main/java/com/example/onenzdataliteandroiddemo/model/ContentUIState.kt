package com.example.onenzdataliteandroiddemo.model

import com.example.onenzdataliteandroiddemo.R

data class ContentUIState(
    val warriorsScore: Int = 0,
    val titansScore: Int = 0,
    val remainingTimeInHalfFormatted: String = "00:00",
    val connectivity: Connectivity = Connectivity.None,
    val playingVideo: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

enum class Connectivity(val description: String) {
    None("Connection: None"),
    Limited("Connection: Limited"),
    Full("Connection: Stable");

    val iconRes: Int
        get() = when (this) {
            None -> R.drawable.offline
            Limited -> R.drawable.limited
            Full -> R.drawable.online
        }
}
