package com.sectorgroup.m_banking.domain.repository

import com.sectorgroup.m_banking.domain.model.UserDomainModel

interface UserRepository {
    suspend fun login(login: String, password: String) : UserDomainModel
    suspend fun getById(id: Int) : UserDomainModel
}