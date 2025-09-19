package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.repository.AccountRepository

class GetAllAccountsUseCase(val repository: AccountRepository) {
    suspend operator fun invoke(id: Int) = repository.getAll()
}