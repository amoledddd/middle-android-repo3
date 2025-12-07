package ru.yandex.architectureproject.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.yandex.architectureproject.domain.model.Task

interface TaskRepository {
    suspend fun addTask(task: String)
    suspend fun deleteTask(taskId: Int)
    suspend fun completeTask(taskId: Int)
    suspend fun incompleteTask(taskId: Int)
    fun getAllTasks(): Flow<List<Task>>
}

