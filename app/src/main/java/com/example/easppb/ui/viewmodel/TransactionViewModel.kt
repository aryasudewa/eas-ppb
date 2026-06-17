package com.example.easppb.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.easppb.data.entity.Transaction
import com.example.easppb.data.repository.MemberRepository
import com.example.easppb.data.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TransactionViewModel(
    private val memberRepository: MemberRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _operationResult = MutableStateFlow<String?>(null)
    val operationResult: StateFlow<String?> = _operationResult

    fun getTransactions(memberId: Int): Flow<List<Transaction>> =
        transactionRepository.getByMember(memberId)

    fun addTransaction(memberId: Int, amount: Double, onDone: () -> Unit) {
        val points = (amount / 10_000).toInt()
        val date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
        viewModelScope.launch {
            transactionRepository.insert(
                Transaction(
                    memberId = memberId,
                    amount = amount,
                    pointEarned = points,
                    date = date,
                    description = "Pembelian"
                )
            )
            memberRepository.updatePoints(memberId, points)
            _operationResult.value = "+$points poin ditambahkan!"
            onDone()
        }
    }

    fun redeemReward(
        memberId: Int,
        currentPoints: Int,
        rewardName: String,
        pointCost: Int,
        onDone: () -> Unit
    ) {
        if (currentPoints < pointCost) {
            _operationResult.value = "Poin tidak cukup untuk redeem $rewardName"
            return
        }
        val date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
        viewModelScope.launch {
            transactionRepository.insert(
                Transaction(
                    memberId = memberId,
                    amount = 0.0,
                    pointEarned = -pointCost,
                    date = date,
                    description = "Redeem: $rewardName"
                )
            )
            memberRepository.updatePoints(memberId, -pointCost)
            _operationResult.value = "$rewardName berhasil diredeem!"
            onDone()
        }
    }

    fun clearResult() {
        _operationResult.value = null
    }
}

class TransactionViewModelFactory(
    private val memberRepository: MemberRepository,
    private val transactionRepository: TransactionRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        TransactionViewModel(memberRepository, transactionRepository) as T
}
