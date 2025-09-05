package com.example.microfinanciera.features.clients.data

import com.example.microfinanciera.features.clients.domain.Client

class ClientsRepository(private val api: ClientsApi) {
    suspend fun list(): List<Client> = api.list()
}

