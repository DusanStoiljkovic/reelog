package com.dusanstoiljkovic.reelog.core.di

import com.dusanstoiljkovic.reelog.core.data.DATA_STORE_FILE_NAME
import com.dusanstoiljkovic.reelog.core.data.createDataStore
import com.dusanstoiljkovic.reelog.movie.data.local.DatabaseFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    single { DatabaseFactory(androidContext()) }
    single {
        createDataStore {
            androidContext().filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
        }
    }
}
