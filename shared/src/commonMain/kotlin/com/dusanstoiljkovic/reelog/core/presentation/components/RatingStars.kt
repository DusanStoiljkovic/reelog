package com.dusanstoiljkovic.reelog.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogColors
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_star
import reelog.shared.generated.resources.ic_star_outline

/** Read-only row of five stars with half steps, e.g. 3.5 → ★★★½☆ */
@Composable
fun RatingStars(
    rating: Double,
    modifier: Modifier = Modifier,
    starSize: Dp = 14.dp,
) {
    Row(
        modifier = modifier.semantics { contentDescription = "Rated $rating out of 5" },
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        for (star in 1..5) {
            val fill = when {
                rating >= star -> 1f
                rating >= star - 0.5 -> 0.5f
                else -> 0f
            }
            Box(Modifier.size(starSize)) {
                if (fill < 1f) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_star_outline),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                if (fill > 0f) {
                    Box(
                        Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(fill)
                            .clipToBounds(),
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_star),
                            contentDescription = null,
                            tint = ReelogColors.Star,
                            modifier = Modifier
                                .wrapContentWidth(align = Alignment.Start, unbounded = true)
                                .size(starSize),
                        )
                    }
                }
            }
        }
    }
}
