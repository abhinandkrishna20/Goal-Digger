package com.trinityitsol.goaldigger.data.repository

import com.trinityitsol.goaldigger.data.local.dao.TaskDao
import com.trinityitsol.goaldigger.data.local.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao
) {

    // Observe all tasks
    val allTasks: Flow<List<TaskEntity>> =
        taskDao.getAllTasks()

    // Get a task by ID
    suspend fun getTaskById(taskId: Int): TaskEntity? {
        return taskDao.getTaskById(taskId)
    }

    // Insert a task
    suspend fun insertTask(task: TaskEntity) {
        taskDao.insertTask(task)
    }

    // Insert multiple tasks
    suspend fun insertTasks(tasks: List<TaskEntity>) {
        taskDao.insertTasks(tasks)
    }

    // Update a task
    suspend fun updateTask(task: TaskEntity) {
        taskDao.updateTask(task)
    }

    // Delete a task
    suspend fun deleteTask(task: TaskEntity) {
        taskDao.deleteTask(task)
    }

    // Delete all tasks
    suspend fun deleteAllTasks() {
        taskDao.deleteAllTasks()
    }
}