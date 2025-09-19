package com.sectorgroup.m_banking.data.model

import java.util.Date

data class TransactionDataModel(
    val id: Int,
    val transactionNumber: String,
    val userAccountId: Int,
    val receiverAccountId: Int,
    val date: Date,
    val amount: Double,
    val status: String,
)