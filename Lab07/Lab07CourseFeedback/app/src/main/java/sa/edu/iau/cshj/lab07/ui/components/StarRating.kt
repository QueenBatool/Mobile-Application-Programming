package sa.edu.iau.cshj.lab07.ui.components

import android.util.Log
import android.widget.RatingBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

// Task 2.1 - wrapper composable: value in, event out, modifier last
@Composable
fun StarRating(
    stars: Float,
    onStarsChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->                       // runs ONCE
            Log.d("Lab07", "factory")
            RatingBar(context).apply {
                numStars = 5
                stepSize = 0.5f
                // TODO 1: report only when the USER changed the rating
                setOnRatingBarChangeListener { _, value, fromUser ->
                    if (fromUser) onStarsChange(value)
                }
            }
        },
        // TODO 2: copy stars into the View every time they change
        update = { view ->
            Log.d("Lab07", "update $stars")
            view.rating = stars
        },
        modifier = modifier
    )
}
