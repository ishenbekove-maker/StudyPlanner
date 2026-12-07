package kg.iuca.studyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kg.iuca.studyplanner.ui.PlannerScreen
import kg.iuca.studyplanner.ui.theme.StudyPlannerDarkTheme
import kg.iuca.studyplanner.viewmodel.PlannerViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            StudyPlannerDarkTheme {

                // Create ViewModel
                val plannerViewModel: PlannerViewModel = viewModel()

                // Observe StateFlow
                val state by plannerViewModel.uiState
                    .collectAsStateWithLifecycle()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Connect UI and user events
                    PlannerScreen(
                        state = state,
                        onEvent = plannerViewModel::onEvent
                    )
                }
            }
        }
    }
}
