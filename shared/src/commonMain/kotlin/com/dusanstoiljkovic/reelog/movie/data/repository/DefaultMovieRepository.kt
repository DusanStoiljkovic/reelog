package com.dusanstoiljkovic.reelog.movie.data.repository

import com.dusanstoiljkovic.reelog.core.data.safeCall
import com.dusanstoiljkovic.reelog.movie.data.network.MovieApi
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.core.domain.Result
import com.dusanstoiljkovic.reelog.movie.data.mappers.toMovie

class DefaultMovieRepository(private val movieApi: MovieApi) : MovieRepository {
    override suspend fun searchMovies(query: String): Result<List<Movie>> {
       return safeCall { movieApi.searchMovies(query).results.map { it.toMovie() } }
    }
}