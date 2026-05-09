package com.example.grama_vasathi.ui.shared

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.grama_vasathi.ui.theme.GramaVasathiThemeExtended

@Composable
fun ScoreRing(
    score: Int,
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
    strokeWidth: Dp = 12.dp,
    animated: Boolean = true
) {
    val extColors = GramaVasathiThemeExtended.colors
    val ringColor = when {
        score >= 91 -> extColors.scoreGold
        score in 71..90 -> extColors.scoreGreen
        score in 41..70 -> extColors.scoreAmber
        else -> extColors.scoreRed
    }
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    val animatedProgress = remember { Animatable(0f) }
    LaunchedEffect(score) {
        animatedProgress.snapTo(0f)
        animatedProgress.animateTo(
            targetValue = score / 100f,
            animationSpec = tween(
                durationMillis = if (animated) 600 else 0,
                easing = FastOutSlowInEasing
            )
        )
    }

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            // Background track
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )
            // Score arc
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress.value,
                useCenter = false,
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )
        }
        Text(
            text = "${(animatedProgress.value * 100).toInt()}%",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = (size.value / 5).sp
            ),
            color = ringColor
        )
    }
}

@Composable
fun ScoreRingSmall(
    score: Int,
    modifier: Modifier = Modifier
) {
    ScoreRing(
        score = score,
        modifier = modifier,
        size = 48.dp,
        strokeWidth = 5.dp,
        animated = false
    )
}

fun getScoreBadgeLabel(score: Int): String {
    return when {
        score >= 91 -> "Star Host"
        score in 71..90 -> "Ready"
        score in 41..70 -> "Growing"
        else -> "Beginner"
    }
}

fun getScoreBadgeColor(score: Int, extColors: com.example.grama_vasathi.ui.theme.ExtendedColors): Color {
    return when {
        score >= 91 -> extColors.scoreGold
        score in 71..90 -> extColors.scoreGreen
        score in 41..70 -> extColors.scoreAmber
        else -> extColors.scoreRed
    }
}
