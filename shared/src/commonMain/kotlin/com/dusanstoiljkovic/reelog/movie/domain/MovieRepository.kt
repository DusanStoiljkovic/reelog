package com.dusanstoiljkovic.reelog.movie.domain

import com.dusanstoiljkovic.reelog.core.domain.Result

interface MovieRepository {
    suspend fun searchMovies(query: String): Result<List<Movie>>
    suspend fun getMovieDetails(id: Int): Result<MovieDetails>
    suspend fun getTrending(): Result<List<Movie>>
    suspend fun getNowPlaying(): Result<List<Movie>>

}