package com.dusanstoiljkovic.reelog.core.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

enum class PillStyle {
    /** Pink, the main action ("Add to watchlist", "Try again"). */
    Primary,
    /** Dark pink, a chosen state ("In your watchlist"). */
    Tonal,
    /** Grey fill ("Mark as watched"). */
    Secondary,
    /** Outline only ("Watch trailer"). */
    Outlined,
    /** Pink text, no background ("Open My Movies"). */
    Text,
}

/** Fully rounded button from the design, with an optional icon before and after the label. */
@Composable
fun PillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: PillStyle = PillStyle.Primary,
    icon: DrawableResource? = null,
    trailingIcon: DrawableResource? = null,
    height: Dp = 48.dp,
    enabled: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    val (container, content) = when (style) {
        PillStyle.Primary -> colors.primary to colors.onPrimary
        PillStyle.Tonal -> colors.primaryContainer to colors.onPrimaryContainer
        PillStyle.Secondary -> colors.surfaceVariant to colors.onSurface
        PillStyle.Outlined -> Color.Transparent to colors.onSurface
        PillStyle.Text -> Color.Transparent to colors.primary
    }
    val border = if (style == PillStyle.Outlined) BorderStroke(1.dp, colors.outline) else null
    val padding = when {
        style == PillStyle.Text -> PaddingValues(horizontal = 12.dp)
        icon != null -> PaddingValues(start = 20.dp, end = 24.dp)
        else -> PaddingValues(horizontal = 24.dp)
    }
    val isMain = style == PillStyle.Primary || style == PillStyle.Tonal

    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .height(height)
            .alpha(if (enabled) 1f else 0.38f),
        shape = CircleShape,
        color = container,
        contentColor = content,
        border = border,
    ) {
        Row(
            modifier = Modifier.padding(padding),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(20.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = if (isMain || style == PillStyle.Text) 15.sp else 14.sp,
                    fontWeight = if (isMain) FontWeight.Bold else FontWeight.SemiBold,
                ),
                maxLines = 1,
            )
            if (trailingIcon != null) {
                Icon(painterResource(trailingIcon), contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}
