package com.example.microfinanciera.features.auth.data

class AuthRepository(private val api: AuthApi) {
    suspend fun login(user: String, pass: String): String = api.login(user, pass)
}
