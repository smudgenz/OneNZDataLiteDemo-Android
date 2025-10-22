package com.example.onenzdataliteandroiddemo.view
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.onenzdataliteandroiddemo.R
import com.example.onenzdataliteandroiddemo.viewmodel.ContentViewModel

@Composable
fun ScoreboardView( viewModel: ContentViewModel = hiltViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // UI rendering
    if (uiState.isLoading) {
        Text("Loading...")
    } else {
        Box(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .background(color = colorResource(R.color.score_background), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamScoreView("Warriors",uiState.warriorsScore, R.drawable.warriors_logo)
                TimeView(uiState.remainingTimeInHalfFormatted)
                TeamScoreView("Titans", uiState.titansScore, R.drawable.titans_logo)
            }
        }
    }
}

@Composable
fun TeamScoreView(name: String, score: Int, logoRes: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$score", fontSize = 40.sp, color = Color.Black)
        Image(
            painter = painterResource(logoRes),
            contentDescription = name,
            modifier = Modifier.size(50.dp)
        )
    }
}

@Composable
fun TimeView(time: String) {
    Box(
        modifier = Modifier
            .size(width = 130.dp, height = 40.dp)
            .background(Color.Gray.copy(alpha = 0.2f), shape = RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(time, color = Color.Black)
    }
}
