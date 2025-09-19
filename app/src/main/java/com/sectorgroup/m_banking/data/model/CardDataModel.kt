package com.sectorgroup.m_banking.data.model

data class CardDataModel(
    val id: Int,
    val userId: Int,
    val accountId: Int,
    val cardNumber: String,
)