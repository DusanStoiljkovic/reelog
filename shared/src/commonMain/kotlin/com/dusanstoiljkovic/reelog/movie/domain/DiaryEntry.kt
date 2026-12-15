package com.dusanstoiljkovic.reelog.movie.domain

data class DiaryEntry(
    val id: Long = 0,
    val movieId: Int,
    val title: String,
    val posterUrl: String?,
    val year: Int? = null,
    val rating: Double,
    val note: String? = null,
    val watchedAt: Long,
    val runtimeMinutes: Int? = null,
    val genres: List<String> = emptyList()
)
