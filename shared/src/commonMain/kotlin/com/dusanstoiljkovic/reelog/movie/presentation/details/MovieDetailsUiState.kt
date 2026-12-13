package com.dusanstoiljkovic.reelog.movie.presentation.details

import com.dusanstoiljkovic.reelog.core.domain.DataError
import com.dusanstoiljkovic.reelog.movie.domain.MovieDetails


data class MovieDetailsUiState(
    val isLoading: Boolean = true,
    val isInWatchlist: Boolean = false,
    val isWatched: Boolean = false,
    val isWatchedSheetOpen: Boolean = false,
    val movie: MovieDetails? = null,
    val error: DataError? = null
)
