package com.dusanstoiljkovic.reelog.core.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    // Bottom bar tabs, in the order from the design
    @Serializable data object Discover : Route
    @Serializable data object Search : Route
    @Serializable data object MyMovies : Route
    @Serializable data object Stats : Route
    @Serializable data class MovieDetails(val movieId: Int) : Route
    @Serializable data object About : Route
}