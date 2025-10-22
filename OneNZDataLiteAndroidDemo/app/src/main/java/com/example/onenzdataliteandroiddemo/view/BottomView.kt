package com.example.onenzdataliteandroiddemo.view

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onenzdataliteandroiddemo.R

@Composable
fun BottomView(onRefresh: () -> Unit) {
    Button(
        onClick = onRefresh,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorResource(id = R.color.button)
        ),
        modifier = Modifier
            .height(50.dp)
            .padding(horizontal = 20.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_refresh),
            contentDescription = null
        )
        Spacer(Modifier.width(8.dp))
        Text("Refresh Score", fontSize = 16.sp)
    }
    Spacer(modifier = Modifier.height(16.dp))
}
