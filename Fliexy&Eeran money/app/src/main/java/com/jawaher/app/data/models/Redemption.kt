package com.jawaher.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Redemption(
    val id: Int,
    val user_id: String,
    val reward_id: Int,
    val status: String, // pending, approved, rejected
    val created_at: String,
    val processed_at: String? = null
)