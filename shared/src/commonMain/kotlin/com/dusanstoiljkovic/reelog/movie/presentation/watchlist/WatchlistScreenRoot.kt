package com.dusanstoiljkovic.reelog.movie.presentation.watchlist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dusanstoiljkovic.reelog.movie.presentation.components.MovieListItem
import com.dusanstoiljkovic.reelog.movie.presentation.components.StateMessage

@Composable
fun WatchlistScreenRoot(
    viewModel: WatchlistViewModel,
    onMovieClick: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    WatchlistScreen(state = state, onMovieClick = onMovieClick)
}

@Composable
fun WatchlistScreen(
    state: WatchlistUiState,
    onMovieClick: (Int) -> Unit
) {
    when {
        state.isLoading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.movies.isEmpty() -> {
            StateMessage(title = "Watchlist is empty.", description = "")
        }

        else -> {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(state.movies, key = { it.id }) { movie ->
                    MovieListItem(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}