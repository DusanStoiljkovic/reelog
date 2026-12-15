package com.dusanstoiljkovic.reelog.movie.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DiaryEntity(
    @PrimaryKey(autoGenerate = true) val entryId: Long = 0,
    val movieId: Int,
    val title: String,
    val posterUrl: String?,
    val year: Int? = null,
    val rating: Double,
    val note: String? = null,
    val watchedAt: Long,
    val runtimeMinutes: Int? = null,
    val genres: String? = null
)
