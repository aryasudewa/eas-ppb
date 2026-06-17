package com.example.easppb.data.repository

import com.example.easppb.data.dao.TransactionDao
import com.example.easppb.data.entity.Transaction
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val dao: TransactionDao) {

    fun getByMember(memberId: Int): Flow<List<Transaction>> = dao.getByMember(memberId)

    suspend fun insert(transaction: Transaction) = dao.insert(transaction)
}
