package com.example.onenzdataliteandroiddemo.view
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onenzdataliteandroiddemo.R
import com.example.onenzdataliteandroiddemo.model.Connectivity
import com.example.onenzdataliteandroiddemo.model.ContentUIState

@Composable
fun HighlightsContainerView(
    uiState: ContentUIState,
    onPlayVideo: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(width = 280.dp, height = 180.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.Black.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.connectivity == Connectivity.None ->
                HighlightsText("No network. Try again later.")
            uiState.connectivity == Connectivity.Limited ->
                HighlightsText("Highlights unavailable under limited network conditions.")
            uiState.playingVideo ->
                HighlightsText("Highlights coming before 2026 season!\n\nRefresh the score to reset.")
            else -> {
                Image(
                    painter = painterResource(R.drawable.highlights_snapshot),
                    contentDescription = "Highlights",
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                        .clickable { onPlayVideo() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_play),
                        contentDescription = "Play",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun HighlightsText(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(8.dp)
    )
}
