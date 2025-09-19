package com.sectorgroup.m_banking.domain.repository

import com.sectorgroup.m_banking.domain.model.TransactionDomainModel

interface TransactionRepository {
    suspend fun getAll() : List<TransactionDomainModel>
    suspend fun getById(id: Int) : TransactionDomainModel
    suspend fun create(transaction: TransactionDomainModel)
}