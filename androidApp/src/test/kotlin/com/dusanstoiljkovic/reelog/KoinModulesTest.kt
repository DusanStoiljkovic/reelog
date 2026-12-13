package com.dusanstoiljkovic.reelog

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.dusanstoiljkovic.reelog.core.data.HttpClientFactory
import com.dusanstoiljkovic.reelog.core.di.databaseModule
import com.dusanstoiljkovic.reelog.core.di.movieModule
import com.dusanstoiljkovic.reelog.core.di.networkModule
import com.dusanstoiljkovic.reelog.core.di.platformModule
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.definition
import org.koin.test.verify.injectedParameters
import org.koin.test.verify.verify
import io.ktor.client.engine.HttpClientEngine


class KoinModulesTest {
    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun allDependenciesCanBeResolved() {
        module {
            includes(networkModule, movieModule, databaseModule, platformModule)
        }.verify(
            extraTypes = listOf(Context::class, SavedStateHandle::class, HttpClientEngine::class),
        )
    }
}