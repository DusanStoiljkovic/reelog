package com.dusanstoiljkovic.reelog.movie.presentation.stats

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.dusanstoiljkovic.reelog.core.presentation.components.ScreenHeader
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_stats

/** Placeholder until the Diary exists: stats are built from watched films. */
@Composable
fun StatsScreen() {
    Column(Modifier.fillMaxSize()) {
        ScreenHeader(title = "Stats")
        StateMessage(
            icon = Res.drawable.ic_stats,
            title = "No stats yet",
            description = "Once you log films you’ve watched, your numbers will show up here.",
        )
    }
}
