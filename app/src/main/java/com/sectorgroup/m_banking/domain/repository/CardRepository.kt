package com.sectorgroup.m_banking.domain.repository

import com.sectorgroup.m_banking.domain.model.CardDomainModel

interface CardRepository {
    suspend fun getById(id: Int) : CardDomainModel
    suspend fun getAll(id: Int) : List<CardDomainModel>
    suspend fun getAllForAccount(accountId: Int) : List<CardDomainModel>
}