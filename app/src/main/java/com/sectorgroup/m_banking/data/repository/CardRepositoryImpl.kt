package com.sectorgroup.m_banking.data.repository

import com.sectorgroup.m_banking.data.mapper.mapToDomain
import com.sectorgroup.m_banking.data.model.CardDataModel
import com.sectorgroup.m_banking.domain.model.CardDomainModel
import com.sectorgroup.m_banking.domain.repository.CardRepository

class CardRepositoryImpl() : CardRepository {
    val cards = listOf(
        CardDataModel(1, 1, 1, "1800553621410908"),
        CardDataModel(2, 1, 1, "2800553621410908"),
        CardDataModel(3, 1, 2, "3800553621410908"),
        CardDataModel(4, 3, 3, "4800553621410908"),
        CardDataModel(5, 4, 5, "5800553621410908"),
    )

    override suspend fun getById(id: Int): CardDomainModel {
        return mapToDomain(cards.find { it -> it.id == id }
            ?: throw Exception("Such card not found"))
    }

    override suspend fun getAll(id: Int): List<CardDomainModel> {
        return cards.map { mapToDomain(it) }
    }

    override suspend fun getAllForAccount(accountId: Int): List<CardDomainModel> {
        return cards.filter { it -> it.accountId == accountId }.map { mapToDomain(it) }
    }
}