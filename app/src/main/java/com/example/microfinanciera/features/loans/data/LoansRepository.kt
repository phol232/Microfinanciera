package com.example.microfinanciera.features.loans.data

import com.example.microfinanciera.features.loans.domain.Loan

class LoansRepository(private val api: LoansApi) {
    suspend fun create(loan: Loan): Loan = api.create(loan)
    suspend fun get(id: String): Loan = api.get(id)
}

