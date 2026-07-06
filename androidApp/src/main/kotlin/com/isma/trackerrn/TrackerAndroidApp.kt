package com.isma.trackerrn

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.isma.trackerrn.navigation.AppRoute
import com.isma.trackerrn.ui.dashboard.DashboardIcon
import com.isma.trackerrn.ui.dashboard.DashboardScreen
import com.isma.trackerrn.ui.dashboard.DashboardViewModel
import com.isma.trackerrn.ui.theme.TrackerTheme
import com.isma.trackerrn.ui.login.LoginScreen
import com.isma.trackerrn.ui.login.LoginViewModel
import com.isma.trackerrn.ui.scaner.Scanner

@Composable
fun TrackerAndroidApp(
    navController: NavHostController = rememberNavController(),
) {
    TrackerTheme {
        NavHost(
            navController = navController,
            startDestination = AppRoute.Login.route,
            enterTransition = { slideInFromRight() },
            exitTransition = { slideOutToLeft() },
            popEnterTransition = { slideInFromLeft() },
            popExitTransition = { slideOutToRight() },
        ) {
            composable(AppRoute.Login.route) {
                LoginRoute(navController = navController)
            }
            composable(AppRoute.Dashboard.route) {
                DashboardRoute(navController = navController)
            }
            composable(AppRoute.Scanner.route) {
                Scanner(
                    navController = navController,
                    onScanned = {
                        navController.navigate(AppRoute.Dashboard.route)
                    }
                )
            }
        }
    }
}

@Composable
private fun LoginRoute(
    navController: NavHostController,
    viewModel: LoginViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.isLoggedIn) {
        if (state.isLoggedIn) {
            navController.navigate(AppRoute.Dashboard.route) {
                popUpTo(AppRoute.Login.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
            viewModel.onNavigationHandled()
        }
    }

    LoginScreen(
        state = state,
        onCredentialsChange = viewModel::updateCredentials,
        onSubmit = viewModel::submit,
    )
}

private const val NavigationAnimationDuration = 300

private fun slideInFromRight(): EnterTransition =
    slideInHorizontally(
        animationSpec = tween(NavigationAnimationDuration),
        initialOffsetX = { fullWidth -> fullWidth },
    ) + fadeIn(animationSpec = tween(NavigationAnimationDuration))

private fun slideOutToLeft(): ExitTransition =
    slideOutHorizontally(
        animationSpec = tween(NavigationAnimationDuration),
        targetOffsetX = { fullWidth -> -fullWidth / 3 },
    ) + fadeOut(animationSpec = tween(NavigationAnimationDuration))

private fun slideInFromLeft(): EnterTransition =
    slideInHorizontally(
        animationSpec = tween(NavigationAnimationDuration),
        initialOffsetX = { fullWidth -> -fullWidth / 3 },
    ) + fadeIn(animationSpec = tween(NavigationAnimationDuration))

private fun slideOutToRight(): ExitTransition =
    slideOutHorizontally(
        animationSpec = tween(NavigationAnimationDuration),
        targetOffsetX = { fullWidth -> fullWidth },
    ) + fadeOut(animationSpec = tween(NavigationAnimationDuration))

@Composable
private fun DashboardRoute(
    navController: NavHostController,
    viewModel: DashboardViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    DashboardScreen(
        state = state,
        onQuickActionClick = { action ->
            if (action.icon == DashboardIcon.Scan) {
                navController.navigate(AppRoute.Scanner.route) {
                    launchSingleTop = true
                }
            }
        },
    )
}
