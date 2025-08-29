package com.jawaher.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class AdView(
    val user_id: String,
    val reward_amount: Int
)