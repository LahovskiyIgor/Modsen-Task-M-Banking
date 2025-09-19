package com.sectorgroup.m_banking.data.mapper

import com.sectorgroup.m_banking.data.model.TransactionDataModel
import com.sectorgroup.m_banking.data.repository.AccountRepositoryImpl
import com.sectorgroup.m_banking.domain.model.TransactionDomainModel

val accountRepository = AccountRepositoryImpl()

suspend fun mapToDomain(transaction: TransactionDataModel) : TransactionDomainModel {
    return TransactionDomainModel(
        id = transaction.id,
        transactionNumber = transaction.transactionNumber,
        userAccount = accountRepository.getById(transaction.userAccountId),
        receiverAccount = accountRepository.getById(transaction.receiverAccountId),
        date = transaction.date,
        amount = transaction.amount,
        status = transaction.status
    )
}