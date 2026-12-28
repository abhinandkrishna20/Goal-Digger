package com.trinityitsol.goaldigger.feature.dashboard



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinityitsol.goaldigger.data.local.entity.TaskEntity
import com.trinityitsol.goaldigger.data.repository.TaskRepository
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState =
        kotlinx.coroutines.flow.MutableStateFlow(
            DashboardUiState()
        )

    val uiState = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {

            val existingTasks = repository.allTasks.first()

            if (existingTasks.isEmpty()) {
                repository.insertTasks(
                    listOf(
                        TaskEntity(
                            title = "Compose fundamentals",
                            course = "Android",
                            duration = 36,
                            mandatory = true,
                            category = "Coding"
                        ),
                        TaskEntity(
                            title = "Rust – Structs and Enums",
                            course = "Rust-Basics",
                            duration = 36,
                            mandatory = true,
                            category = "Computer Basic"
                        ),
                        TaskEntity(
                            title = "Rust ownership",
                            course = "Rust",
                            duration = 36,
                            mandatory = false,
                            category = "Programming Basic"
                        ),
                        TaskEntity(
                            title = "TCP/IP fundamentals",
                            course = "Networking",
                            duration = 36,
                            mandatory = true,
                            category = "Computer Network"
                        ),
                        TaskEntity(
                            title = "React state management",
                            course = "MERN",
                            duration = 36,
                            mandatory = false,
                            category = "Computer Programming"
                        )
                    )
                )
            }

            repository.allTasks.collect { databaseTasks ->

                val dashboardTasks = databaseTasks.map { task ->
                    DashboardTask(
                        id = task.id,
                        title = task.title,
                        course = task.course,
                        duration = task.duration,
                        mandatory = task.mandatory,
                        category = task.category
                    )
                }

                val completedIds = databaseTasks
                    .filter { it.isCompleted }
                    .map { it.id }
                    .toSet()

                _uiState.value = _uiState.value.copy(
                    tasks = dashboardTasks,
                    completedTaskIds = completedIds,
                    isLoading = false
                )
            }
        }
    }

    fun toggleTask(taskId: Int) {
        viewModelScope.launch {

            val task = repository.getTaskById(taskId)
                ?: return@launch

            repository.updateTask(
                task.copy(
                    isCompleted = !task.isCompleted
                )
            )
        }
    }

    fun updateFilter(filter: TaskFilter) {
        _uiState.value = _uiState.value.copy(
            selectedFilter = filter
        )
    }
}
