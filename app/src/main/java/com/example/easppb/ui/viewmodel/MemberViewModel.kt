package com.example.easppb.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.easppb.data.entity.Member
import com.example.easppb.data.repository.MemberRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MemberViewModel(private val repository: MemberRepository) : ViewModel() {

    val allMembers: StateFlow<List<Member>> = repository.getAllMembers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _saveSuccess = MutableStateFlow<Boolean?>(null)
    val saveSuccess: StateFlow<Boolean?> = _saveSuccess

    fun getMemberFlow(id: Int): Flow<Member?> = repository.getMemberById(id)

    fun addMember(name: String, email: String, phone: String) {
        if (name.isBlank() || email.isBlank() || phone.isBlank()) return
        viewModelScope.launch {
            repository.insertMember(Member(name = name.trim(), email = email.trim(), phone = phone.trim()))
            _saveSuccess.value = true
        }
    }

    fun resetSaveSuccess() {
        _saveSuccess.value = null
    }

    fun deleteMember(id: Int, onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteMember(id)
            onDeleted()
        }
    }
}

class MemberViewModelFactory(private val repository: MemberRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        MemberViewModel(repository) as T
}
