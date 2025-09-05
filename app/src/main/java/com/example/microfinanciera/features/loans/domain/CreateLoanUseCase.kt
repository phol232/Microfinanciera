package com.example.microfinanciera.features.loans.domain

import com.example.microfinanciera.features.loans.data.LoansRepository

class CreateLoanUseCase(private val repo: LoansRepository) {
    suspend operator fun invoke(amount: Double): Loan = repo.create(Loan(id = "new", amount = amount))
}

