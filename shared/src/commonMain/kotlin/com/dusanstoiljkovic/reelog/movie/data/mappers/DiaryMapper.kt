package com.dusanstoiljkovic.reelog.movie.data.mappers

import com.dusanstoiljkovic.reelog.movie.data.local.DiaryEntity
import com.dusanstoiljkovic.reelog.movie.domain.DiaryEntry

fun DiaryEntity.toDiaryEntry(): DiaryEntry {
    return DiaryEntry(
        id = entryId,
        movieId = movieId,
        title = title,
        posterUrl = posterUrl,
        year = year,
        rating = rating,
        note = note,
        watchedAt = watchedAt
    )
}

fun DiaryEntry.toDiaryEntity(): DiaryEntity {
    return DiaryEntity(
        entryId = id,
        movieId = movieId,
        title = title,
        posterUrl = posterUrl,
        year = year,
        rating = rating,
        note = note,
        watchedAt = watchedAt
    )
}