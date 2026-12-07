
package kg.iuca.studyplanner.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.iuca.studyplanner.model.Task
import kg.iuca.studyplanner.viewmodel.PlannerEvent

@Composable
fun TaskCard(
    task: Task,
    onEvent: (PlannerEvent) -> Unit
) {
    val color = priorityColor(task.priority)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Цветная полоска обозначает приоритет
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(48.dp)
                    .background(
                        color,
                        RoundedCornerShape(4.dp)
                    )
            )

            // Изменение статуса задачи
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = {
                    onEvent(
                        PlannerEvent.ToggleTask(task.id)
                    )
                }
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = task.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    textDecoration = if (task.isCompleted) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    },
                    color = if (task.isCompleted) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )

                Text(
                    text = task.priority.label,
                    color = color,
                    fontSize = 12.sp
                )
            }

            // Удаление выбранной задачи
            TextButton(
                onClick = {
                    onEvent(
                        PlannerEvent.DeleteTask(task.id)
                    )
                }
            ) {
                Text(
                    text = "Удалить",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp
                )
            }
        }
    }
}
