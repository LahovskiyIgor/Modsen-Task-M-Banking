package com.sectorgroup.m_banking.data.repository

import com.sectorgroup.m_banking.data.exception.AuthException
import com.sectorgroup.m_banking.data.mapper.mapToDomain
import com.sectorgroup.m_banking.data.model.UserDataModel
import com.sectorgroup.m_banking.domain.model.UserDomainModel
import com.sectorgroup.m_banking.domain.repository.UserRepository
import kotlinx.coroutines.delay

class UserRepositoryImpl() : UserRepository {
    val users = listOf<UserDataModel>(
        UserDataModel(1, "igorigorek107@gmail.com", "password"),
        UserDataModel(2, "example@mail.ru", "password"),
        UserDataModel(3, "pochta@gmail.com", "password"),
        UserDataModel(4, "mail@gmail.com", "password"),
    )

    override suspend fun login(login: String, password: String) : UserDomainModel {
        delay(5000)
        return mapToDomain(users.find { it -> it.login == login && it.passwordHash == password } ?: throw AuthException.InvalidCredentials)
    }

    override suspend fun getById(id: Int) : UserDomainModel {
        delay(5000)
        return mapToDomain(users.find { it -> it.id == id } ?: throw AuthException.UserNotFound)
    }
}