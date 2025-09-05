package com.example.microfinanciera.features.clients.data

import com.example.microfinanciera.features.clients.domain.Client

interface ClientsApi {
    suspend fun list(): List<Client>
}

