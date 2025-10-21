package ru.petrovi4.rickandmortimobile.main

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import ru.petrovi4.rickandmortimobile.CharacterNav
import ru.petrovi4.rickandmortimobile.FilterNav
import ru.petrovi4.rickandmortimobile.models.Character
import ru.petrovi4.rickandmortimobile.ui.theme.ErrorRed
import ru.petrovi4.rickandmortimobile.ui.theme.PortalGreen
import ru.petrovi4.rickandmortimobile.ui.theme.RickAndMortiMobileTheme
import ru.petrovi4.rickandmortimobile.ui.theme.SlimeGreen
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceBlack
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceDark
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceMedium
import ru.petrovi4.rickandmortimobile.ui.theme.SuccessGreen
import ru.petrovi4.rickandmortimobile.ui.theme.TextPrimary
import ru.petrovi4.rickandmortimobile.ui.theme.TextSecondary
import java.util.Date


@Composable
fun MainScreen(
    navController: NavController
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = SpaceDark,
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier.background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                SpaceDark,
                                SpaceMedium.copy(alpha = 0.7f),
                                SpaceDark
                            )
                        )
                    )
                ) {
                    var inputValue by remember { mutableStateOf("") }
                    TextField(
                        modifier = Modifier.padding(12.dp),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = SpaceBlack.copy(alpha = 0.6f),
                            focusedContainerColor = SpaceBlack.copy(alpha = 0.8f),
                            unfocusedTextColor = TextPrimary,
                            focusedTextColor = TextPrimary,
                            unfocusedPlaceholderColor = TextSecondary,
                            focusedPlaceholderColor = TextSecondary,
                            unfocusedTrailingIconColor = PortalGreen,
                            focusedTrailingIconColor = SlimeGreen,
                            unfocusedIndicatorColor = PortalGreen.copy(alpha = 0.3f),
                            focusedIndicatorColor = PortalGreen,
                            cursorColor = PortalGreen
                        ),
                        value = inputValue,
                        onValueChange = { inputValue = it },
                        placeholder = {
                            Text(
                                text = "🔍 Search characters...",
                                style = TextStyle(
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            )
                        },
                        textStyle = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            Icon(
                                modifier = Modifier.size(26.dp),
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search"
                            )
                        }
                    )
                }
            }
        },
    ) {
        Box(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            SpaceBlack,
                            SpaceDark,
                            SpaceMedium
                        )
                    )
                )
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(charactersList) { character ->
                    CharacterCard(
                        character,
                        navController
                    )
                }
            }

            // Floating Action Button в стиле портала
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
                    .size(64.dp),
                shape = CircleShape,
                color = SpaceDark,
                shadowElevation = 12.dp
            ) {
                IconButton(
                    onClick = {
                        navController.navigate(FilterNav)
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    PortalGreen,
                                    SlimeGreen
                                )
                            )
                        )
                        .border(
                            width = 2.dp,
                            color = PortalGreen,
                            shape = CircleShape
                        ),
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = SpaceBlack
                    )
                ) {
                    Icon(
                        modifier = Modifier.size(28.dp),
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "Filter",
                        tint = SpaceBlack
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterCard(
    character: Character,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .height(280.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp)
            ),
        onClick = {
            navController.navigate(CharacterNav(character))
        },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SpaceDark
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            SpaceMedium,
                            SpaceDark
                        )
                    )
                )
        ) {
            Box(
                modifier = Modifier
                    .weight(70f)
                    .fillMaxWidth()
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                PortalGreen.copy(alpha = 0.2f),
                                SlimeGreen.copy(alpha = 0.3f),
                                SpaceMedium
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder для изображения
                Text(
                    text = "🌀",
                    fontSize = 64.sp
                )

                // Status badge
                Surface(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    color = SpaceBlack.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(topStart = 16.dp, bottomEnd = 16.dp),
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            modifier = Modifier.size(18.dp),
                            imageVector = when(character.status) {
                                true -> Icons.Default.Check
                                false -> Icons.Default.Close
                            },
                            contentDescription = null,
                            tint = when(character.status) {
                                true -> SuccessGreen
                                false -> ErrorRed
                            }
                        )
                        Text(
                            style = TextStyle(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            ),
                            text = when(character.status) {
                                true -> "Alive"
                                false -> "Dead"
                            }
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(30f)
                    .fillMaxWidth()
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                SpaceDark,
                                SpaceMedium.copy(alpha = 0.7f)
                            )
                        )
                    )
                    .border(
                        width = 2.dp,
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                PortalGreen.copy(alpha = 0.3f),
                                SlimeGreen.copy(alpha = 0.3f)
                            )
                        ),
                        shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(
                        text = character.name,
                        style = TextStyle(
                            fontSize = 16.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.3.sp
                        ),
                        maxLines = 1
                    )
                    Text(
                        text = "${character.species} | ${character.gender}",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = PortalGreen,
                            fontWeight = FontWeight.Medium
                        )
                    )

                }
            }
        }

    }
}

@Preview
@Composable
fun MainScreenPreview() {
    val navController = rememberNavController()
    RickAndMortiMobileTheme {
        MainScreen(
            navController = navController,
        )

    }
}

val charactersList = listOf(
    Character(
        name = "Rick Sanmarkchez",
        species = "Human",
        status = false,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Santwtetchez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Santewtchez",
        species = "Humanaise",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Satewtnchez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Satewtnchez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Satwetnchez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Sanctethez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Santeschez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    ),
    Character(
        name = "Rick Sa43nchez",
        species = "Human",
        status = true,
        gender = "Male",
        image = "",
        type = "-",
        origin = "Mars",
        location = "Moon",
        episodes = 2222,
        added = "02.01.1000",
    )
)