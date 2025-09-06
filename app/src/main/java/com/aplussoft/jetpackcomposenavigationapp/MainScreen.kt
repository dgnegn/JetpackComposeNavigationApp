package com.aplussoft.jetpackcomposenavigationapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController


@Composable
internal fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            // Hide navigation bar on detail screens
            if (topLevelRoutes.any { route -> currentDestination?.hierarchy?.any { it.hasRoute(route.route::class) } == true }) {
                CustomBottomBar(navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = Words,
        ) {
            wordsDestination (
                onNavigateToWordDetails={ word: String -> navController.onNavigateToWordDetails(word = word) },
                paddingValues = Modifier.padding(innerPadding)
            )
            wordDetailsDestination { navController.navigateUp() }
            searchDestination { wordId: String -> navController.onNavigateToSearchDetails(wordId = wordId) }
            searchDetailsDestination { navController.navigateUp() }
            profileDestination(
                navigateToAccount = { userId: String -> navController.onNavigateToAccount(userId = userId) },
                navigateToAbout = { navController.onNavigateToAbout() }
            )
            accountDestination { navController.navigateUp() }
            aboutDestination { navController.navigateUp() }
        }
    }
}

data class TopLevelRoute<T : Any>(val name: String, val route: T, val icon: ImageVector)

val topLevelRoutes = listOf(
    TopLevelRoute(
        name = "Words",
        route = Words,
        icon = Icons.Default.Home
    ),
    TopLevelRoute(
        name = "Search",
        route = Search,
        icon = Icons.Default.Search
    ),

    TopLevelRoute(
        name = "Profile",
        route = Profile,
        icon = Icons.Default.Person
    ),
)

@Composable
internal fun CustomBottomBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        topLevelRoutes.forEach { route ->
            NavigationBarItem(
                label = { Text(text = route.name) },
                icon = {
                    Icon(
                        imageVector = route.icon,
                        contentDescription = "Navigation Icon"
                    )
                },
                selected = currentDestination?.hierarchy?.any { destination ->
                    destination.hasRoute(
                        route.route::class
                    )
                } == true,
                onClick = {
                    navController.navigate(route.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }

    }
}
