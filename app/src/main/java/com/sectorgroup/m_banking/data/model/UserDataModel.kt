package com.sectorgroup.m_banking.data.model

data class UserDataModel(
    val id: Int,
    val login: String,
    val passwordHash: String,
)