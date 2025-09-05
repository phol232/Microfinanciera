package com.example.microfinanciera.core.model

data class UserSession(
    val userId: String,
    val name: String,
    val token: String
)

