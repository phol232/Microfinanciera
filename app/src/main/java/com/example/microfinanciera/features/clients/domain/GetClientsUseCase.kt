package com.example.microfinanciera.features.clients.domain

import com.example.microfinanciera.features.clients.data.ClientsRepository

class GetClientsUseCase(private val repo: ClientsRepository) {
    suspend operator fun invoke(): List<Client> = repo.list()
}

