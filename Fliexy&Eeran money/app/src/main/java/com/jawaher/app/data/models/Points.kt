package com.jawaher.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Points(
    val user_id: String,
    val balance: Int
)