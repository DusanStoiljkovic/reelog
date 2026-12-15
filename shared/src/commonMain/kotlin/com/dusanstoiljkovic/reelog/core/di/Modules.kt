package com.dusanstoiljkovic.reelog.core.di

import com.dusanstoiljkovic.reelog.core.data.DefaultSettingsRepository
import com.dusanstoiljkovic.reelog.core.data.HttpClientFactory
import com.dusanstoiljkovic.reelog.core.data.createHttpEngine
import com.dusanstoiljkovic.reelog.core.domain.SettingsRepository
import com.dusanstoiljkovic.reelog.core.presentation.theme.ThemeViewModel
import com.dusanstoiljkovic.reelog.movie.data.local.AppDatabase
import com.dusanstoiljkovic.reelog.movie.data.local.createRoomDatabase
import com.dusanstoiljkovic.reelog.movie.data.network.MovieApi
import com.dusanstoiljkovic.reelog.movie.data.repository.DefaultMovieRepository
import com.dusanstoiljkovic.reelog.movie.data.repository.DefaultWatchlistRepository
import com.dusanstoiljkovic.reelog.movie.domain.MovieRepository
import com.dusanstoiljkovic.reelog.movie.domain.WatchlistRepository
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchViewModel
import com.dusanstoiljkovic.reelog.movie.data.local.DatabaseFactory
import com.dusanstoiljkovic.reelog.movie.data.repository.DefaultDiaryRepository
import com.dusanstoiljkovic.reelog.movie.domain.DiaryRepository
import com.dusanstoiljkovic.reelog.movie.presentation.diary.DiaryViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.discover.DiscoverViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.stats.StatsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.watchlist.WatchlistViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val networkModule = module {
    single { HttpClientFactory.create(createHttpEngine()) }
}

val movieModule = module {
    single { MovieApi(get()) }
    single<MovieRepository> { DefaultMovieRepository(get()) }
    viewModel { SearchViewModel(get()) }
    viewModel { MovieDetailsViewModel(get(), get(), watchlistRepository = get(), get())}
    viewModel { WatchlistViewModel(get()) }
    viewModel { DiscoverViewModel(get(), get()) }
    viewModel { DiaryViewModel(get()) }
    viewModel { StatsViewModel(get()) }
}

val databaseModule = module {
    single { createRoomDatabase(get<DatabaseFactory>()) }
    single { get<AppDatabase>().watchlistDao() }
    single<WatchlistRepository> { DefaultWatchlistRepository(get()) }
    single { get<AppDatabase>().diaryDao() }
    singleOf(::DefaultDiaryRepository) { bind<DiaryRepository>()}
}

val settingsModule = module {
    singleOf(::DefaultSettingsRepository) { bind<SettingsRepository>()}
    viewModel { ThemeViewModel(get()) }
}