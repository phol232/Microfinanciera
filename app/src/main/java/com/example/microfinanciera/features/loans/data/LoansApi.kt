package com.example.microfinanciera.features.loans.data

import com.example.microfinanciera.features.loans.domain.Loan

interface LoansApi {
    suspend fun create(loan: Loan): Loan
    suspend fun get(id: String): Loan
}

