package com.dusanstoiljkovic.reelog

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dusanstoiljkovic.reelog.core.presentation.navigation.Route
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.watchlist.WatchlistScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.watchlist.WatchlistViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar { tabs.forEach { tab ->
                NavigationBarItem(
                    selected = currentDestination?.hasRoute(tab.route::class) == true,
                    onClick = {
                        navController.navigate(tab.route) {
                            popUpTo(navController.graph.findStartDestination().id){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {},
                    label = { Text(tab.label)}
                )
            } }
        },
    ) { innerPadding ->
        NavHost(
           navController = navController,
            startDestination = Route.Search,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Route.Search> {
                val searchViewModel = koinViewModel<SearchViewModel>()
                SearchScreenRoot(
                    searchViewModel,
                    onMovieClick = { id -> navController.navigate(Route.MovieDetails(id))}
                )
            }

            composable<Route.MovieDetails> {
                val movieDetailsViewModel = koinViewModel<MovieDetailsViewModel>()
                MovieDetailsScreenRoot(
                    movieDetailsViewModel,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<Route.Watchlist> {
                val watchlistViewModel = koinViewModel<WatchlistViewModel>()
                WatchlistScreenRoot(
                    viewModel = watchlistViewModel,
                    onMovieClick = { id -> navController.navigate(Route.MovieDetails(id))}
                )
            }
        }

    }
}

private data class TabItem(val route: Route, val label: String)

private val tabs = listOf(
    TabItem(Route.Search, "Search"),
    TabItem(Route.Watchlist, "Watchlist"),
    TabItem(Route.Diary, "Diary"),
    TabItem(Route.About, "About")
)