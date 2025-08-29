package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jawaher.app.data.PointsRepository
import com.jawaher.app.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val userRepository: UserRepository, private val pointsRepository: PointsRepository) : ViewModel() {

    private val _userId = MutableStateFlow<String?>(null)
    val userId: StateFlow<String?> = _userId

    private val _balance = MutableStateFlow(0)
    val balance: StateFlow<Int> = _balance

    init {
        viewModelScope.launch {
            val id = userRepository.getOrCreateUser()
            _userId.value = id
            fetchBalance()
        }
    }

    fun fetchBalance() {
        viewModelScope.launch {
            _userId.value?.let {
                val points = pointsRepository.getPoints(it)
                _balance.value = points?.balance ?: 0
            }
        }
    }

    fun onAdWatched() {
        viewModelScope.launch {
            _userId.value?.let {
                val currentBalance = _balance.value
                val newBalance = currentBalance + 40
                pointsRepository.updatePoints(it, newBalance)
                pointsRepository.addAdView(it, 40)
                _balance.value = newBalance
            }
        }
    }
}