package com.dusanstoiljkovic.reelog.movie.domain

data class MovieDetails(
    val id: Int,
    val title: String,
    val tagline: String?,
    val overview: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val year: Int?,
    val runtimeMinutes: Int?,
    val rating: Double,
    val genres: List<String>
)
