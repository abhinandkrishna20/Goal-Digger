package com.trinityitsol.goaldigger.feature.task

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.trinityitsol.goaldigger.data.local.DatabaseProvider
import com.trinityitsol.goaldigger.data.repository.TaskRepository

class AddTaskViewModelFactory (
    private val context: Context
): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                AddTaskViewModel::class.java
            )
        ) {
            val database =
                DatabaseProvider.getDatabase(context)

            val repository =
                TaskRepository(database.taskDao())

            @Suppress("UNCHECKED_CAST")
            return AddTaskViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}