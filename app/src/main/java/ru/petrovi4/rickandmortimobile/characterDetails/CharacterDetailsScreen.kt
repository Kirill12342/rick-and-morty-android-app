package ru.petrovi4.rickandmortimobile.characterDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import ru.petrovi4.rickandmortimobile.models.Character
import ru.petrovi4.rickandmortimobile.ui.theme.PortalGreen
import ru.petrovi4.rickandmortimobile.ui.theme.RickAndMortiMobileTheme
import ru.petrovi4.rickandmortimobile.ui.theme.SlimeGreen
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceBlack
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceDark
import ru.petrovi4.rickandmortimobile.ui.theme.SpaceMedium
import ru.petrovi4.rickandmortimobile.ui.theme.TextPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CharacterDetailsScreen(
    navController: NavController,
    character: Character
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
                        text = "🧪 ${character.name}",
                        style = TextStyle(
                            fontSize = 24.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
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
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Image placeholder with portal effect
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    PortalGreen.copy(alpha = 0.3f),
                                    SlimeGreen.copy(alpha = 0.5f),
                                    SpaceDark
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🌀",
                        fontSize = 120.sp
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 8.dp)
                ) {
                    BoxItem("👤 Name: ${character.name}")
                    BoxItem("💚 Status: ${if (character.status) "✅ Alive" else "💀 Dead"}")
                    BoxItem("🧬 Species: ${character.species}")
                    BoxItem("🔬 Type: ${character.type}")
                    BoxItem("⚧ Gender: ${character.gender}")
                    BoxItem("🌍 Origin: ${character.origin}")
                    BoxItem("📍 Location: ${character.location}")
                    BoxItem("📺 Episodes: ${character.episodes}")
                    BoxItem("📅 Added: ${character.added}")
                }
            }
        }
    }
}

@Composable
fun BoxItem(text: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(vertical = 8.dp, horizontal = 8.dp),
        color = SpaceDark.copy(alpha = 0.7f),
        shape = RoundedCornerShape(12.dp),
        shadowElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            SpaceDark.copy(alpha = 0.8f),
                            SpaceMedium.copy(alpha = 0.5f)
                        )
                    )
                )
                .drawBehind {
                    val strokeWidth = 3.dp.toPx()
                    val y = size.height - strokeWidth / 2
                    drawLine(
                        color = Color(0xFF00D9FF),
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = strokeWidth
                    )
                }
                .padding(16.dp)
        ) {
            Text(
                text = text,
                style = TextStyle(
                    fontSize = 20.sp,
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.3.sp
                ),
                modifier = Modifier.align(Alignment.CenterStart)
            )
        }
    }
}


@Preview
@Composable
fun CharacterDetailsPreview() {
    val navController = rememberNavController()
    RickAndMortiMobileTheme {
        CharacterDetailsScreen(
            navController = navController,
            character = Character(
                name = "Rick Sanchez",
                species = "Human",
                status = true,
                gender = "Male",
                image = "",
                type = "-",
                origin = "Mars",
                location = "Moon",
                episodes = 2222,
                added = "01.01.1000",
            )

        )
    }
}


