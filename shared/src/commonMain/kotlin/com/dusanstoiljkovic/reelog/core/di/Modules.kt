package com.dusanstoiljkovic.reelog.core.di

import com.dusanstoiljkovic.reelog.core.data.HttpClientFactory
import com.dusanstoiljkovic.reelog.core.data.createHttpEngine
import com.dusanstoiljkovic.reelog.movie.data.network.MovieApi
import com.dusanstoiljkovic.reelog.movie.data.repository.DefaultMovieRepository
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchViewModel
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val networkModule = module {
    single { HttpClientFactory.create(createHttpEngine()) }
}

val movieModule = module {
    single { MovieApi(get()) }
    single<MovieRepository> { DefaultMovieRepository(get()) }
    viewModel { SearchViewModel(get()) }
    viewModel { MovieDetailsViewModel(get(), get()) }
}