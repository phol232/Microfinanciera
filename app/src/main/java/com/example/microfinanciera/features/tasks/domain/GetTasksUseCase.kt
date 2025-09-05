package com.example.microfinanciera.features.tasks.domain

import com.example.microfinanciera.features.tasks.data.TasksRepository

class GetTasksUseCase(private val repo: TasksRepository) {
    suspend operator fun invoke(): List<Task> = repo.list()
}

