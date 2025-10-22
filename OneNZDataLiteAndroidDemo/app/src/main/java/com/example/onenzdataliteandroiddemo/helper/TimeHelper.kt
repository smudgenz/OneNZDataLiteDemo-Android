package com.example.onenzdataliteandroiddemo.helper

object TimeHelper {

    // Format seconds into MM:SS format
    fun formatSeconds(seconds: Int): String {
        val minutes = seconds / 60
        val remainingSeconds = seconds % 60
        return String.format("%02d:%02d", minutes, remainingSeconds)
    }
}