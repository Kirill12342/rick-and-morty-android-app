package ru.petrovi4.rickandmortimobile.filter

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MenuAnchorType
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import ru.petrovi4.rickandmortimobile.CharacterNav
import ru.petrovi4.rickandmortimobile.models.Character
import ru.petrovi4.rickandmortimobile.models.CharacterGender
import ru.petrovi4.rickandmortimobile.ui.theme.PortalButton
import ru.petrovi4.rickandmortimobile.ui.theme.PortalGreen
import ru.petrovi4.rickandmortimobile.ui.theme.RickAndMortiMobileTheme
import ru.petrovi4.rickandmortimobile.ui.theme.SlimeGreen
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceBlack
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceDark
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceMedium
import ru.petrovi4.rickandmortimobile.ui.theme.TextPrimary
import ru.petrovi4.rickandmortimobile.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    navController: NavController
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        topBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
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
                    IconButton(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(16.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = PortalGreen
                        ),
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            modifier = Modifier.size(28.dp),
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back"
                        )
                    }
                    Text(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(20.dp),
                        text = "🛸 Rick & Morty — Filter",
                        style = TextStyle(
                            fontSize = 22.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    )
                    IconButton(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(16.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = SlimeGreen
                        ),
                        onClick = {}
                    ) {
                        Icon(
                            modifier = Modifier.size(28.dp),
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Clear filters"
                        )
                    }
                }
            }
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = SpaceDark,
                shadowElevation = 12.dp
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    SpaceDark,
                                    SpaceMedium,
                                    SpaceDark
                                )
                            )
                        )
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    PortalButton(
                        onClick = {},
                        text = "🌀 Apply Filter",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    )
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            SpaceBlack,
                            SpaceDark,
                            SpaceMedium
                        )
                    )
                )
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            var name by remember { mutableStateOf("") }
            TextField(
                modifier = Modifier
                    .fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = SpaceDark.copy(alpha = 0.6f),
                    focusedContainerColor = SpaceDark.copy(alpha = 0.8f),
                    unfocusedTextColor = TextPrimary,
                    focusedTextColor = TextPrimary,
                    unfocusedPlaceholderColor = TextSecondary,
                    focusedPlaceholderColor = TextSecondary,
                    unfocusedLabelColor = PortalGreen,
                    focusedLabelColor = SlimeGreen,
                    unfocusedTrailingIconColor = TextSecondary,
                    focusedTrailingIconColor = PortalGreen,
                    unfocusedIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                    focusedIndicatorColor = PortalGreen,
                    cursorColor = PortalGreen
                ),
                value = name,
                onValueChange = { name = it },
                label = {
                    Text(
                        text = "👤 Character Name",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                },
                placeholder = {
                    Text(
                        text = "Enter character name...",
                        style = TextStyle(
                            fontSize = 18.sp,
                        )
                    )
                },
                textStyle = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal
                ),
                shape = RoundedCornerShape(12.dp)
            )

            var status by remember { mutableStateOf<Boolean?>(null) }
            var statusExpended by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                modifier = Modifier,
                expanded = statusExpended,
                onExpandedChange = {
                    statusExpended = !statusExpended
                }
            ) {
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            type = MenuAnchorType.PrimaryEditable
                        ),
                    readOnly = true,
                    colors = TextFieldDefaults.colors(
                        unfocusedLabelColor = PortalGreen,
                        disabledLabelColor = PortalGreen,
                        disabledContainerColor = SpaceDark.copy(alpha = 0.6f),
                        unfocusedContainerColor = SpaceDark.copy(alpha = 0.6f),
                        focusedContainerColor = SpaceDark.copy(alpha = 0.8f),
                        disabledTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedTextColor = TextPrimary,
                        disabledPlaceholderColor = TextSecondary,
                        unfocusedPlaceholderColor = TextSecondary,
                        focusedPlaceholderColor = TextSecondary,
                        disabledTrailingIconColor = PortalGreen,
                        unfocusedTrailingIconColor = PortalGreen,
                        focusedTrailingIconColor = SlimeGreen,
                        disabledIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                        unfocusedIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                        focusedIndicatorColor = PortalGreen,
                        cursorColor = PortalGreen
                    ),
                    value = when (status) {
                        true -> "✅ Alive"
                        false -> "💀 Dead"
                        null -> "❓ Not selected"
                    },
                    onValueChange = {},
                    label = {
                        Text(
                            text = "💚 Status",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    },
                    trailingIcon = {
                        Icon(
                            modifier = Modifier
                                .rotate(if (statusExpended) 180f else 0f),
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = null
                        )
                    },
                    textStyle = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                DropdownMenu(
                    modifier = Modifier
                        .exposedDropdownSize()
                        .background(SpaceDark),
                    expanded = statusExpended,
                    onDismissRequest = { statusExpended = false }
                ) {
                    DropdownMenuItem(
                        text = {
                            Text(
                                "✅ Alive",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            status = true
                            statusExpended = false
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                "💀 Dead",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            status = false
                            statusExpended = false
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                "❓ Not selected",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            status = null
                            statusExpended = false
                        }
                    )
                }
            }

            var gender by remember { mutableStateOf<CharacterGender?>(null) }
            var genderExpended by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                modifier = Modifier,
                expanded = genderExpended,
                onExpandedChange = {
                    genderExpended = !genderExpended
                }
            ) {
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            type = MenuAnchorType.PrimaryEditable
                        ),
                    readOnly = true,
                    colors = TextFieldDefaults.colors(
                        unfocusedLabelColor = PortalGreen,
                        disabledLabelColor = PortalGreen,
                        disabledContainerColor = SpaceDark.copy(alpha = 0.6f),
                        unfocusedContainerColor = SpaceDark.copy(alpha = 0.6f),
                        focusedContainerColor = SpaceDark.copy(alpha = 0.8f),
                        disabledTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedTextColor = TextPrimary,
                        disabledPlaceholderColor = TextSecondary,
                        unfocusedPlaceholderColor = TextSecondary,
                        focusedPlaceholderColor = TextSecondary,
                        disabledTrailingIconColor = PortalGreen,
                        unfocusedTrailingIconColor = PortalGreen,
                        focusedTrailingIconColor = SlimeGreen,
                        disabledIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                        unfocusedIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                        focusedIndicatorColor = PortalGreen,
                        cursorColor = PortalGreen
                    ),
                    value = when (gender) {
                        null -> "❓ Not selected"
                        CharacterGender.Male -> "👨 Male"
                        CharacterGender.Female -> "👩 Female"
                        CharacterGender.Unknown -> "🤷 Unknown"
                    },
                    onValueChange = {},
                    label = {
                        Text(
                            text = "🧬 Gender",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    },
                    trailingIcon = {
                        Icon(
                            modifier = Modifier
                                .rotate(if (genderExpended) 180f else 0f),
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = null
                        )
                    },
                    textStyle = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                DropdownMenu(
                    modifier = Modifier
                        .exposedDropdownSize()
                        .background(SpaceDark),
                    expanded = genderExpended,
                    onDismissRequest = { genderExpended = false }
                ) {
                    DropdownMenuItem(
                        text = {
                            Text(
                                "👨 Male",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            gender = CharacterGender.Male
                            genderExpended = false
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                "👩 Female",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            gender = CharacterGender.Female
                            genderExpended = false
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                "🤷 Unknown",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            gender = CharacterGender.Unknown
                            genderExpended = false
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                "❓ Not selected",
                                color = TextPrimary,
                                fontSize = 16.sp
                            )
                        },
                        onClick = {
                            gender = null
                            genderExpended = false
                        }
                    )
                }
            }

            Box(
                modifier = Modifier
            ) {
                var species by remember { mutableStateOf("") }

                TextField(
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = SpaceDark.copy(alpha = 0.6f),
                        focusedContainerColor = SpaceDark.copy(alpha = 0.8f),
                        unfocusedTextColor = TextPrimary,
                        focusedTextColor = TextPrimary,
                        unfocusedPlaceholderColor = TextSecondary,
                        focusedPlaceholderColor = TextSecondary,
                        unfocusedLabelColor = PortalGreen,
                        focusedLabelColor = SlimeGreen,
                        unfocusedTrailingIconColor = TextSecondary,
                        focusedTrailingIconColor = PortalGreen,
                        unfocusedIndicatorColor = PortalGreen.copy(alpha = 0.5f),
                        focusedIndicatorColor = PortalGreen,
                        cursorColor = PortalGreen
                    ),
                    value = species,
                    onValueChange = { species = it },
                    label = {
                        Text(
                            text = "🧪 Species",
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    },
                    placeholder = {
                        Text(
                            text = "Enter species...",
                            style = TextStyle(
                                fontSize = 18.sp,
                            )
                        )
                    },
                    textStyle = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }
    }
}


@Preview
@Composable
fun FilterScreenPreview() {
    val navController = rememberNavController()
    RickAndMortiMobileTheme {
        FilterScreen(
            navController = navController,
        )

    }
}


