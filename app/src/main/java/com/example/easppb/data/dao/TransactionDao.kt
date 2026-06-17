package com.example.easppb.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.easppb.data.entity.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Query("SELECT * FROM transactions WHERE memberId = :memberId ORDER BY id DESC")
    fun getByMember(memberId: Int): Flow<List<Transaction>>

    @Insert
    suspend fun insert(transaction: Transaction)
}
