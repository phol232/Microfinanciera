package com.example.microfinanciera.features.auth.domain

import com.example.microfinanciera.features.auth.data.AuthApi
import com.example.microfinanciera.features.auth.data.AuthRepository
import org.junit.Assert.assertEquals
import org.junit.Test

private class FakeApi : AuthApi {
    override suspend fun login(username: String, password: String): String =
        if (username == "user" && password == "pass") "token-123" else ""
}

class LoginUseCaseTest {
    @Test
    fun `invocar use case devuelve token`() {
        val repo = AuthRepository(FakeApi())
        val useCase = LoginUseCase(repo)
        val cred = Credential(username = "user", password = "pass")
        // Ejecutar en un contexto de corrutina sencillo
        kotlinx.coroutines.runBlocking {
            val token = useCase(cred)
            assertEquals("token-123", token)
        }
    }
}

