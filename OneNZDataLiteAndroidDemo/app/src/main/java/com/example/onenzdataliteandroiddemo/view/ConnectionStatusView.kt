package com.example.onenzdataliteandroiddemo.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onenzdataliteandroiddemo.model.ContentUIState

@Composable
fun ConnectionStatusView(uiState: ContentUIState) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(45.dp)
                .background(Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(uiState.connectivity.iconRes),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
        Text(
            text = uiState.connectivity.description,
            fontSize = 14.sp,
            color = Color.White
        )
    }
}