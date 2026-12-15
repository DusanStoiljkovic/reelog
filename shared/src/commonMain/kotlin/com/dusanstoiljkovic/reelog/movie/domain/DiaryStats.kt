package com.dusanstoiljkovic.reelog.movie.domain

import com.dusanstoiljkovic.reelog.core.domain.toUtcDate
import kotlin.math.roundToInt

data class GenreCount(val genre: String, val count: Int)

data class DiaryStats(
    val filmsCount: Int,
    val hoursWatched: Int,
    val averageRating: Double?,
    val topGenres: List<GenreCount>,
    val filmsPerMonth: List<Int>
)

fun calculateStats(entries: List<DiaryEntry>, year: Int): DiaryStats {
    val yearEntries = entries.filter { it.watchedAt.toUtcDate().year == year }

    val minutes = yearEntries.sumOf { it.runtimeMinutes ?: 0}

    val ratings = yearEntries.map { it.rating}
    val average = if (ratings.isEmpty()) null else (ratings.average() * 10).roundToInt() / 10.0

    val topGenres = yearEntries.flatMap { it.genres}
        .groupingBy { it }.eachCount()
        .map { (genre, count) -> GenreCount(genre, count) }
        .sortedByDescending { it.count }
        .take(5)

    val filmsPerMonth = List(12) { monthIndex ->
        yearEntries.count { it.watchedAt.toUtcDate().month.ordinal == monthIndex }
    }

    return DiaryStats(
        filmsCount = yearEntries.size,
        hoursWatched = (minutes / 60.0).roundToInt(),
        averageRating = average,
        topGenres = topGenres,
        filmsPerMonth = filmsPerMonth
    )
}
