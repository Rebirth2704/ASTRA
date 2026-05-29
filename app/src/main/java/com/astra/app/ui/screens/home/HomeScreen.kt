package com.astra.app.ui.screens.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.UiState
import com.astra.app.ui.components.*
import com.astra.app.ui.navigation.Screen
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val colors = AstraTheme.colors
    val apodState by viewModel.apodState.collectAsStateWithLifecycle()
    val recentApods by viewModel.recentApods.collectAsStateWithLifecycle()

    val currentRoute = navController.currentBackStackEntry?.destination?.route

    Box(modifier = Modifier.fillMaxSize()) {
        StarFieldBackground(modifier = Modifier.fillMaxSize())

        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AstraBottomBar(
                    currentRoute = Screen.Home.route,
                    items        = bottomNavItems(),
                    onItemClick  = { route ->
                        if (route != Screen.Home.route) {
                            navController.navigate(route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        }
                    },
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = padding.calculateBottomPadding()),
            ) {
                // Header
                AstraTopBar(
                    title    = "Astra",
                    subtitle = "NASA Space Explorer",
                    actions  = {
                        IconButton(onClick = { navController.navigate(Screen.Favorites.route) }) {
                            Icon(Icons.Outlined.FavoriteBorder, "Favorites", tint = colors.moonGlow)
                        }
                    }
                )

                // APOD Hero
                when (val state = apodState) {
                    is UiState.Loading -> ApodHeroSkeleton()
                    is UiState.Success -> ApodHero(
                        apod           = state.data,
                        onFavoriteClick = { viewModel.toggleFavorite(state.data) },
                        onClick         = {
                            navController.navigate(
                                Screen.ImageDetail.createRoute(
                                    imageUrl = state.data.hdUrl ?: state.data.url,
                                    title    = state.data.title,
                                    subtitle = state.data.date,
                                )
                            )
                        }
                    )
                    is UiState.Error -> ErrorState(
                        message  = state.message,
                        onRetry  = { viewModel.loadData() },
                        modifier = Modifier.padding(32.dp),
                    )
                    else -> {}
                }

                Spacer(Modifier.height(32.dp))

                // Recent gallery
                SectionLabel(
                    text     = "Recent Discoveries",
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
                Spacer(Modifier.height(16.dp))

                when (val state = recentApods) {
                    is UiState.Loading -> {
                        Column(
                            modifier            = Modifier.padding(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            repeat(3) {
                                ShimmerCard(modifier = Modifier.fillMaxWidth().height(160.dp))
                            }
                        }
                    }
                    is UiState.Success -> {
                        Column(
                            modifier            = Modifier.padding(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            state.data.drop(1).forEach { apod ->
                                CosmicImageCard(
                                    imageUrl  = apod.hdUrl ?: apod.url,
                                    title     = apod.title,
                                    subtitle  = apod.date,
                                    isFavorite = apod.isFavorite,
                                    onFavoriteClick = { viewModel.toggleFavorite(apod) },
                                    onClick   = {
                                        navController.navigate(
                                            Screen.ImageDetail.createRoute(
                                                imageUrl = apod.hdUrl ?: apod.url,
                                                title    = apod.title,
                                                subtitle = apod.date,
                                            )
                                        )
                                    },
                                    modifier  = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }
                    else -> {}
                }

                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Composable
private fun ApodHero(
    apod: ApodModel,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography

    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        // Full-bleed image
        AsyncImage(
            model              = apod.hdUrl ?: apod.url,
            contentDescription = apod.title,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxWidth().height(520.dp),
        )

        // Gradient overlay
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(520.dp)
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            0.5f to AstraColors.VoidBlack.copy(alpha = 0.2f),
                            1.0f to AstraColors.VoidBlack,
                        )
                    )
                )
        )

        // Badge
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp)
                .statusBarsPadding()
                .clip(RoundedCornerShape(50.dp))
                .background(colors.pulsarBlue.copy(alpha = 0.85f))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text  = "✦  TODAY'S COSMOS",
                style = typography.labelSmall.copy(letterSpacing = androidx.compose.ui.unit.TextUnit.Unspecified),
                color = colors.starWhite,
            )
        }

        // Favorite button
        IconButton(
            onClick  = onFavoriteClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .statusBarsPadding()
                .clip(RoundedCornerShape(50.dp))
                .background(colors.glassWhite),
        ) {
            Icon(
                imageVector        = if (apod.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = "Favorite",
                tint               = if (apod.isFavorite) colors.solarFlare else colors.starWhite,
            )
        }

        // Content overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 20.dp, vertical = 24.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text  = apod.date.uppercase(),
                style = typography.labelSmall,
                color = colors.pulsarBlue,
            )
            Text(
                text     = apod.title,
                style    = typography.headlineLarge,
                color    = colors.starWhite,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text     = apod.explanation,
                style    = typography.bodySmall,
                color    = colors.moonGlow.copy(alpha = 0.85f),
                maxLines = if (expanded) Int.MAX_VALUE else 3,
                overflow = if (expanded) TextOverflow.Visible else TextOverflow.Ellipsis,
                modifier = Modifier.clickable { expanded = !expanded },
            )
            if (!expanded) {
                Text(
                    text     = "Read more",
                    style    = typography.labelLarge,
                    color    = colors.pulsarBlue,
                    modifier = Modifier.clickable { expanded = true },
                )
            }
            apod.copyright?.let {
                Text(
                    text  = "© $it",
                    style = typography.labelSmall,
                    color = colors.nebulaMist.copy(alpha = 0.6f),
                )
            }
        }
    }
}

@Composable
private fun ApodHeroSkeleton() {
    ShimmerCard(
        modifier = Modifier.fillMaxWidth().height(520.dp),
    )
}

fun bottomNavItems() = listOf(
    NavItem(Screen.Home.route,      Icons.Filled.Home,          "Home"),
    NavItem(Screen.Mars.route,      Icons.Filled.Terrain,       "Mars"),
    NavItem(Screen.Asteroids.route, Icons.Filled.Star,          "Asteroids"),
    NavItem(Screen.Favorites.route, Icons.Filled.FavoriteBorder, "Saved"),
)
