package ru.petrovi4.rickandmortimobile

import kotlinx.serialization.Serializable
import ru.petrovi4.rickandmortimobile.models.Character

@Serializable
object MainNav

@Serializable
object FilterNav

@Serializable
data class CharacterNav(
    val character: Character
)