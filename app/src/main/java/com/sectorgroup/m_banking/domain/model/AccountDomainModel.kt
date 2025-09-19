package com.sectorgroup.m_banking.domain.model

data class AccountDomainModel(
    val id: Int,
    val user: UserDomainModel,
    val accountNumber: String,
    val balance: Double,
)