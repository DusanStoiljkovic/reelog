package com.dusanstoiljkovic.reelog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dusanstoiljkovic.reelog.core.presentation.about.AboutScreen
import com.dusanstoiljkovic.reelog.core.presentation.about.AboutScreenRoot
import com.dusanstoiljkovic.reelog.core.presentation.navigation.Route
import com.dusanstoiljkovic.reelog.core.presentation.theme.ThemeViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.details.MovieDetailsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.diary.DiaryViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.discover.DiscoverScreen
import com.dusanstoiljkovic.reelog.movie.presentation.discover.DiscoverScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.discover.DiscoverViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.search.SearchViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.stats.StatsScreen
import com.dusanstoiljkovic.reelog.movie.presentation.stats.StatsViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.watchlist.MyMoviesScreenRoot
import com.dusanstoiljkovic.reelog.movie.presentation.watchlist.WatchlistViewModel
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_compass
import reelog.shared.generated.resources.ic_film
import reelog.shared.generated.resources.ic_search
import reelog.shared.generated.resources.ic_stats

private data class BottomTab(val route: Route, val label: String, val icon: DrawableResource)

private val bottomTabs = listOf(
    BottomTab(Route.Discover, "Discover", Res.drawable.ic_compass),
    BottomTab(Route.Search, "Search", Res.drawable.ic_search),
    BottomTab(Route.MyMovies, "My Movies", Res.drawable.ic_film),
    BottomTab(Route.Stats, "Stats", Res.drawable.ic_stats),
)

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val showBottomBar = currentDestination == null ||
            bottomTabs.any { currentDestination.hasRoute(it.route::class) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                ReelogBottomBar(
                    currentDestination = currentDestination,
                    onTabClick = { navController.navigateToTab(it) },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.Discover,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable<Route.Discover> {
                DiscoverScreenRoot(
                    viewModel = koinViewModel<DiscoverViewModel>(),
                    onMovieClick = { id -> navController.navigate(Route.MovieDetails(id))},
                    onAboutClick = { navController.navigateToTab(Route.About)},
                    onOpenMyMovies = { navController.navigateToTab(Route.MyMovies)}
                )
            }

            composable<Route.Search> {
                SearchScreenRoot(
                    viewModel = koinViewModel<SearchViewModel>(),
                    onMovieClick = { id -> navController.navigate(Route.MovieDetails(id)) },
                    onOpenMyMovies = { navController.navigateToTab(Route.MyMovies) },
                )
            }

            composable<Route.MyMovies> {
                MyMoviesScreenRoot(
                    watchlistViewModel = koinViewModel<WatchlistViewModel>(),
                    diaryViewModel = koinViewModel<DiaryViewModel>(),
                    onMovieClick = { id -> navController.navigate(Route.MovieDetails(id)) },
                    onSearchClick = { navController.navigateToTab(Route.Search) },
                )
            }

            composable<Route.Stats> {
                val viewModel = koinViewModel<StatsViewModel>()
                val state by viewModel.state.collectAsStateWithLifecycle()
                StatsScreen(
                    state = state,
                    onYearChange = viewModel::onYearChange
                )
            }

            composable<Route.MovieDetails> {
                MovieDetailsScreenRoot(
                    viewModel = koinViewModel<MovieDetailsViewModel>(),
                    onBack = { navController.popBackStack() },
                )
            }

            composable<Route.About> {
                AboutScreenRoot(
                    themeViewModel = koinViewModel<ThemeViewModel>(),
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun ReelogBottomBar(
    currentDestination: NavDestination?,
    onTabClick: (Route) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Column {
        HorizontalDivider(color = colors.outlineVariant)
        NavigationBar(
            containerColor = colors.surfaceContainer,
            tonalElevation = 0.dp,
        ) {
            bottomTabs.forEach { tab ->
                val selected = currentDestination?.hasRoute(tab.route::class) == true
                NavigationBarItem(
                    selected = selected,
                    onClick = { onTabClick(tab.route) },
                    icon = {
                        Icon(
                            painter = painterResource(tab.icon),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                    },
                    label = {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = colors.onPrimaryContainer,
                        selectedTextColor = colors.onSurface,
                        indicatorColor = colors.primaryContainer,
                        unselectedIconColor = colors.onSurfaceVariant,
                        unselectedTextColor = colors.onSurfaceVariant,
                    ),
                )
            }
        }
    }
}

private fun NavController.navigateToTab(route: Route) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}