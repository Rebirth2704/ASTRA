package com.astra.app.ui.screens.asteroids

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.astra.app.domain.models.AsteroidModel
import com.astra.app.domain.models.UiState
import com.astra.app.ui.components.*
import com.astra.app.ui.navigation.Screen
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme
import kotlin.math.roundToInt

@Composable
fun AsteroidsScreen(
    navController: NavController,
    viewModel: AsteroidsViewModel = hiltViewModel(),
) {
    val colors        = AstraTheme.colors
    val typography    = AstraTheme.typography
    val asteroidsState by viewModel.asteroidsState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            AstraColors.VoidBlack,
                            AstraColors.CosmicPurple.copy(alpha = 0.15f),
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
                    currentRoute = Screen.Asteroids.route,
                    items        = asteroidNavItems(),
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
                    title    = "Asteroid Tracker",
                    subtitle = "Near Earth Objects · Last 7 Days",
                )

                when (val state = asteroidsState) {
                    is UiState.Loading -> {
                        Column(
                            modifier = Modifier.padding(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            repeat(5) {
                                ShimmerCard(modifier = Modifier.fillMaxWidth().height(140.dp))
                            }
                        }
                    }
                    is UiState.Success -> {
                        val hazardous = state.data.count { it.isPotentiallyHazardous }
                        // Summary header
                        SummaryHeader(total = state.data.size, hazardous = hazardous)
                        Spacer(Modifier.height(12.dp))
                        LazyColumn(
                            contentPadding      = PaddingValues(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier            = Modifier.fillMaxSize(),
                        ) {
                            items(state.data, key = { it.id }) { asteroid ->
                                AsteroidCard(asteroid = asteroid)
                            }
                            item { Spacer(Modifier.height(80.dp)) }
                        }
                    }
                    is UiState.Error -> ErrorState(
                        message  = state.message,
                        onRetry  = { viewModel.load() },
                        modifier = Modifier.padding(32.dp).fillMaxWidth(),
                    )
                    else -> {}
                }
            }
        }
    }
}

@Composable
private fun SummaryHeader(total: Int, hazardous: Int) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    Row(
        modifier = Modifier.padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        GlassCard(modifier = Modifier.weight(1f)) {
            Text(text = "$total", style = typography.displayMedium, color = colors.starWhite)
            Text(text = "Total Objects", style = typography.labelSmall, color = colors.nebulaMist)
        }
        GlassCard(modifier = Modifier.weight(1f)) {
            Text(text = "$hazardous", style = typography.displayMedium, color = AstraColors.DangerRed)
            Text(text = "Potentially Hazardous", style = typography.labelSmall, color = colors.nebulaMist)
        }
    }
}

@Composable
private fun AsteroidCard(asteroid: AsteroidModel) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography

    val borderColor = if (asteroid.isPotentiallyHazardous)
        AstraColors.DangerRed.copy(alpha = 0.3f)
    else
        colors.glassBorder

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.cardSurface)
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Header row
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text  = asteroid.name,
                    style = typography.titleLarge,
                    color = colors.starWhite,
                )
                Text(
                    text  = "Approaching ${asteroid.orbitingBody} · ${asteroid.closeApproachDate}",
                    style = typography.labelSmall,
                    color = colors.nebulaMist,
                )
            }
            Spacer(Modifier.width(12.dp))
            HazardBadge(isPotentiallyHazardous = asteroid.isPotentiallyHazardous)
        }

        // Divider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(colors.glassBorder)
        )

        // Stats row
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            AsteroidStat(
                label = "Diameter",
                value = "${formatKm(asteroid.estimatedDiameterMinKm)}–${formatKm(asteroid.estimatedDiameterMaxKm)} km",
            )
            AsteroidStat(
                label = "Velocity",
                value = "${formatLarge(asteroid.relativeVelocityKmH)} km/h",
            )
            AsteroidStat(
                label = "Miss Distance",
                value = "${formatLarge(asteroid.missDistanceKm)} km",
            )
        }

        // Danger bar
        DangerBar(missDistanceKm = asteroid.missDistanceKm)
    }
}

@Composable
private fun AsteroidStat(label: String, value: String) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, style = typography.mono, color = colors.pulsarBlue)
        Text(text = label, style = typography.labelSmall, color = colors.nebulaMist)
    }
}

@Composable
private fun DangerBar(missDistanceKm: Double) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography
    // Normalize: < 1M km = close, > 10M km = far
    val normalized = ((missDistanceKm / 10_000_000.0).coerceIn(0.0, 1.0)).toFloat()
    val barColor = when {
        normalized < 0.1f -> AstraColors.DangerRed
        normalized < 0.4f -> AstraColors.WarnAmber
        else              -> AstraColors.SafeGreen
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(text = "PROXIMITY", style = typography.labelSmall, color = colors.nebulaMist)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(colors.glassWhite)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(normalized)
                    .height(4.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(AstraColors.DangerRed, barColor)
                        )
                    )
            )
        }
    }
}

private fun formatKm(v: Double): String = "%.2f".format(v)
private fun formatLarge(v: Double): String = when {
    v >= 1_000_000 -> "${"%.1f".format(v / 1_000_000)}M"
    v >= 1_000     -> "${"%.0f".format(v / 1_000)}K"
    else           -> v.roundToInt().toString()
}

private fun asteroidNavItems() = listOf(
    NavItem(Screen.Home.route,      Icons.Filled.Star, "Home"),
    NavItem(Screen.Mars.route,      Icons.Filled.Speed, "Mars"),
    NavItem(Screen.Asteroids.route, Icons.Filled.Star, "Asteroids"),
    NavItem(Screen.Favorites.route, Icons.Filled.Speed, "Saved"),
).let {
    com.astra.app.ui.screens.home.bottomNavItems()
}
