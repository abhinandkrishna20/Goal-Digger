package com.trinityitsol.goaldigger.feature.task

data class AddTaskUiState(
    val title: String ="",

    val course: String = "",

    val duration: String = "45",

    val category: String = "",

    val mandatory: Boolean = true,

    val isSaving: Boolean = false,

    val errorMessage: String? = null,

    val isTaskSaved: Boolean = false
)