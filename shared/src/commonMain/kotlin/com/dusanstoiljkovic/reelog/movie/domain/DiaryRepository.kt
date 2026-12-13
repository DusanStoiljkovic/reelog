package com.dusanstoiljkovic.reelog.movie.domain

import kotlinx.coroutines.flow.Flow

interface DiaryRepository {
    fun getDiary(): Flow<List<DiaryEntry>>
    fun isWatched(movieId: Int): Flow<Boolean>
    suspend fun add(entry: DiaryEntry)
    suspend fun delete(id: Long)
}