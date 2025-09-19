package com.sectorgroup.m_banking.data.repository

import com.sectorgroup.m_banking.data.mapper.mapToDomain
import com.sectorgroup.m_banking.data.model.AccountDataModel
import com.sectorgroup.m_banking.domain.model.AccountDomainModel
import com.sectorgroup.m_banking.domain.repository.AccountRepository

class AccountRepositoryImpl : AccountRepository {
    private val accounts = listOf(
        AccountDataModel(1, 1, "834381941234", 2355.2),
        AccountDataModel(4, 1, "923491231564", 0.95),
        AccountDataModel(2, 2, "124827312345", 23.23),
        AccountDataModel(7, 1, "123456789010", 12.45),
        AccountDataModel(8, 2, "123656327800", 238.12),
        AccountDataModel(3, 3, "008033213456", 1235.34),
    )

    override suspend fun getAll(): List<AccountDomainModel> {
        return accounts.map { mapToDomain(it) }
    }

    override suspend fun getById(id: Int): AccountDomainModel {
        return mapToDomain(accounts.find { it -> it.id == id }
            ?: throw Exception("Such account not found"))
    }
}