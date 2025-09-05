package com.example.microfinanciera.features.tasks.data

import com.example.microfinanciera.features.tasks.domain.Task

interface TasksApi {
    suspend fun list(): List<Task>
}

