package com.example.easppb.data.repository

import com.example.easppb.data.dao.MemberDao
import com.example.easppb.data.entity.Member
import kotlinx.coroutines.flow.Flow

class MemberRepository(private val dao: MemberDao) {

    fun getAllMembers(): Flow<List<Member>> = dao.getAllMembers()

    fun getMemberById(id: Int): Flow<Member?> = dao.getMemberById(id)

    suspend fun insertMember(member: Member) = dao.insertMember(member)

    suspend fun updatePoints(memberId: Int, delta: Int) = dao.updatePoints(memberId, delta)

    suspend fun deleteMember(id: Int) = dao.deleteById(id)
}
