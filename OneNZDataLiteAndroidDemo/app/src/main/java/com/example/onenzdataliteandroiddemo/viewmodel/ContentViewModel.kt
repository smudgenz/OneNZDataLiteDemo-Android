package com.example.onenzdataliteandroiddemo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.onenzdataliteandroiddemo.NetworkMonitor
import com.example.onenzdataliteandroiddemo.model.Connectivity
import com.example.onenzdataliteandroiddemo.model.ContentUIState
import com.example.onenzdataliteandroiddemo.repository.ScoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContentViewModel @Inject constructor(
    private val networkMonitor: NetworkMonitor,
    private val repository: ScoreRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ContentUIState())
    val connection: StateFlow<Connectivity> =
        networkMonitor.networkStatus
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = Connectivity.None
            )

    // Build uiState that reacts automatically to isConnected
    val uiState: StateFlow<ContentUIState> =
        combine(_uiState, connection) { state, connectionStatus ->
            state.copy(
                connectivity = connectionStatus
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly, // always running
            initialValue = _uiState.value
        )


    fun refreshScores() {
        viewModelScope.launch {

            try {
                val scoreEntry = repository.requestScore()
                // Update scores randomly (replace with real API later)
                _uiState.update { state ->
                    state.copy(
                        warriorsScore = scoreEntry.score.warriors,
                        titansScore = scoreEntry.score.titans,
                        remainingTimeInHalfFormatted = scoreEntry.remainingTimeInHalfFormatted,
                        connectivity = Connectivity.Full,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
            }
        }
    }


    fun setPlayingVideo(playing: Boolean) {
        _uiState.update { it.copy(playingVideo = playing) }
    }
}
