package com.example.microfinanciera.features.payments.data

import com.example.microfinanciera.features.payments.domain.Payment

interface PaymentsApi {
    suspend fun list(): List<Payment>
}

