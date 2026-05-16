package com.arlekin.testpizzamobileapp.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.arlekin.testpizzamobileapp.presentation.splash.SplashScreen
import com.arlekin.testpizzamobileapp.presentation.splash.SplashViewModel
import com.arlekin.testpizzamobileapp.presentation.ui.screens.MainScreen

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable(
            route = "splash",
            exitTransition = {
                fadeOut(animationSpec = tween(700))
            }
        ) {
            val viewModel: SplashViewModel = hiltViewModel()

            SplashScreen(
                viewModel = viewModel,
                onFinished = {
                    navController.navigate("main") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = "main",
            enterTransition = {
                fadeIn(animationSpec = tween(800))
            }
        ) {
            MainScreen()
        }
    }
}
