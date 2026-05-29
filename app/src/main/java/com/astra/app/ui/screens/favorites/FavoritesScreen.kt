package com.astra.app.ui.screens.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.MarsPhotoModel
import com.astra.app.ui.components.*
import com.astra.app.ui.navigation.Screen
import com.astra.app.ui.theme.AstraTheme

@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: FavoritesViewModel = hiltViewModel(),
) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    val apods        by viewModel.favoriteApods.collectAsStateWithLifecycle()
    val marsPhotos   by viewModel.favoriteMarsPhotos.collectAsStateWithLifecycle()

    val totalFavorites = apods.size + marsPhotos.size

    Box(modifier = Modifier.fillMaxSize()) {
        StarFieldBackground(modifier = Modifier.fillMaxSize())
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AstraBottomBar(
                    currentRoute = Screen.Favorites.route,
                    items        = com.astra.app.ui.screens.home.bottomNavItems(),
                    onItemClick  = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState    = true
                        }
                    },
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = padding.calculateBottomPadding()),
            ) {
                AstraTopBar(
                    title    = "Saved",
                    subtitle = "$totalFavorites items across cosmos",
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = colors.moonGlow)
                        }
                    }
                )

                if (totalFavorites == 0) {
                    Box(
                        modifier         = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        EmptyState(
                            icon     = Icons.Filled.Favorite,
                            title    = "Nothing saved yet",
                            subtitle = "Explore the cosmos and save your favorites",
                        )
                    }
                } else {
                    LazyColumn(
                        contentPadding      = PaddingValues(horizontal = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        if (apods.isNotEmpty()) {
                            item {
                                SectionLabel(
                                    text     = "Astronomy Pictures",
                                    modifier = Modifier.padding(vertical = 8.dp),
                                )
                            }
                            items(apods, key = { it.date }) { apod ->
                                CosmicImageCard(
                                    imageUrl        = apod.hdUrl ?: apod.url,
                                    title           = apod.title,
                                    subtitle        = apod.date,
                                    isFavorite      = true,
                                    onFavoriteClick = { viewModel.removeApod(apod) },
                                    onClick         = {
                                        navController.navigate(
                                            Screen.ImageDetail.createRoute(
                                                imageUrl = apod.hdUrl ?: apod.url,
                                                title    = apod.title,
                                                subtitle = apod.date,
                                            )
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }

                        if (marsPhotos.isNotEmpty()) {
                            item {
                                SectionLabel(
                                    text     = "Mars Rover Photos",
                                    modifier = Modifier.padding(vertical = 8.dp),
                                )
                            }
                            items(marsPhotos, key = { it.id }) { photo ->
                                CosmicImageCard(
                                    imageUrl        = photo.imageUrl,
                                    title           = "${photo.rover} — ${photo.camera}",
                                    subtitle        = photo.earthDate,
                                    isFavorite      = true,
                                    onFavoriteClick = { viewModel.removeMarsPhoto(photo) },
                                    onClick         = {
                                        navController.navigate(
                                            Screen.ImageDetail.createRoute(
                                                imageUrl = photo.imageUrl,
                                                title    = "${photo.rover} — ${photo.camera}",
                                                subtitle = photo.earthDate,
                                            )
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }

                        item { Spacer(Modifier.height(80.dp)) }
                    }
                }
            }
        }
    }
}
