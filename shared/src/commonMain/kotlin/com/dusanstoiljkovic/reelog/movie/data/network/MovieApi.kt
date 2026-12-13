package com.dusanstoiljkovic.reelog.movie.data.network

import com.dusanstoiljkovic.reelog.movie.data.dto.MovieDetailsDto
import com.dusanstoiljkovic.reelog.movie.data.dto.MovieSearchResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MovieApi(private val httpClient: HttpClient) {
    suspend fun searchMovies(query: String, page: Int = 1): MovieSearchResponseDto {
        return httpClient.get("search/movie") {
            parameter("query", query)
            parameter("page", page)
            parameter("include_adult", false)
        }.body()
    }

    suspend fun getMovieDetails(movieId: Int): MovieDetailsDto {
        return httpClient.get("movie/$movieId").body()
    }

    suspend fun getTrending(): MovieSearchResponseDto {
        return httpClient.get("trending/movie/week").body()
    }

    suspend fun getNowPlaying(): MovieSearchResponseDto {
        return httpClient.get("movie/now_playing").body()
    }

}