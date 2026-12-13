package com.dusanstoiljkovic.reelog.movie.presentation.watchlist

import com.dusanstoiljkovic.reelog.movie.domain.Movie

data class WatchlistUiState(
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = true
)
