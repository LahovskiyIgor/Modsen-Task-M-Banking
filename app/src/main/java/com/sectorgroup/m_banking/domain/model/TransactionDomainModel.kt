package com.sectorgroup.m_banking.domain.model

import java.util.Date

data class TransactionDomainModel(
    val id: Int,
    val transactionNumber: String,
    val userAccount: AccountDomainModel,
    val receiverAccount: AccountDomainModel,
    val date: Date,
    val amount: Double,
    val status: String,
)