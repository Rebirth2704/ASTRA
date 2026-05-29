package com.astra.app.ui.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.astra.app.ui.components.StarFieldBackground
import com.astra.app.ui.theme.AstraColors
import com.astra.app.ui.theme.AstraTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val colors = AstraTheme.colors
    val typography = AstraTheme.typography

    var started by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue   = if (started) 1f else 0f,
        animationSpec = tween(1200, easing = EaseInOutSine),
        label         = "alpha"
    )
    val scale by animateFloatAsState(
        targetValue   = if (started) 1f else 0.7f,
        animationSpec = tween(1200, easing = EaseOutCubic),
        label         = "scale"
    )
    val logoAlpha by animateFloatAsState(
        targetValue   = if (started) 1f else 0f,
        animationSpec = tween(800, delayMillis = 400, easing = EaseInOutSine),
        label         = "logoAlpha"
    )

    LaunchedEffect(Unit) {
        started = true
        delay(2400)
        onFinished()
    }

    Box(
        modifier          = Modifier.fillMaxSize(),
        contentAlignment  = Alignment.Center,
    ) {
        StarFieldBackground(modifier = Modifier.fillMaxSize())

        // Nebula glow orb behind logo
        Box(
            modifier = Modifier
                .size(300.dp)
                .alpha(alpha * 0.3f)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            AstraColors.PulsarBlue.copy(alpha = 0.6f),
                            AstraColors.AuroraViolet.copy(alpha = 0.3f),
                            AstraColors.DeepSpace.copy(alpha = 0f),
                        )
                    )
                )
        )

        Column(
            modifier              = Modifier.alpha(alpha).scale(scale),
            horizontalAlignment   = Alignment.CenterHorizontally,
            verticalArrangement   = Arrangement.spacedBy(8.dp),
        ) {
            // Star logo
            Text(
                text      = "✦",
                fontSize  = 64.sp,
                color     = colors.pulsarBlue,
                modifier  = Modifier.alpha(logoAlpha),
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text       = "ASTRA",
                style      = typography.displayMedium.copy(
                    fontWeight    = FontWeight.Light,
                    letterSpacing = 16.sp,
                    fontSize      = 36.sp,
                ),
                color      = colors.starWhite,
            )

            Text(
                text  = "NASA SPACE EXPLORER",
                style = typography.labelLarge.copy(letterSpacing = 6.sp),
                color = colors.nebulaMist.copy(alpha = 0.7f),
            )
        }
    }
}
