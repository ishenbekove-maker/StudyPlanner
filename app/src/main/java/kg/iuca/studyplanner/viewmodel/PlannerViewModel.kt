
package kg.iuca.studyplanner.viewmodel

import androidx.lifecycle.ViewModel
import kg.iuca.studyplanner.model.PlannerUiState
import kg.iuca.studyplanner.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PlannerViewModel : ViewModel() {

    // Внутреннее изменяемое состояние приложения
    private val _uiState = MutableStateFlow(PlannerUiState())

    // Публичное состояние, доступное UI только для чтения
    val uiState: StateFlow<PlannerUiState> =
        _uiState.asStateFlow()

    // Генератор уникальных идентификаторов
    private var nextId = 1L

    // Единый обработчик пользовательских событий
    fun onEvent(event: PlannerEvent) {
        when (event) {

            is PlannerEvent.TitleChanged -> {
                _uiState.update {
                    it.copy(
                        taskTitle = event.title,
                        error = null
                    )
                }
            }

            is PlannerEvent.PriorityChanged -> {
                _uiState.update {
                    it.copy(selectedPriority = event.priority)
                }
            }

            is PlannerEvent.FilterChanged -> {
                _uiState.update {
                    it.copy(selectedFilter = event.filter)
                }
            }

            PlannerEvent.AddTask -> addTask()

            is PlannerEvent.ToggleTask -> {
                toggleTask(event.id)
            }

            is PlannerEvent.DeleteTask -> {
                deleteTask(event.id)
            }
        }
    }

    // Добавление новой задачи
    private fun addTask() {
        val state = _uiState.value
        val title = state.taskTitle.trim()

        // Проверка пустого названия
        if (title.isEmpty()) {
            _uiState.update {
                it.copy(error = "Введите название задачи")
            }
            return
        }

        // Создаём объект новой задачи
        val task = Task(
            id = nextId++,
            title = title,
            priority = state.selectedPriority
        )

        // Обновляем список и очищаем поле ввода
        _uiState.update {
            it.copy(
                tasks = it.tasks + task,
                taskTitle = "",
                error = null
            )
        }
    }

    // Изменение статуса выполнения задачи
    private fun toggleTask(id: Long) {
        _uiState.update { state ->
            state.copy(
                tasks = state.tasks.map { task ->
                    if (task.id == id) {
                        task.copy(
                            isCompleted = !task.isCompleted
                        )
                    } else {
                        task
                    }
                }
            )
        }
    }

    // Удаление задачи по идентификатору
    private fun deleteTask(id: Long) {
        _uiState.update { state ->
            state.copy(
                tasks = state.tasks.filterNot {
                    it.id == id
                }
            )
        }
    }
}
