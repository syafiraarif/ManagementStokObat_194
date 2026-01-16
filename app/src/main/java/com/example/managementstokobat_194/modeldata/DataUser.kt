package com.example.managementstokobat_194.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataUser(
    val user_id: Int,
    val username: String,
    val nama: String
)

