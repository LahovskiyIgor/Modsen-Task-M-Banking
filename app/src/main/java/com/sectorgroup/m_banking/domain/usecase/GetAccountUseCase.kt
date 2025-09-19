package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.repository.AccountRepository

class GetAccountUseCase(val repository: AccountRepository) {
    suspend operator fun invoke(id: Int) = repository.getById(id)
}