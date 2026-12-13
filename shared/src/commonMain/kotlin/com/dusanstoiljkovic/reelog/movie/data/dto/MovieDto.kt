package com.dusanstoiljkovic.reelog.movie.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDto(
    val id: Int,
    val title: String,
    @SerialName("release_date")
    val releaseDate: String? = null,
    @SerialName("poster_path")
    val posterPath: String? = null,
    @SerialName("vote_average") val voteAverage: Double = 0.0,
    val overview: String,
    @SerialName("backdrop_path")
    val backdropPath: String? = null
)
