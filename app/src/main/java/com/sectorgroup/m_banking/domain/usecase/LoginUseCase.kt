package com.sectorgroup.m_banking.domain.usecase

import com.sectorgroup.m_banking.domain.repository.UserRepository

class LoginUseCase(val repository: UserRepository) {
    suspend operator fun invoke(login: String, password: String) =
        repository.login(login = login, password = password)
}