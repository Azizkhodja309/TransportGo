package com.azizkhodja.transportapp.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.azizkhodja.transportapp.ui.components.BottomNavBar
import com.azizkhodja.transportapp.ui.screens.HomeScreen
import com.azizkhodja.transportapp.ui.screens.ProfileScreen
import com.azizkhodja.transportapp.ui.screens.RoutesScreen
import com.azizkhodja.transportapp.ui.screens.TicketScreen
import com.azizkhodja.transportapp.ui.screens.TrackingScreen
import com.azizkhodja.transportapp.viewmodel.MainViewModel

sealed class Screen(val route: String, val label: String) {
    data object Home : Screen("home", "Bosh")
    data object Routes : Screen("routes", "Yo'nalishlar")
    data object Ticket : Screen("ticket", "Chipta")
    data object Tracking : Screen("tracking", "Kuzatuv")
    data object Profile : Screen("profile", "Profil")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Screen.Home.route

    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    ) { padding ->
        AppNavHost(
            modifier = Modifier.padding(padding),
            navController = navController,
            viewModel = viewModel,
            innerPadding = padding
        )
    }
}

@Composable
private fun AppNavHost(
    modifier: Modifier,
    navController: androidx.navigation.NavHostController,
    viewModel: MainViewModel,
    innerPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier,
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(350)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(350)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(350)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(350)
            )
        }
    ) {
        composable(Screen.Home.route) {
            HomeScreen(viewModel = viewModel, onNavigate = { navController.navigate(it) })
        }
        composable(Screen.Routes.route) {
            RoutesScreen(viewModel = viewModel)
        }
        composable(Screen.Ticket.route) {
            TicketScreen(viewModel = viewModel)
        }
        composable(Screen.Tracking.route) {
            TrackingScreen()
        }
        composable(Screen.Profile.route) {
            ProfileScreen(viewModel = viewModel)
        }
    }
}
