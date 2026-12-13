package com.dusanstoiljkovic.reelog.movie.presentation.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.dusanstoiljkovic.reelog.core.presentation.toMessage
import com.dusanstoiljkovic.reelog.movie.domain.MovieDetails
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage
import kotlin.math.roundToInt

@Composable
fun MovieDetailsScreenRoot(
    viewModel: MovieDetailsViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    MovieDetailsScreen(state = state, onBack = onBack, onToggleWatchlist = viewModel::onToggleWatchlist)
}

@Composable
fun MovieDetailsScreen(
    state: MovieDetailsUiState,
    onBack: () -> Unit,
    onToggleWatchlist: () -> Unit
) {
    when {
        state.isLoading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        state.error != null -> {
            StateMessage(
                title = "Something went wrong.",
                description = state.error.toMessage()
            )
        }
        state.movie != null -> {
            MovieDetailsContent(movie = state.movie, onBack = onBack, onToggleWatchlist = onToggleWatchlist, isInWatchList = state.isInWatchlist)
        }
    }
}

@Composable
private fun MovieDetailsContent(
    movie: MovieDetails,
    onBack: () -> Unit,
    isInWatchList: Boolean,
    onToggleWatchlist: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box {
            AsyncImage(
                model = movie.backdropUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
            TextButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .statusBarsPadding()
            ) {
                Text("← Back")
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            val meta = listOfNotNull(
                movie.year?.toString(),
                movie.runtimeMinutes?.let { "$it min" }
            ).joinToString(" · ")
            if (meta.isNotEmpty()) {
                Text(
                    text = meta,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (movie.rating > 0.0) {
                val rounded = (movie.rating * 10).roundToInt() / 10.0
                Text(
                    text = "★ $rounded TMDB",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (movie.genres.isNotEmpty()) {
                Text(
                    text = movie.genres.joinToString(" · "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Button(onClick = onToggleWatchlist) {
                Text(if(isInWatchList) "Remove from watchlist" else "Add to watchlist")
            }

            movie.tagline?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (movie.overview.isNotBlank()) {
                Text(
                    text = movie.overview,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}