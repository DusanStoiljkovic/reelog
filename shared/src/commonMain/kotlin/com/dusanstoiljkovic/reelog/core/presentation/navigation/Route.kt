package com.dusanstoiljkovic.reelog.core.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    @Serializable data object Search : Route
    @Serializable data object Watchlist : Route
    @Serializable data object Diary : Route
    @Serializable data object About : Route
    @Serializable data class MovieDetails(val movieId: Int) : Route
}