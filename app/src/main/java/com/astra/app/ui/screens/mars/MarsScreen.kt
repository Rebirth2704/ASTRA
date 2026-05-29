package com.astra.app.ui.screens.mars

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.astra.app.domain.models.MarsPhotoModel
import com.astra.app.domain.models.MarsRover
import com.astra.app.domain.models.UiState
import com.astra.app.ui.components.*
import com.astra.app.ui.navigation.Screen
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme

@Composable
fun MarsScreen(
    navController: NavController,
    viewModel: MarsViewModel = hiltViewModel(),
) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    val photosState   by viewModel.photosState.collectAsStateWithLifecycle()
    val selectedRover by viewModel.selectedRover.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        // Mars-tinted background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            AstraColors.VoidBlack,
                            AstraColors.MarsRed.copy(alpha = 0.08f),
                            AstraColors.DeepSpace,
                        )
                    )
                )
        )
        StarFieldBackground(modifier = Modifier.fillMaxSize())

        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AstraBottomBar(
                    currentRoute = Screen.Mars.route,
                    items = com.astra.app.ui.screens.home.bottomNavItems(),
                    onItemClick  = { route ->
                        if (route != Screen.Mars.route) {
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
                    .padding(bottom = padding.calculateBottomPadding()),
            ) {
                AstraTopBar(
                    title    = "Mars Explorer",
                    subtitle = "Real images from the surface",
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = colors.moonGlow)
                        }
                    }
                )

                // Rover selector tabs
                Row(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    MarsRover.values().forEach { rover ->
                        RoverChip(
                            rover    = rover,
                            selected = rover == selectedRover,
                            onClick  = { viewModel.selectRover(rover) },
                        )
                    }
                }

                // Grid
                when (val state = photosState) {
                    is UiState.Loading -> {
                        LazyVerticalGrid(
                            columns             = GridCells.Fixed(2),
                            contentPadding      = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement   = Arrangement.spacedBy(12.dp),
                        ) {
                            items(8) {
                                ShimmerCard(modifier = Modifier.fillMaxWidth().height(180.dp))
                            }
                        }
                    }
                    is UiState.Success -> {
                        LazyVerticalGrid(
                            columns             = GridCells.Fixed(2),
                            contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement   = Arrangement.spacedBy(12.dp),
                            modifier            = Modifier.fillMaxSize(),
                        ) {
                            items(state.data, key = { it.id }) { photo ->
                                MarsPhotoCard(
                                    photo          = photo,
                                    onFavoriteClick = { viewModel.toggleFavorite(photo) },
                                    onClick         = {
                                        navController.navigate(
                                            Screen.ImageDetail.createRoute(
                                                imageUrl = photo.imageUrl,
                                                title    = "${photo.rover} — ${photo.camera}",
                                                subtitle = photo.earthDate,
                                            )
                                        )
                                    }
                                )
                            }
                            item { Spacer(Modifier.height(80.dp)) }
                            item { Spacer(Modifier.height(80.dp)) }
                        }
                    }
                    is UiState.Error -> ErrorState(
                        message  = state.message,
                        onRetry  = { viewModel.loadPhotos() },
                        modifier = Modifier.padding(32.dp).fillMaxWidth(),
                    )
                    is UiState.Empty -> EmptyState(
                        icon     = Icons.Default.FavoriteBorder,
                        title    = "No photos found",
                        subtitle = "Try another rover or sol",
                        modifier = Modifier.padding(32.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun RoverChip(rover: MarsRover, selected: Boolean, onClick: () -> Unit) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    val bgColor by animateColorAsState(
        targetValue   = if (selected) AstraColors.MarsRed else colors.glassWhite,
        animationSpec = tween(300),
        label         = "roverBg"
    )
    val textColor by animateColorAsState(
        targetValue   = if (selected) colors.starWhite else colors.nebulaMist,
        animationSpec = tween(300),
        label         = "roverText"
    )
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(bgColor)
            .border(1.dp, if (selected) AstraColors.MarsRed else colors.glassBorder, RoundedCornerShape(50.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text = rover.displayName, style = typography.labelLarge, color = textColor)
    }
}

@Composable
private fun MarsPhotoCard(
    photo: MarsPhotoModel,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(colors.cardSurface)
            .border(1.dp, colors.glassBorder, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .fillMaxWidth()
    ) {
        AsyncImage(
            model              = photo.imageUrl,
            contentDescription = "${photo.rover} ${photo.camera}",
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxWidth().height(180.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, AstraColors.VoidBlack.copy(alpha = 0.8f)),
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(10.dp),
        ) {
            Text(
                text     = photo.camera,
                style    = typography.labelLarge,
                color    = colors.starWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text  = photo.earthDate,
                style = typography.labelSmall,
                color = colors.nebulaMist,
            )
        }
        IconButton(
            onClick  = onFavoriteClick,
            modifier = Modifier.align(Alignment.TopEnd).size(36.dp),
        ) {
            Icon(
                imageVector        = if (photo.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = "Favorite",
                tint               = if (photo.isFavorite) AstraColors.SolarFlare else colors.moonGlow,
                modifier           = Modifier.size(18.dp),
            )
        }
    }
}
