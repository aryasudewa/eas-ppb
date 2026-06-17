package com.example.easppb.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.easppb.data.entity.Member
import kotlinx.coroutines.flow.Flow

@Dao
interface MemberDao {

    @Query("SELECT * FROM members ORDER BY name ASC")
    fun getAllMembers(): Flow<List<Member>>

    @Query("SELECT * FROM members WHERE id = :id")
    fun getMemberById(id: Int): Flow<Member?>

    @Insert
    suspend fun insertMember(member: Member)

    @Query("UPDATE members SET points = points + :delta WHERE id = :memberId")
    suspend fun updatePoints(memberId: Int, delta: Int)

    @Query("DELETE FROM members WHERE id = :id")
    suspend fun deleteById(id: Int)
}
