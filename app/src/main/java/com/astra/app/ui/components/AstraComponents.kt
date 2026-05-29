package com.astra.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material3.placeholder
import com.google.accompanist.placeholder.material3.shimmer

// ─── Star Field Background ────────────────────────────────────────────────────

@Composable
fun StarFieldBackground(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "stars")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue  = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "starAlpha"
    )
    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        AstraColors.VoidBlack,
                        AstraColors.DeepSpace,
                        AstraColors.NebulaBlue.copy(alpha = 0.3f),
                        AstraColors.CosmicPurple.copy(alpha = 0.2f),
                    )
                )
            )
            .drawBehind {
                // Static star field pattern
                val starPositions = listOf(
                    Offset(50f, 120f), Offset(200f, 80f), Offset(320f, 200f),
                    Offset(100f, 350f), Offset(280f, 420f), Offset(150f, 600f),
                    Offset(380f, 550f), Offset(60f, 700f), Offset(250f, 750f),
                    Offset(330f, 900f), Offset(90f, 950f), Offset(410f, 1000f),
                    Offset(170f, 1100f), Offset(300f, 1200f), Offset(40f, 1300f),
                )
                starPositions.forEachIndexed { i, pos ->
                    val starAlpha = if (i % 3 == 0) alpha else if (i % 3 == 1) 1f - alpha + 0.3f else 0.7f
                    drawCircle(color = Color.White.copy(alpha = starAlpha * 0.8f), radius = if (i % 4 == 0) 2f else 1f, center = pos)
                }
            }
    )
}

// ─── Glass Card ───────────────────────────────────────────────────────────────

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = AstraTheme.colors
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(colors.glassWhite)
            .border(1.dp, colors.glassBorder, RoundedCornerShape(cornerRadius))
            .padding(20.dp),
        content = content,
    )
}

// ─── Astra Top Bar ────────────────────────────────────────────────────────────

@Composable
fun AstraTopBar(
    title: String,
    subtitle: String? = null,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (navigationIcon != null) {
            navigationIcon()
            Spacer(Modifier.width(12.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text  = title,
                style = typography.headlineMedium,
                color = colors.starWhite,
            )
            if (subtitle != null) {
                Text(
                    text  = subtitle,
                    style = typography.labelSmall,
                    color = colors.nebulaMist,
                )
            }
        }
        Row(content = actions)
    }
}

// ─── Cosmic Image Card ────────────────────────────────────────────────────────

@Composable
fun CosmicImageCard(
    imageUrl: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false,
    onFavoriteClick: (() -> Unit)? = null,
    onClick: () -> Unit = {},
) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(colors.cardSurface)
            .border(1.dp, colors.glassBorder, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        AsyncImage(
            model             = imageUrl,
            contentDescription = title,
            contentScale      = ContentScale.Crop,
            modifier          = Modifier.fillMaxWidth().height(180.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, colors.voidBlack.copy(alpha = 0.85f)),
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(14.dp)
        ) {
            Text(
                text     = title,
                style    = typography.titleMedium,
                color    = colors.starWhite,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text  = subtitle,
                style = typography.labelSmall,
                color = colors.nebulaMist,
            )
        }
        if (onFavoriteClick != null) {
            IconButton(
                onClick  = onFavoriteClick,
                modifier = Modifier.align(Alignment.TopEnd),
            ) {
                Icon(
                    imageVector        = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint               = if (isFavorite) colors.solarFlare else colors.moonGlow,
                )
            }
        }
    }
}

// ─── Loading Skeleton ─────────────────────────────────────────────────────────

@Composable
fun ShimmerCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .placeholder(
                visible   = true,
                highlight = PlaceholderHighlight.shimmer(),
                color     = AstraColors.CardSurface,
            )
    )
}

// ─── Section Label ────────────────────────────────────────────────────────────

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Row(
        modifier          = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(4.dp, 16.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(colors.pulsarBlue, colors.auroraViolet)
                    ),
                    shape = RoundedCornerShape(2.dp),
                )
        )
        Text(
            text  = text.uppercase(),
            style = typography.labelLarge,
            color = colors.nebulaMist,
        )
    }
}

// ─── Stat Chip ────────────────────────────────────────────────────────────────

@Composable
fun StatChip(
    label: String,
    value: String,
    icon: ImageVector? = null,
    tint: Color = AstraColors.PulsarBlue,
) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(colors.glassWhite)
            .border(1.dp, colors.glassBorder, RoundedCornerShape(50.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(14.dp))
        }
        Column {
            Text(text = label, style = typography.labelSmall, color = colors.nebulaMist)
            Text(text = value, style = typography.labelLarge, color = colors.starWhite)
        }
    }
}

// ─── Hazard Indicator ─────────────────────────────────────────────────────────

@Composable
fun HazardBadge(isPotentiallyHazardous: Boolean) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    val (color, label) = if (isPotentiallyHazardous)
        colors.dangerRed to "HAZARDOUS"
    else
        colors.safeGreen to "SAFE"

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(color.copy(alpha = 0.15f))
            .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(50.dp))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .background(color, CircleShape)
        )
        Text(
            text  = label,
            style = typography.labelSmall,
            color = color,
        )
    }
}

// ─── Pulsing Dot ──────────────────────────────────────────────────────────────

@Composable
fun PulsingDot(color: Color, modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue  = 1.6f,
        animationSpec = infiniteRepeatable(
            animation  = tween(800, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulseScale"
    )
    Box(
        modifier = modifier.size(10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size((10 * scale).dp)
                .background(color.copy(alpha = 0.2f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(6.dp)
                .background(color, CircleShape)
        )
    }
}

// ─── Empty State ──────────────────────────────────────────────────────────────

@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Column(
        modifier              = modifier.fillMaxWidth(),
        horizontalAlignment   = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector        = icon,
            contentDescription = null,
            tint               = colors.nebulaMist.copy(alpha = 0.4f),
            modifier           = Modifier.size(64.dp),
        )
        Text(text = title,    style = typography.headlineSmall, color = colors.moonGlow)
        Text(text = subtitle, style = typography.bodyMedium,    color = colors.nebulaMist)
    }
}

// ─── Error State ──────────────────────────────────────────────────────────────

@Composable
fun ErrorState(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Column(
        modifier            = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Icon(
            imageVector        = Icons.Default.Warning,
            contentDescription = null,
            tint               = colors.dangerRed.copy(alpha = 0.6f),
            modifier           = Modifier.size(48.dp),
        )
        Text(text = "Transmission Error", style = typography.headlineSmall, color = colors.moonGlow)
        Text(text = message, style = typography.bodyMedium, color = colors.nebulaMist)
        Button(
            onClick = onRetry,
            colors  = ButtonDefaults.buttonColors(containerColor = colors.pulsarBlue),
            shape   = RoundedCornerShape(50.dp),
        ) {
            Text("Retry Signal", color = colors.starWhite)
        }
    }
}

// ─── Bottom Nav Bar ───────────────────────────────────────────────────────────

data class NavItem(val route: String, val icon: ImageVector, val label: String)

@Composable
fun AstraBottomBar(currentRoute: String?, items: List<NavItem>, onItemClick: (String) -> Unit) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, colors.voidBlack.copy(alpha = 0.95f))
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            items.forEach { item ->
                val selected = currentRoute == item.route
                val tint = if (selected) colors.pulsarBlue else colors.nebulaMist
                Column(
                    modifier              = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onItemClick(item.route) }
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    horizontalAlignment   = Alignment.CenterHorizontally,
                    verticalArrangement   = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(imageVector = item.icon, contentDescription = item.label, tint = tint, modifier = Modifier.size(22.dp))
                    Text(text = item.label, style = typography.labelSmall, color = tint)
                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(4.dp)
                                .background(colors.pulsarBlue, CircleShape)
                        )
                    }
                }
            }
        }
    }
}
