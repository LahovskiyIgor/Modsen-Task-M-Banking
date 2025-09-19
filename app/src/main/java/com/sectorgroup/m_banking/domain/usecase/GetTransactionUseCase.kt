package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.repository.TransactionRepository

class GetTransactionUseCase(val repository: TransactionRepository) {
    suspend operator fun invoke(id: Int) = repository.getById(id)
}