package com.sectorgroup.m_banking.data.model

data class AccountDataModel(
    val id: Int,
    val userId: Int,
    val accountNumber: String,
    val balance: Double,
)