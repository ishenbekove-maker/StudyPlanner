
package kg.iuca.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.iuca.studyplanner.model.PlannerUiState

@Composable
fun ProgressCard(state: PlannerUiState) {

    // Карточка отображает общий прогресс выполнения задач
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Твой прогресс",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "${state.completedCount} из ${state.totalCount}",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            // Индикатор автоматически обновляется при изменении StateFlow
            LinearProgressIndicator(
                progress = { state.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            Text(
                text = "Активных задач: ${state.activeCount}",
                fontSize = 14.sp
            )
        }
    }
}
