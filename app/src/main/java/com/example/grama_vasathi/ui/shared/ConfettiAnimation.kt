package com.example.grama_vasathi.ui.shared

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

data class ConfettiParticle(
    val x: Float,
    val y: Float,
    val angle: Float,
    val speed: Float,
    val color: Color,
    val size: Float
)

@Composable
fun ConfettiAnimation(
    trigger: Boolean,
    modifier: Modifier = Modifier
) {
    if (!trigger) return

    val confettiColors = listOf(
        Color(0xFFF9A825),
        Color(0xFFFF7043),
        Color(0xFF66BB6A),
        Color(0xFF42A5F5),
        Color(0xFFAB47BC),
        Color(0xFFFFCA28),
        Color(0xFFEF5350),
        Color(0xFF26C6DA)
    )

    val particles = remember {
        List(20) {
            ConfettiParticle(
                x = Random.nextFloat(),
                y = Random.nextFloat() * 0.3f,
                angle = Random.nextFloat() * 360f,
                speed = 200f + Random.nextFloat() * 300f,
                color = confettiColors[Random.nextInt(confettiColors.size)],
                size = 6f + Random.nextFloat() * 10f
            )
        }
    }

    val progress = remember { Animatable(0f) }
    LaunchedEffect(trigger) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = LinearEasing)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val centerX = size.width / 2
        val centerY = size.height * 0.3f
        val t = progress.value
        val alpha = (1f - t).coerceIn(0f, 1f)

        particles.forEach { p ->
            val rad = Math.toRadians(p.angle.toDouble())
            val dx = (cos(rad) * p.speed * t).toFloat()
            val dy = (sin(rad) * p.speed * t + 200f * t * t).toFloat()
            val px = centerX + (p.x - 0.5f) * size.width * 0.5f + dx
            val py = centerY + p.y * size.height * 0.2f + dy

            drawCircle(
                color = p.color.copy(alpha = alpha),
                radius = p.size,
                center = Offset(px, py)
            )
        }
    }
}
