package com.jawaher.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jawaher.app.data.RedemptionRepository
import com.jawaher.app.data.models.Redemption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RedemptionsViewModel(private val redemptionRepository: RedemptionRepository, private val userId: String) : ViewModel() {

    private val _redemptions = MutableStateFlow<List<Redemption>>(emptyList())
    val redemptions: StateFlow<List<Redemption>> = _redemptions

    init {
        fetchRedemptions()
    }

    private fun fetchRedemptions() {
        viewModelScope.launch {
            _redemptions.value = redemptionRepository.getRedemptions(userId)
        }
    }
}