
package kg.iuca.studyplanner.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kg.iuca.studyplanner.model.*
import kg.iuca.studyplanner.viewmodel.PlannerEvent
import kg.iuca.studyplanner.ui.theme.StudyPlannerDarkTheme

@Composable
fun PlannerScreen(
    state: PlannerUiState,
    onEvent: (PlannerEvent) -> Unit
) {
    // LazyColumn позволяет прокручивать весь экран
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .imePadding(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "StudyPlanner",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Планируй свой учебный день",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Карточка прогресса
        item {
            ProgressCard(state)
        }

        // Форма добавления задачи
        item {
            TaskInput(state, onEvent)
        }

        // Заголовок списка
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Мои задачи",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${state.filteredTasks.size}",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Фильтрация задач
        item {
            Row(
                modifier = Modifier.horizontalScroll(
                    rememberScrollState()
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TaskFilter.entries.forEach { filter ->
                    FilterChip(
                        selected = state.selectedFilter == filter,
                        onClick = {
                            onEvent(
                                PlannerEvent.FilterChanged(filter)
                            )
                        },
                        label = {
                            Text(filter.label)
                        }
                    )
                }
            }
        }

        // Пустое или заполненное состояние
        if (state.filteredTasks.isEmpty()) {
            item {
                EmptyState(state.selectedFilter)
            }
        } else {
            items(
                items = state.filteredTasks,
                key = { it.id }
            ) { task ->
                TaskCard(task, onEvent)
            }
        }
    }
}

@Composable
fun EmptyState(filter: TaskFilter) {

    // Сообщение зависит от выбранного фильтра
    val message = when (filter) {
        TaskFilter.ALL -> "Добавьте свою первую задачу"
        TaskFilter.ACTIVE -> "Нет активных задач"
        TaskFilter.COMPLETED -> "Нет выполненных задач"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Список пуст",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = message,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Предварительный просмотр интерфейса с тестовыми задачами
@Preview(showBackground = true)
@Composable
fun PlannerScreenPreview() {
    StudyPlannerDarkTheme {
        Surface {
            PlannerScreen(
                state = PlannerUiState(
                    tasks = listOf(
                        Task(
                            1,
                            "Лабораторная Kotlin",
                            Priority.HIGH
                        ),
                        Task(
                            2,
                            "Изучить SQL",
                            Priority.MEDIUM
                        ),
                        Task(
                            3,
                            "Прочитать конспект",
                            Priority.LOW,
                            true
                        )
                    )
                ),
                onEvent = {}
            )
        }
    }
}
