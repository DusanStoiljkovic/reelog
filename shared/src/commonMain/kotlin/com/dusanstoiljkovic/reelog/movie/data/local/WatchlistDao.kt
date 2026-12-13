package com.dusanstoiljkovic.reelog.movie.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchlistDao {

    @Upsert
    suspend fun add(movie: WatchlistEntity)

    @Query("DELETE FROM WatchlistEntity WHERE id = :id")
    suspend fun remove(id: Int)

    @Query("SELECT * FROM WatchlistEntity ORDER BY addedAt DESC")
    fun getAll(): Flow<List<WatchlistEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM WatchlistEntity WHERE id = :id)")
    fun isInWatchlist(id: Int): Flow<Boolean>
}