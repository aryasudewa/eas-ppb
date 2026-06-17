package com.example.easppb

import android.app.Application
import com.example.easppb.data.database.AppDatabase
import com.example.easppb.data.repository.MemberRepository
import com.example.easppb.data.repository.TransactionRepository

class CoffeeBlissApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val memberRepository by lazy { MemberRepository(database.memberDao()) }
    val transactionRepository by lazy { TransactionRepository(database.transactionDao()) }
}
