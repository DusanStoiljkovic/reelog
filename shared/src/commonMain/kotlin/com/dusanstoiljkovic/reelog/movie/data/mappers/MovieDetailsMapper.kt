package com.dusanstoiljkovic.reelog.movie.data.mappers

import com.dusanstoiljkovic.reelog.movie.data.dto.MovieDetailsDto
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.domain.MovieDetails

fun MovieDetailsDto.toMovieDetails(): MovieDetails {
    return MovieDetails(
        id = id,
        title = title,
        tagline = tagline?.takeIf { it.isNotBlank() },
        overview = overview,
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w342$it" },
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w780$it" },
        year = releaseDate?.take(4)?.toIntOrNull(),
        runtimeMinutes = runtime,
        rating = voteAverage,
        genres = genres.map { it.name },
    )
}

fun MovieDetails.toMovie(): Movie {
    return Movie(
        id = id,
        title = title,
        year = year,
        posterUrl = posterUrl,
        rating = rating,
        overview = overview
    )
}