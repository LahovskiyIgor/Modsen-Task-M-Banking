package com.sectorgroup.m_banking.data.mapper

import com.sectorgroup.m_banking.data.model.CardDataModel
import com.sectorgroup.m_banking.domain.model.CardDomainModel

suspend fun mapToDomain(card: CardDataModel) : CardDomainModel {
    return CardDomainModel(
        id = card.id,
        user = userRepository.getById(card.userId),
        account = accountRepository.getById(card.userId),
        cardNumber = card.cardNumber
    )
}