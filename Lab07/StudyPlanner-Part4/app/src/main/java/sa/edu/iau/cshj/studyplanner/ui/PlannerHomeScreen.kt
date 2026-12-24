package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import sa.edu.iau.cshj.studyplanner.model.StudyTask
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P4.2 - one source of truth: progress is computed from the list
data class PlannerUiState(
    val greeting: String = "Hello, Batool",
    val tasks: List<StudyTask> = emptyList()
) {
    val totalTasks: Int get() = tasks.size
    val doneTasks: Int get() = tasks.count { it.isDone }
}

// P4.4
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
        LazyColumn {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

val sampleTasks = listOf(
    StudyTask(1, "Lab 7 report", "CSC 402"),
    StudyTask(2, "Read Lecture 7 slides", "CSC 402"),
    StudyTask(3, "Graduation project chapter 3", "CSC 401"),
    StudyTask(4, "Usability test results", "HCI"),
    StudyTask(5, "Database revision", "CSC 311")
)

@Preview(showBackground = true, name = "Home with five tasks")
@Composable
private fun PlannerHomeFiveTasksPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = sampleTasks.mapIndexed { i, t -> if (i < 2) t.copy(isDone = true) else t }
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> }
        )
    }
}

// P4.5 - the Route owns the list and produces a NEW list with map + copy
@Composable
fun PlannerHomeRoute(
    onTaskClick: (StudyTask) -> Unit,
    modifier: Modifier = Modifier
) {
    var uiState by remember { mutableStateOf(PlannerUiState(tasks = sampleTasks)) }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = { id ->
            uiState.tasks.firstOrNull { it.id == id }?.let(onTaskClick)
        },
        onDoneChange = { id, done ->
            uiState = uiState.copy(
                tasks = uiState.tasks.map { if (it.id == id) it.copy(isDone = done) else it }
            )
        },
        modifier = modifier
    )
}
