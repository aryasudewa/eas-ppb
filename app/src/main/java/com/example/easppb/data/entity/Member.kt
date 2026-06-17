package com.example.easppb.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "members")
data class Member(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val points: Int = 0
) {
    val memberCode: String
        get() = "CBM-${id.toString().padStart(4, '0')}"

    val level: String
        get() = when {
            points < 100 -> "Bronze"
            points < 500 -> "Silver"
            else -> "Gold"
        }

    val levelColor: Long
        get() = when (level) {
            "Silver" -> 0xFF9E9E9E
            "Gold" -> 0xFFFFC107
            else -> 0xFF795548
        }
}
