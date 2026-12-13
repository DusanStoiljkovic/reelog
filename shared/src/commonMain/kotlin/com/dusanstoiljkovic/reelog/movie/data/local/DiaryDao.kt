package com.dusanstoiljkovic.reelog.movie.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface DiaryDao {
    @Upsert
    suspend fun add(movie: DiaryEntity)

    @Query("DELETE FROM DiaryEntity WHERE entryId = :entryId")
    suspend fun remove(entryId: Long)

    @Query("SELECT * FROM DiaryEntity ORDER BY watchedAt DESC")
    fun getAll(): Flow<List<DiaryEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM DiaryEntity WHERE movieId = :movieId)")
    fun isWatched(movieId: Int): Flow<Boolean>
}