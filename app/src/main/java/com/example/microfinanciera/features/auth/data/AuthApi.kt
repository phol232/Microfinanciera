package com.example.microfinanciera.features.auth.data

interface AuthApi {
    suspend fun login(username: String, password: String): String
}

