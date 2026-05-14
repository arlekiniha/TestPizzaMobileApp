package com.arlekin.testpizzamobileapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.presentation.catalogue.CatalogueScreen
import com.arlekin.testpizzamobileapp.presentation.splash.SplashScreen
import com.arlekin.testpizzamobileapp.presentation.splash.SplashViewModel

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            val viewModel: SplashViewModel = hiltViewModel()

            SplashScreen(
                viewModel = viewModel,
                onFinished = { pizzas ->
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("pizzas", pizzas)

                    navController.navigate("catalogue") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable("catalogue") {
            val pizzas =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<List<Pizza>>("pizzas")

            if (pizzas != null) {
                CatalogueScreen(pizzas)
            }
        }
    }
}
