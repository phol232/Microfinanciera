package com.example.microfinanciera.features.payments.domain

import com.example.microfinanciera.features.payments.data.PaymentsRepository

class GetPaymentsUseCase(private val repo: PaymentsRepository) {
    suspend operator fun invoke(): List<Payment> = repo.list()
}

