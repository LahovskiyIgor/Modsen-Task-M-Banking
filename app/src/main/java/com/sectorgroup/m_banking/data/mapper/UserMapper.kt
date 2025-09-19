package com.sectorgroup.m_banking.data.mapper

import com.sectorgroup.m_banking.data.model.UserDataModel
import com.sectorgroup.m_banking.domain.model.UserDomainModel

fun mapToDomain(user: UserDataModel) : UserDomainModel {
    return UserDomainModel(id = user.id, login = user.login)
}