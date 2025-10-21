package ru.petrovi4.rickandmortimobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import ru.petrovi4.rickandmortimobile.characterDetails.CharacterDetailsScreen
import ru.petrovi4.rickandmortimobile.filter.FilterScreen
import ru.petrovi4.rickandmortimobile.main.MainScreen
import ru.petrovi4.rickandmortimobile.models.Character
import ru.petrovi4.rickandmortimobile.models.CharacterNavType
import ru.petrovi4.rickandmortimobile.ui.theme.RickAndMortiMobileTheme
import kotlin.reflect.typeOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RickAndMortiMobileTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = MainNav,
                ){
                    composable<MainNav>{
                        MainScreen(
                            navController = navController,
                        )
                    }
                    composable<FilterNav>{
                        FilterScreen(
                            navController = navController,
                        )
                    }
                    composable<CharacterNav>(
                        typeMap = mapOf(
                            typeOf<Character>() to CharacterNavType
                        )
                    ){
                        val characterNav = it.toRoute<CharacterNav>()
                        CharacterDetailsScreen(
                            navController = navController,
                            character = characterNav.character
                        )
                    }

                }

            }

        }
    }
}
