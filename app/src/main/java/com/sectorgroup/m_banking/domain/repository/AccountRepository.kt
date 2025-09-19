package com.sectorgroup.m_banking.domain.repository

import com.sectorgroup.m_banking.domain.model.AccountDomainModel

interface AccountRepository {
    suspend fun getAll() : List<AccountDomainModel>
    suspend fun getById(id: Int) : AccountDomainModel
}