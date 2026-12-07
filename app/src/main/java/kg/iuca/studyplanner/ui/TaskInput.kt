
package kg.iuca.studyplanner.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.iuca.studyplanner.model.Priority
import kg.iuca.studyplanner.model.PlannerUiState
import kg.iuca.studyplanner.viewmodel.PlannerEvent

// Цветовое обозначение приоритетов
fun priorityColor(priority: Priority): Color {
    return when (priority) {
        Priority.LOW -> Color(0xFF4ADE80)
        Priority.MEDIUM -> Color(0xFFFBBF24)
        Priority.HIGH -> Color(0xFFFB7185)
    }
}

@Composable
fun TaskInput(
    state: PlannerUiState,
    onEvent: (PlannerEvent) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Поле ввода передаёт изменения во ViewModel
        OutlinedTextField(
            value = state.taskTitle,
            onValueChange = {
                onEvent(PlannerEvent.TitleChanged(it))
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Название задачи") },
            placeholder = { Text("Например, изучить Kotlin") },
            singleLine = true,
            isError = state.error != null,
            shape = RoundedCornerShape(14.dp)
        )

        // Отображение ошибки валидации
        state.error?.let { error ->
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp
            )
        }

        Text(
            text = "Приоритет",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Выбор одного из трёх уровней приоритета
        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Priority.entries.forEach { priority ->
                val color = priorityColor(priority)

                FilterChip(
                    selected = state.selectedPriority == priority,
                    onClick = {
                        onEvent(
                            PlannerEvent.PriorityChanged(priority)
                        )
                    },
                    label = {
                        Text(priority.label)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        labelColor = color,
                        selectedLabelColor = color,
                        selectedContainerColor = color.copy(alpha = 0.18f)
                    )
                )
            }
        }

        // Добавление задачи через событие
        Button(
            onClick = {
                onEvent(PlannerEvent.AddTask)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "+ Добавить задачу",
                fontSize = 16.sp
            )
        }
    }
}
