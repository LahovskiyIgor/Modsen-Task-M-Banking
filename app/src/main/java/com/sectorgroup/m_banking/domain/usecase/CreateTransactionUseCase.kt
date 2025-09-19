package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.model.TransactionDomainModel
import com.sectorgroup.m_banking.domain.repository.TransactionRepository

class CreateTransactionUseCase(val repository: TransactionRepository) {
    suspend operator fun invoke(transaction: TransactionDomainModel) =
        repository.create(transaction)
}