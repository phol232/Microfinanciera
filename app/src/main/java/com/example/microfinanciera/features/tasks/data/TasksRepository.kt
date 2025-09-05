package com.example.microfinanciera.features.tasks.data

import com.example.microfinanciera.features.tasks.domain.Task

class TasksRepository(private val api: TasksApi) {
    suspend fun list(): List<Task> = api.list()
}

