/**
 * Mathra Music (C) 2026 Denuwan Akash
 * Licensed under GPL-3.0 | See NOTICE for contributors
 *
 * Loading indicators drawn as the logo's five beats. The signatures match
 * CircularProgressIndicator closely enough for the existing call sites.
 */

package com.blazify.music.ui.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

@Composable
private fun beatPhase(): Float {
    val transition = rememberInfiniteTransition(label = "beats")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Restart),
        label = "phase",
    )
    return phase
}

private fun DrawScope.drawBars(color: Color, phase: Float, bottom: Float, maxHeight: Float) {
    val bar = size.width / 7f
    val gap = (size.width - 5 * bar) / 4f
    repeat(5) { i ->
        val wave = abs(sin((phase + i * 0.16f) * PI.toFloat()))
        val height = maxHeight * (0.3f + 0.7f * wave)
        drawRoundRect(
            color = color,
            topLeft = Offset(i * (bar + gap), bottom - height),
            size = Size(bar, height),
            cornerRadius = CornerRadius(bar / 2f),
        )
    }
}

@Composable
fun BlazeLoader(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    strokeWidth: Dp = Dp.Unspecified,
    trackColor: Color = Color.Unspecified,
    strokeCap: StrokeCap = StrokeCap.Round,
) {
    val ink = if (color.isSpecified) color else MaterialTheme.colorScheme.primary
    val phase = beatPhase()
    Canvas(modifier = modifier.size(44.dp)) {
        drawBars(ink, phase, bottom = size.height * 0.9f, maxHeight = size.height * 0.8f)
    }
}

/** Beats over a line: the same motion, marked as saving to the phone. */
@Composable
fun BlazeDownloadLoader(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    strokeWidth: Dp = Dp.Unspecified,
) {
    val ink = if (color.isSpecified) color else MaterialTheme.colorScheme.primary
    val phase = beatPhase()
    Canvas(modifier = modifier.size(44.dp)) {
        drawBars(ink, phase, bottom = size.height * 0.7f, maxHeight = size.height * 0.6f)
        drawRoundRect(
            color = ink,
            topLeft = Offset(0f, size.height * 0.82f),
            size = Size(size.width, size.height * 0.1f),
            cornerRadius = CornerRadius(size.height * 0.05f),
        )
    }
}
