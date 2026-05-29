package com.astra.app.ui.screens.detail

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme

@Composable
fun ImageDetailScreen(
    imageUrl: String,
    title: String,
    subtitle: String,
    onBack: () -> Unit,
) {
    val colors     = AstraTheme.colors
    val typography = AstraTheme.typography

    // Pinch-to-zoom state
    var scale  by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    // Entry animation
    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue   = if (visible) 1f else 0f,
        animationSpec = tween(600),
        label         = "detailAlpha",
    )
    LaunchedEffect(Unit) { visible = true }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AstraColors.VoidBlack)
            .alpha(alpha),
    ) {
        // Zoomable image
        AsyncImage(
            model              = imageUrl,
            contentDescription = title,
            contentScale       = ContentScale.Fit,
            modifier           = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale = (scale * zoom).coerceIn(1f, 5f)
                        if (scale > 1f) {
                            offset += pan
                        } else {
                            offset = Offset.Zero
                        }
                    }
                }
                .graphicsLayer {
                    scaleX        = scale
                    scaleY        = scale
                    translationX  = offset.x
                    translationY  = offset.y
                },
        )

        // Top gradient + back button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(AstraColors.VoidBlack.copy(alpha = 0.8f), Color.Transparent)
                    )
                )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            IconButton(
                onClick  = onBack,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(colors.glassWhite),
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = colors.starWhite)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50.dp))
                    .background(colors.glassWhite)
                    .padding(horizontal = 14.dp, vertical = 6.dp),
            ) {
                Text(
                    text  = if (scale > 1f) "Pinch to reset" else "Pinch to zoom",
                    style = typography.labelSmall,
                    color = colors.moonGlow,
                )
            }
        }

        // Bottom gradient + metadata
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, AstraColors.VoidBlack.copy(alpha = 0.95f))
                    )
                )
        ) {
            Column(
                modifier            = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text  = subtitle.uppercase(),
                    style = typography.labelSmall,
                    color = colors.pulsarBlue,
                )
                Text(
                    text  = title,
                    style = typography.headlineMedium,
                    color = colors.starWhite,
                )

                // Decorative separator
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(2.dp)
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(colors.pulsarBlue, colors.auroraViolet)
                            )
                        )
                )
            }
        }
    }
}
