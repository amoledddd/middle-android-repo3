package ru.yandex.architectureproject.domain.usecase

import ru.yandex.architectureproject.domain.repository.TaskRepository

class DeleteTaskUseCase(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Int) {
        repository.deleteTask(taskId)
    }
}

