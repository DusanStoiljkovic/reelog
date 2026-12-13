package com.dusanstoiljkovic.reelog.movie.data.mappers

import com.dusanstoiljkovic.reelog.movie.data.dto.MovieDto
import com.dusanstoiljkovic.reelog.movie.domain.Movie

fun MovieDto.toMovie(): Movie {
    return Movie(
        id = id,
        title = title,
        year = releaseDate?.take(4)?.toIntOrNull(),
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w342$it"},
        rating = voteAverage,
        overview = overview,
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w780$it" },
    )
}