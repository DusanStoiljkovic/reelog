package com.dusanstoiljkovic.reelog.movie.data.repository

import com.dusanstoiljkovic.reelog.core.data.safeCall
import com.dusanstoiljkovic.reelog.movie.data.network.MovieApi
import com.dusanstoiljkovic.reelog.movie.domain.Movie
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.core.domain.Result
import com.dusanstoiljkovic.reelog.movie.data.mappers.toMovie
import com.dusanstoiljkovic.reelog.movie.data.mappers.toMovieDetails
import com.dusanstoiljkovic.reelog.movie.domain.MovieDetails

class DefaultMovieRepository(private val movieApi: MovieApi) : MovieRepository {
    override suspend fun searchMovies(query: String): Result<List<Movie>> {
       return safeCall { movieApi.searchMovies(query).results.map { it.toMovie() } }
    }

    override suspend fun getMovieDetails(id: Int): Result<MovieDetails> {
        return safeCall { movieApi.getMovieDetails(id).toMovieDetails() }
    }

    override suspend fun getTrending(): Result<List<Movie>> {
        return safeCall { movieApi.getTrending().results.map { it.toMovie() }}
    }

    override suspend fun getNowPlaying(): Result<List<Movie>> {
        return safeCall { movieApi.getNowPlaying().results.map { it.toMovie() }}
    }
}