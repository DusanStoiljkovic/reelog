package com.dusanstoiljkovic.reelog.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_star
import kotlin.math.roundToInt

/** ★ 7.8 TMDB, or "Not rated yet" when TMDB has no votes. */
@Composable
fun RatingLabel(
    rating: Double,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 13.sp,
) {
    if (rating <= 0.0) {
        Text(
            text = "Not rated yet",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = fontSize),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier,
        )
        return
    }
    val rounded = (rating * 10).roundToInt() / 10.0
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_star),
            contentDescription = null,
            tint = ReelogColors.Star,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = rounded.toString(),
            style = MaterialTheme.typography.bodySmall.copy(fontSize = fontSize, fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = "TMDB",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = fontSize),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
