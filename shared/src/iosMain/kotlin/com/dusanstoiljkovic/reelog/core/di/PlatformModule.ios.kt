package com.dusanstoiljkovic.reelog.core.di

import com.dusanstoiljkovic.reelog.core.data.DATA_STORE_FILE_NAME
import com.dusanstoiljkovic.reelog.core.data.createDataStore
import com.dusanstoiljkovic.reelog.movie.data.local.DatabaseFactory
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual val platformModule = module {
    single { DatabaseFactory() }
    single { createDataStore { documentDirectory() + "/" + DATA_STORE_FILE_NAME } }
}

@OptIn(ExperimentalForeignApi::class)
private fun documentDirectory(): String {
    val url = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = false,
        error = null,
    )
    return requireNotNull(url?.path)
}
