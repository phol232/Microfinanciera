package com.example.microfinanciera.features.payments.data

import com.example.microfinanciera.features.payments.domain.Payment

class PaymentsRepository(private val api: PaymentsApi) {
    suspend fun list(): List<Payment> = api.list()
}

