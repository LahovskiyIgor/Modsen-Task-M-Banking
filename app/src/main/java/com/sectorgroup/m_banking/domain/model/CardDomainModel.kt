package com.sectorgroup.m_banking.domain.model

data class CardDomainModel(
    val id: Int,
    val user: UserDomainModel,
    val account: AccountDomainModel,
    val cardNumber: String,
)