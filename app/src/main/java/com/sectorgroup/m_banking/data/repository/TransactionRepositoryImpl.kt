package com.sectorgroup.m_banking.data.repository

import com.sectorgroup.m_banking.data.mapper.mapToDomain
import com.sectorgroup.m_banking.data.model.TransactionDataModel
import com.sectorgroup.m_banking.domain.model.TransactionDomainModel
import com.sectorgroup.m_banking.domain.repository.TransactionRepository
import kotlinx.coroutines.delay
import java.util.Date
import java.time.LocalDate

class TransactionRepositoryImpl() : TransactionRepository {
    val transactions = listOf(
        TransactionDataModel(
            id = 1,
            transactionNumber = "f02fc6e199beb84cf21cf46ddf3cc980",
            userAccountId = 1,
            receiverAccountId = 2,
            date = Date(1758446951000),
            amount = 150.0,
            status = "Executed"
        ),
        TransactionDataModel(
            id = 2,
            transactionNumber = "ef39fbf69170b58787ce4e574db9d842",
            userAccountId = 1,
            receiverAccountId = 3,
            date = Date(1757576755000),
            amount = 45.89,
            status = "Executed"
        ),
        TransactionDataModel(
            id = 3,
            transactionNumber = "3ab1faad513e753501264a716622ba06",
            userAccountId = 1,
            receiverAccountId = 2,
            date = Date(1757410151000),
            amount = 11.23,
            status = "In progress"
        ),
    TransactionDataModel(
            id = 4,
            transactionNumber = "d0cd337d1dd1cb09cb0d313035233973",
            userAccountId = 1,
            receiverAccountId = 2,
            date = Date(1756891751000),
            amount = 5.02,
            status = "Executed"
        ),
    TransactionDataModel(
            id = 5,
            transactionNumber = "2fbd06171c4aaaeb3379a81dafcdd6e2",
            userAccountId = 1,
            receiverAccountId = 2,
            date = Date(1756718951000),
            amount = 340.09,
            status = "Declined"
        ),
    )

    override suspend fun getAll(): List<TransactionDomainModel> {
        delay(2000)
        return transactions.map { mapToDomain(it) }
    }

    override suspend fun getById(id: Int): TransactionDomainModel {
        delay(2000)
        return mapToDomain(transactions.find { it -> it.id == id } ?: throw Exception("Such transaction not found"))
    }

    override suspend fun create(transaction: TransactionDomainModel) {
        TODO("Not yet implemented")
    }
}