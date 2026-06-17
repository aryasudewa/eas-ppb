package com.example.easppb.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.easppb.data.dao.MemberDao
import com.example.easppb.data.dao.TransactionDao
import com.example.easppb.data.entity.Member
import com.example.easppb.data.entity.Transaction

@Database(
    entities = [Member::class, Transaction::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun memberDao(): MemberDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "coffee_bliss_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
