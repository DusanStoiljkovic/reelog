package com.dusanstoiljkovic.reelog.movie.data.mappers

import com.dusanstoiljkovic.reelog.movie.data.local.WatchlistEntity
import com.dusanstoiljkovic.reelog.movie.domain.Movie

fun Movie.toEntity(addedAt: Long): WatchlistEntity {
    return WatchlistEntity(
        id = id,
        title = title,
        posterUrl = posterUrl,
        year = year,
        rating = rating,
        addedAt = addedAt
    )
}

fun WatchlistEntity.toMovie(): Movie {
    return Movie(
        id = id,
        title = title,
        year = year,
        posterUrl = posterUrl,
        rating = rating,
        overview = ""
    )
}