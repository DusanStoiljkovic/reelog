package com.dusanstoiljkovic.reelog.movie.data.repository

import com.dusanstoiljkovic.reelog.movie.data.local.WatchlistDao
import com.dusanstoiljkovic.reelog.movie.data.mappers.toEntity
import com.dusanstoiljkovic.reelog.movie.data.mappers.toMovie
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Clock

class DefaultWatchlistRepository(private val dao: WatchlistDao) : WatchlistRepository {
    override fun getWatchlist(): Flow<List<Movie>> {
        return dao.getAll().map { list -> list.map { it.toMovie() }}
    }

    override fun isInWatchlist(id: Int): Flow<Boolean> {
        return dao.isInWatchlist(id)
    }

    override suspend fun add(movie: Movie) {
        dao.add(movie.toEntity(addedAt = Clock.System.now().toEpochMilliseconds()))
    }

    override suspend fun remove(id: Int) {
        dao.remove(id)
    }

}