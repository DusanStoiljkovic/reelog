package com.dusanstoiljkovic.reelog.core.di

import com.dusanstoiljkovic.reelog.movie.data.local.DatabaseFactory
import org.koin.dsl.module

actual val platformModule = module {
    single { DatabaseFactory() }
}