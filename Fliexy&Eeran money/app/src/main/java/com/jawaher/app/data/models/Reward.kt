package com.jawaher.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Reward(
    val id: Int,
    val name: String,
    val description: String,
    val cost: Int
)