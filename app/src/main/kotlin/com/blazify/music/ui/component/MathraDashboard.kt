/**
 * Mathra Music (C) 2026 Denuwan Akash
 * Licensed under GPL-3.0 | See NOTICE for contributors
 */

package com.blazify.music.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.blazify.music.R

/** Four shortcuts at the top of Home: what you saved and what you played. */
@Composable
fun MathraDashboard(navController: NavController, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Tile(R.drawable.favorite, R.string.liked, colors.primaryContainer, colors.onPrimaryContainer, Modifier.weight(1f)) {
                navController.navigate("auto_playlist/liked")
            }
            Tile(R.drawable.download, R.string.mathra_downloads, colors.secondaryContainer, colors.onSecondaryContainer, Modifier.weight(1f)) {
                navController.navigate("auto_playlist/downloaded")
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Tile(R.drawable.history, R.string.mathra_history, colors.tertiaryContainer, colors.onTertiaryContainer, Modifier.weight(1f)) {
                navController.navigate("history")
            }
            Tile(R.drawable.stats, R.string.mathra_stats, colors.surfaceContainerHighest, colors.onSurface, Modifier.weight(1f)) {
                navController.navigate("stats")
            }
        }
    }
}

@Composable
private fun Tile(
    icon: Int,
    label: Int,
    background: Color,
    ink: Color,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(background)
            .clickable(onClick = onClick)
            .heightIn(min = 60.dp)
            .padding(horizontal = 16.dp),
    ) {
        Icon(painterResource(icon), contentDescription = null, tint = ink, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(12.dp))
        Text(
            text = stringResource(label),
            color = ink,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
