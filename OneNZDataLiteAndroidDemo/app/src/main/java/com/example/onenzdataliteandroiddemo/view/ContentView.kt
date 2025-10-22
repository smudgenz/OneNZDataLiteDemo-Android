import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onenzdataliteandroiddemo.R
import com.example.onenzdataliteandroiddemo.model.ContentUIState
import com.example.onenzdataliteandroiddemo.view.BottomView
import com.example.onenzdataliteandroiddemo.view.ConnectionStatusView
import com.example.onenzdataliteandroiddemo.view.HighlightsContainerView
import com.example.onenzdataliteandroiddemo.view.ScoreboardView

@Composable
fun ContentView(
    uiState: ContentUIState,
    onRefresh: () -> Unit,
    onPlayVideo: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.background))
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(40.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 60.dp, bottom = 20.dp)
        ) {
            ConnectionStatusView(uiState)
            ScoreboardView()
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                // Background image
                Image(
                    painter = painterResource(id = R.drawable.warriors_transparent),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop // scale to fill the space
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HighlightsContainerView(uiState, onPlayVideo)
                    Spacer(modifier = Modifier.weight(1f)) // pushes BottomView down
                    BottomView(onRefresh)
                }
            }
        }
    }
}
