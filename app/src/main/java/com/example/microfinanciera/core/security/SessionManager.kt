package com.example.microfinanciera.core.security

class SessionManager {
    private var token: String? = null

    fun saveToken(value: String) { token = value }
    fun clear() { token = null }
    fun currentToken(): String? = token
    fun isLoggedIn(): Boolean = !token.isNullOrEmpty()
}
