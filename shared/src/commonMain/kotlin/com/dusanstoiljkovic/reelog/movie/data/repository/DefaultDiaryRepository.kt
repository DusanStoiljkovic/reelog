package com.dusanstoiljkovic.reelog.movie.data.repository

import com.dusanstoiljkovic.reelog.movie.data.local.DiaryDao
import com.dusanstoiljkovic.reelog.movie.data.mappers.toDiaryEntity
import com.dusanstoiljkovic.reelog.movie.data.mappers.toDiaryEntry
import com.dusanstoiljkovic.reelog.movie.domain.DiaryEntry
import com.dusanstoiljkovic.reelog.movie.domain.DiaryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultDiaryRepository(private val dao: DiaryDao) : DiaryRepository {
    override fun getDiary(): Flow<List<DiaryEntry>> {
        return dao.getAll().map { list -> list.map { it.toDiaryEntry()}}
    }

    override fun isWatched(movieId: Int): Flow<Boolean> {
        return dao.isWatched(movieId)
    }

    override suspend fun add(entry: DiaryEntry) {
        dao.add(entry.toDiaryEntity())
    }

    override suspend fun delete(id: Long) {
        dao.remove(id)
    }
}