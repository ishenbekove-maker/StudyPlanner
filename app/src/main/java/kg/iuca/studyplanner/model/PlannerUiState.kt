
package kg.iuca.studyplanner.model

// Единое состояние интерфейса приложения
data class PlannerUiState(
    val tasks: List<Task> = emptyList(),
    val taskTitle: String = "",
    val selectedPriority: Priority = Priority.MEDIUM,
    val selectedFilter: TaskFilter = TaskFilter.ALL,
    val error: String? = null
) {
    // Количество всех задач
    val totalCount: Int
        get() = tasks.size

    // Количество активных задач
    val activeCount: Int
        get() = tasks.count { !it.isCompleted }

    // Количество выполненных задач
    val completedCount: Int
        get() = tasks.count { it.isCompleted }

    // Прогресс выполнения задач
    val progress: Float
        get() = if (totalCount == 0) {
            0f
        } else {
            completedCount.toFloat() / totalCount
        }

    // Фильтрация списка задач
    val filteredTasks: List<Task>
        get() = when (selectedFilter) {
            TaskFilter.ALL -> tasks

            TaskFilter.ACTIVE ->
                tasks.filter { !it.isCompleted }

            TaskFilter.COMPLETED ->
                tasks.filter { it.isCompleted }
        }
}
