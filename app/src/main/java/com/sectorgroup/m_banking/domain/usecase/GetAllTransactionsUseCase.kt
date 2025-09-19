package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.repository.TransactionRepository

class GetAllTransactionsUseCase(val repository: TransactionRepository) {
    suspend operator fun invoke() = repository.getAll()
}