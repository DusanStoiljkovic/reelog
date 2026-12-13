package com.dusanstoiljkovic.reelog.movie.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WatchlistEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val posterUrl: String?,
    val year: Int?,
    val rating: Double,
    val addedAt: Long
)
