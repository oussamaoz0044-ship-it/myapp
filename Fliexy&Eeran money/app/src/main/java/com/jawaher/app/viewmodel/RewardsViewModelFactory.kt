package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jawaher.app.data.RewardsRepository

class RewardsViewModelFactory(private val rewardsRepository: RewardsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RewardsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RewardsViewModel(rewardsRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}