package com.example.onenzdataliteandroiddemo.model

import com.example.onenzdataliteandroiddemo.helper.TimeHelper
import kotlinx.serialization.Serializable



@Serializable
data class Score(
    val warriors: Int,
    val titans: Int
)

@Serializable
data class ScoreEntry(
    val half: Int,
    val remainingTimeInHalf: Int,
    val score: Score
) {
    val remainingTimeInHalfFormatted: String
        get() = if (remainingTimeInHalf == 0 && half == 2) {
            "FINAL"
        } else {
            "H$half - ${TimeHelper.formatSeconds(remainingTimeInHalf)}"
        }
}
