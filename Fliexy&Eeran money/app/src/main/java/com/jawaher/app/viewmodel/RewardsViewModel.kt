package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jawaher.app.data.RewardsRepository
import com.jawaher.app.data.models.Reward
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RewardsViewModel(private val rewardsRepository: RewardsRepository) : ViewModel() {

    private val _rewards = MutableStateFlow<List<Reward>>(emptyList())
    val rewards: StateFlow<List<Reward>> = _rewards

    init {
        fetchRewards()
    }

    private fun fetchRewards() {
        viewModelScope.launch {
            _rewards.value = rewardsRepository.getRewards()
        }
    }
}