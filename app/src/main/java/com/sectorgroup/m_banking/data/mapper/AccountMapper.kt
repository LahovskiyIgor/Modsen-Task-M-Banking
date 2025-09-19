package com.sectorgroup.m_banking.data.mapper

import com.sectorgroup.m_banking.data.model.AccountDataModel
import com.sectorgroup.m_banking.data.repository.UserRepositoryImpl
import com.sectorgroup.m_banking.domain.model.AccountDomainModel

val userRepository = UserRepositoryImpl()

suspend fun mapToDomain(account: AccountDataModel) : AccountDomainModel {
    return AccountDomainModel(
        id = account.id,
        user = userRepository.getById(account.userId),
        accountNumber = account.accountNumber,
        balance = account.balance
    )
}