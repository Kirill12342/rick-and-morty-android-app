package ru.petrovi4.rickandmortimobile.models

import android.os.Bundle
import androidx.navigation.NavType
import kotlinx.serialization.json.Json

object CharacterNavType: NavType<Character>(false) {
    override val name: String
        get() = "character"

    override fun get(bundle: Bundle, key: String): Character? {
        return bundle.getString(key)?.let { json ->
            Json.decodeFromString<Character>(json)
        }
    }

    override fun serializeAsValue(value: Character): String {
        return Json.encodeToString(value)
    }

    override fun parseValue(value: String): Character {
        return Json.decodeFromString(value)
    }
    override fun put(bundle: Bundle, key: String, value: Character) {
        bundle.putString(key, Json.encodeToString(value))
    }
}

