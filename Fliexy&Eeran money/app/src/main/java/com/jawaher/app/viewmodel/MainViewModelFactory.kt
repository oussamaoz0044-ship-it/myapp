package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jawaher.app.data.PointsRepository
import com.jawaher.app.data.UserRepository

class MainViewModelFactory(private val userRepository: UserRepository, private val pointsRepository: PointsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(userRepository, pointsRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}