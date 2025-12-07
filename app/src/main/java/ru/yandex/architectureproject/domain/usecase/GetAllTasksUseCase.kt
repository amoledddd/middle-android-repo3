package ru.yandex.architectureproject.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.yandex.architectureproject.domain.repository.TaskRepository

class GetAllTasksUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<ru.yandex.architectureproject.domain.model.Task>> {
        return repository.getAllTasks()
    }
}

