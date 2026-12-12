package com.dusanstoiljkovic.reelog.movie.presentation.search

import com.dusanstoiljkovic.reelog.core.domain.DataError
import com.dusanstoiljkovic.reelog.movie.domain.Movie

data class SearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: DataError? = null,
    val hasSearched: Boolean = false
)