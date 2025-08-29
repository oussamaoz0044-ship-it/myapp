package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jawaher.app.data.RedemptionRepository

class RedemptionsViewModelFactory(private val redemptionRepository: RedemptionRepository, private val userId: String) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RedemptionsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RedemptionsViewModel(redemptionRepository, userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}