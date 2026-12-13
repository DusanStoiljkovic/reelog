package com.dusanstoiljkovic.reelog.movie.presentation.discover

import com.dusanstoiljkovic.reelog.core.domain.DataError
import com.dusanstoiljkovic.reelog.movie.domain.Movie

data class DiscoverUiState(
    val trending: List<Movie> = emptyList(),
    val nowPlaying: List<Movie> = emptyList(),
    val upNext: Movie? = null,
    val isLoading: Boolean = true,
    val error: DataError? = null
)