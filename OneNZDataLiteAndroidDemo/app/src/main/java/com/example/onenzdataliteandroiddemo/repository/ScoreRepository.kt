package com.example.onenzdataliteandroiddemo.repository

import com.example.onenzdataliteandroiddemo.model.ScoreEntry


interface ScoreRepository {
    suspend fun requestScore(): ScoreEntry

}