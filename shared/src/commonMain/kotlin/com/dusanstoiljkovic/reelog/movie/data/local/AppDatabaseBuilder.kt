package com.dusanstoiljkovic.reelog.movie.data.local

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

fun createRoomDatabase(factory: DatabaseFactory): AppDatabase =
    factory.create()
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
