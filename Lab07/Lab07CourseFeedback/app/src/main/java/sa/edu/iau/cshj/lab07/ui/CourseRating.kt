package sa.edu.iau.cshj.lab07.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.lab07.ui.components.StarRating

data class CourseRatingUiState(val code: String = "", val stars: Float = 0f)

@Composable
fun CourseRatingScreen(
    uiState: CourseRatingUiState,
    onStarsChange: (Float) -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Rate ${uiState.code}")
        StarRating(stars = uiState.stars, onStarsChange = onStarsChange)
        Text("You gave ${uiState.stars} stars")
        Button(onClick = onResetClick) { Text("Reset") }
    }
}

@Composable
fun CourseRatingRoute(code: String, modifier: Modifier = Modifier) {
    var stars by rememberSaveable { mutableFloatStateOf(0f) }       // Lecture 6
    CourseRatingScreen(
        uiState = CourseRatingUiState(code, stars),                  // state flows DOWN
        onStarsChange = { newStars -> stars = newStars },            // events flow UP
        onResetClick = { stars = 0f },                               // events flow UP
        modifier = modifier
    )
}
