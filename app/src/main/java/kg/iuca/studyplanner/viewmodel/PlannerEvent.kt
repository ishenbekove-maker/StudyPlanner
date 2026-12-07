
package kg.iuca.studyplanner.viewmodel

import kg.iuca.studyplanner.model.Priority
import kg.iuca.studyplanner.model.TaskFilter

// Все пользовательские действия в приложении
sealed interface PlannerEvent {

    // Изменение названия задачи
    data class TitleChanged(
        val title: String
    ) : PlannerEvent

    // Выбор приоритета
    data class PriorityChanged(
        val priority: Priority
    ) : PlannerEvent

    // Выбор фильтра
    data class FilterChanged(
        val filter: TaskFilter
    ) : PlannerEvent

    // Добавление задачи
    object AddTask : PlannerEvent

    // Изменение статуса выполнения
    data class ToggleTask(
        val id: Long
    ) : PlannerEvent

    // Удаление задачи
    data class DeleteTask(
        val id: Long
    ) : PlannerEvent
}
