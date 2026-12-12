package com.dusanstoiljkovic.reelog

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dusanstoiljkovic.reelog.core.data.HttpClientFactory
import com.dusanstoiljkovic.reelog.core.data.createHttpEngine
import com.dusanstoiljkovic.reelog.core.di.movieModule
import com.dusanstoiljkovic.reelog.core.di.networkModule
import com.dusanstoiljkovic.reelog.movie.data.network.MovieApi
import com.dusanstoiljkovic.reelog.movie.data.repository.DefaultMovieRepository
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchViewModel
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    KoinApplication(application = { modules(networkModule, movieModule)}) {
        MaterialTheme {
            val viewModel = koinViewModel<SearchViewModel>()
            SearchScreenRoot(viewModel)
        }
    }
}
