package ru.petrovi4.rickandmortimobile.models

import android.os.Bundle
import androidx.navigation.NavType
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Character(
    val name: String,
    val species: String,
    val status: Boolean,
    val gender: String,
    val image: String,
    val type: String,
    val origin: String,
    val location: String,
    val episodes: Int,
    val added: String
)



