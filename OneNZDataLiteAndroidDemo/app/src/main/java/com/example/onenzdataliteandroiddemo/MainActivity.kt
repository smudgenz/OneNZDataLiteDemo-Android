package com.example.onenzdataliteandroiddemo

import ContentView
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.onenzdataliteandroiddemo.ui.theme.OneNZDataLiteAndroidDemoTheme
import com.example.onenzdataliteandroiddemo.viewmodel.ContentViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OneNZDataLiteAndroidDemoTheme {
                    ContentScreen()

            }
        }
    }
}

@Composable
fun ContentScreen(viewModel: ContentViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    // Trigger refresh once when screen appears
    LaunchedEffect(Unit) {
        viewModel.setPlayingVideo(false)
        viewModel.refreshScores()
    }
    ContentView(
        uiState = state,
        onRefresh = {
            viewModel.setPlayingVideo(false)
            viewModel.refreshScores()
        },
        onPlayVideo = { viewModel.setPlayingVideo(true) }
    )
}

@Preview(showBackground = true)
@Composable
fun ContentScreenPreview() {
    OneNZDataLiteAndroidDemoTheme {
        ContentScreen()
    }
}