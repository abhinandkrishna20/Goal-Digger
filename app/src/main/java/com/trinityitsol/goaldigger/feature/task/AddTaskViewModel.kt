package com.trinityitsol.goaldigger.feature.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trinityitsol.goaldigger.data.local.entity.TaskEntity
import com.trinityitsol.goaldigger.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddTaskViewModel (
    private val repository: TaskRepository
) : ViewModel(){

    private val _uiState = MutableStateFlow(AddTaskUiState())

    val  uiState: StateFlow<AddTaskUiState> = _uiState.asStateFlow()

    // Update task title
    fun updateTitle(value: String) {
        _uiState.value = _uiState.value.copy(
            title = value,
            errorMessage = null,
            isTaskSaved = false
        )
    }

    // Update course
    fun updateCourse(value: String) {
        _uiState.value = _uiState.value.copy(
            course = value,
            errorMessage = null,
            isTaskSaved = false
        )
    }

    // Update duration
    fun updateDuration(value: String) {
        _uiState.value = _uiState.value.copy(
            duration = value,
            errorMessage = null,
            isTaskSaved = false
        )
    }

    // Update category
    fun updateCategory(value: String) {
        _uiState.value = _uiState.value.copy(
            category = value,
            errorMessage = null,
            isTaskSaved = false
        )
    }

    // Update mandatory status
    fun updateMandatory(value: Boolean) {
        _uiState.value = _uiState.value.copy(
            mandatory = value
        )
    }

    // Validate and save task
    fun saveTask() {

        val currentState = _uiState.value

        if (currentState.isSaving) return

        val title = currentState.title.trim()
        val course = currentState.course.trim()
        val category = currentState.category.trim()
        val durationMinutes =
            currentState.duration.trim().toIntOrNull()

        val error = when {
            title.isBlank() ->
                "Please enter a task title."

            course.isBlank() ->
                "Please enter a course name."

            durationMinutes == null ->
                "Please enter a valid duration."

            durationMinutes <= 0 ->
                "Duration must be greater than zero."

            category.isBlank() ->
                "Please enter a category."

            else -> null
        }

        if (error != null) {
            _uiState.value = currentState.copy(
                errorMessage = error
            )
            return
        }

        val validDuration = durationMinutes ?: return

        _uiState.value = currentState.copy(
            isSaving = true,
            errorMessage = null,
            isTaskSaved = false
        )

        viewModelScope.launch {
            try {

                val task = TaskEntity(
                    title = title,
                    course = course,
                    duration = validDuration,
                    mandatory = currentState.mandatory,
                    category = category
                )

                repository.insertTask(task)

                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    isTaskSaved = true
                )

            } catch (exception: Exception) {

                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    errorMessage = "Unable to save task. Please try again."
                )
            }
        }
    }
}