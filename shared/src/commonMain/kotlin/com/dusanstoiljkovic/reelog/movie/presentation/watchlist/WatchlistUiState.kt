package com.dusanstoiljkovic.reelog.movie.presentation.watchlist

import com.dusanstoiljkovic.reelog.movie.domain.Movie

enum class WatchlistSort { DateAdded, ReleaseYear }

data class WatchlistUiState(
    val movies: List<Movie> = emptyList(),
    val sort: WatchlistSort = WatchlistSort.DateAdded,
    val isLoading: Boolean = true,
) {
    /** The repository already returns newest-added first, so DateAdded keeps that order. */
    val sortedMovies: List<Movie>
        get() = when (sort) {
            WatchlistSort.DateAdded -> movies
            WatchlistSort.ReleaseYear -> movies.sortedByDescending { it.year ?: Int.MIN_VALUE }
        }
}
