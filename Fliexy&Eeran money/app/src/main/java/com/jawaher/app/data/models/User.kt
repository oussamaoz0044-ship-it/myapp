package com.jawaher.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val created_at: String
)