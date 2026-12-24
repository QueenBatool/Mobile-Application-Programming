package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P1.3 - the home screen's state: one immutable class, every field has a default
data class PlannerUiState(
    val greeting: String = "Hello, Batool",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0
)

// P1.4 - stateless: data in, event out, modifier last
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
        Button(
            onClick = onMarkDoneClick,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one task done")
        }
    }
}

// P1.5 - two meaningfully different states
@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(greeting = "Hello, Batool", totalTasks = 7, doneTasks = 0),
            onMarkDoneClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(greeting = "Hello, Batool", totalTasks = 7, doneTasks = 7),
            onMarkDoneClick = {}
        )
    }
}

// P1.6 - the Route owns the state and produces a new state with copy
@Composable
fun PlannerHomeRoute(modifier: Modifier = Modifier) {
    var uiState by remember { mutableStateOf(PlannerUiState(totalTasks = 7)) }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkDoneClick = {
            uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
        },
        modifier = modifier
    )
}
