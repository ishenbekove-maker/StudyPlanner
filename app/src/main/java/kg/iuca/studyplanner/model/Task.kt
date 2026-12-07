
package kg.iuca.studyplanner.model

// Уровни приоритета задачи
enum class Priority(val label: String) {
    LOW("Низкий"),
    MEDIUM("Средний"),
    HIGH("Высокий")
}

// Модель отдельной задачи
data class Task(
    val id: Long,
    val title: String,
    val priority: Priority,
    val isCompleted: Boolean = false
)

// Доступные фильтры списка задач
enum class TaskFilter(val label: String) {
    ALL("Все"),
    ACTIVE("Активные"),
    COMPLETED("Выполненные")
}
