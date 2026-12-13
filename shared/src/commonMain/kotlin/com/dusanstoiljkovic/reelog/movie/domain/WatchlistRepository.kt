package com.dusanstoiljkovic.reelog.movie.domain

import kotlinx.coroutines.flow.Flow

interface WatchlistRepository {
    fun getWatchlist(): Flow<List<Movie>>
    fun isInWatchlist(id: Int): Flow<Boolean>
    suspend fun add(movie: Movie)
    suspend fun remove(id: Int)
}