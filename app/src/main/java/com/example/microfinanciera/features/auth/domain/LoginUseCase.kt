package com.example.microfinanciera.features.auth.domain

import com.example.microfinanciera.features.auth.data.AuthRepository

class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(credential: Credential): String =
        repo.login(credential.username, credential.password)
}

