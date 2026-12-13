package com.dusanstoiljkovic.reelog.movie.domain

data class Movie(
    val id: Int,
    val title: String,
    val year: Int?,
    val posterUrl: String?,
    val rating: Double,
    val overview: String,
    val backdropUrl: String? = null
)
