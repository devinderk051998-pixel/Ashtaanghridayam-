package com.example.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.ui.components.OfflineSafeBannerAdView
import com.example.ui.components.PermanentMedicalDisclaimerBanner
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RemedyDetailScreen
import com.example.ui.screens.SavedScreen
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
object SavedRoute

@Serializable
object AboutRoute

@Serializable
data class DetailRoute(val remedyId: String)

private data class TopLevelDestination<T : Any>(
    val route: T,
    val label: (AppStrings) -> String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = HomeRoute,
        label = { it.navHome },
        selectedIcon = Icons.Rounded.Spa,
        unselectedIcon = Icons.Outlined.Spa,
        testTag = "nav_home_tab"
    ),
    TopLevelDestination(
        route = SavedRoute,
        label = { it.navSaved },
        selectedIcon = Icons.Rounded.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder,
        testTag = "nav_saved_tab"
    ),
    TopLevelDestination(
        route = AboutRoute,
        label = { it.navAbout },
        selectedIcon = Icons.Rounded.Info,
        unselectedIcon = Icons.Outlined.Info,
        testTag = "nav_about_tab"
    )
)

@Composable
fun AshtangaHridayamApp(viewModel: RemedyViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val strings = uiState.strings
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val isTopLevel = currentDestination == null ||
        currentDestination.hasRoute<HomeRoute>() ||
        currentDestination.hasRoute<SavedRoute>() ||
        currentDestination.hasRoute<AboutRoute>()

    fun navigateTopLevel(route: Any) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.statusBars,
            bottomBar = {
                if (isTopLevel) {
                    Column {
                        PermanentMedicalDisclaimerBanner(
                            strings = strings,
                            onOpenDisclaimer = { navigateTopLevel(AboutRoute) }
                        )
                        OfflineSafeBannerAdView(
                            modifier = if (useNavigationRail) Modifier.navigationBarsPadding() else Modifier
                        )
                        if (!useNavigationRail) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                tonalElevation = 2.dp
                            ) {
                                topLevelDestinations.forEach { dest ->
                                    val selected = when (dest.route) {
                                        is HomeRoute -> currentDestination?.hasRoute<HomeRoute>() != false
                                        is SavedRoute -> currentDestination?.hasRoute<SavedRoute>() == true
                                        is AboutRoute -> currentDestination?.hasRoute<AboutRoute>() == true
                                        else -> false
                                    }
                                    val labelText = dest.label(strings)
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTopLevel(dest.route) },
                                        modifier = Modifier.testTag(dest.testTag),
                                        icon = {
                                            TabIconWithOptionalBadge(
                                                dest = dest,
                                                labelText = labelText,
                                                selected = selected,
                                                savedCount = uiState.savedRemedies.size
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = labelText,
                                                style = MaterialTheme.typography.labelMedium
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopLevel && useNavigationRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        topLevelDestinations.forEach { dest ->
                            val selected = when (dest.route) {
                                is HomeRoute -> currentDestination?.hasRoute<HomeRoute>() != false
                                is SavedRoute -> currentDestination?.hasRoute<SavedRoute>() == true
                                is AboutRoute -> currentDestination?.hasRoute<AboutRoute>() == true
                                else -> false
                            }
                            val labelText = dest.label(strings)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                modifier = Modifier.testTag(dest.testTag),
                                icon = {
                                    TabIconWithOptionalBadge(
                                        dest = dest,
                                        labelText = labelText,
                                        selected = selected,
                                        savedCount = uiState.savedRemedies.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = labelText,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = HomeRoute,
                    modifier = Modifier.weight(1f),
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() }
                ) {
                    composable<HomeRoute> {
                        HomeScreen(
                            uiState = uiState,
                            onLanguageSelected = viewModel::setLanguage,
                            onSearchQueryChange = viewModel::onSearchQueryChange,
                            onCategorySelect = viewModel::onCategorySelect,
                            onClearFilters = viewModel::clearFilters,
                            onRemedyClick = { remedy ->
                                navController.navigate(DetailRoute(remedy.id))
                            },
                            onToggleBookmark = viewModel::toggleBookmark
                        )
                    }

                    composable<SavedRoute> {
                        SavedScreen(
                            savedRemedies = uiState.savedRemedies,
                            language = uiState.language,
                            strings = strings,
                            onRemedyClick = { remedy ->
                                navController.navigate(DetailRoute(remedy.id))
                            },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onExploreClick = { navigateTopLevel(HomeRoute) }
                        )
                    }

                    composable<AboutRoute> {
                        AboutScreen(
                            totalRemediesCount = uiState.totalCount,
                            language = uiState.language,
                            strings = strings,
                            onLanguageSelected = viewModel::setLanguage
                        )
                    }

                    composable<DetailRoute> { backStackEntry ->
                        val detailRoute: DetailRoute = backStackEntry.toRoute()
                        val remedy = viewModel.getLocalizedRemedyById(
                            remedyId = detailRoute.remedyId,
                            language = uiState.language
                        )
                        RemedyDetailScreen(
                            remedy = remedy,
                            language = uiState.language,
                            strings = strings,
                            isBookmarked = detailRoute.remedyId in uiState.savedIds,
                            onBackClick = { navController.popBackStack() },
                            onToggleBookmark = viewModel::toggleBookmark,
                            onOpenDisclaimer = {
                                navController.popBackStack(HomeRoute, inclusive = false)
                                navigateTopLevel(AboutRoute)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIconWithOptionalBadge(
    dest: TopLevelDestination<*>,
    labelText: String,
    selected: Boolean,
    savedCount: Int
) {
    val icon = if (selected) dest.selectedIcon else dest.unselectedIcon
    if (dest.route is SavedRoute && savedCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ) {
                    Text(text = savedCount.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = labelText)
        }
    } else {
        Icon(imageVector = icon, contentDescription = labelText)
    }
}
