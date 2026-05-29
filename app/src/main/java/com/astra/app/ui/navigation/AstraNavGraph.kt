package com.astra.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.astra.app.ui.screens.asteroids.AsteroidsScreen
import com.astra.app.ui.screens.favorites.FavoritesScreen
import com.astra.app.ui.screens.home.HomeScreen
import com.astra.app.ui.screens.mars.MarsScreen
import com.astra.app.ui.screens.splash.SplashScreen

sealed class Screen(val route: String) {
    data object Splash     : Screen("splash")
    data object Home       : Screen("home")
    data object Mars       : Screen("mars")
    data object Asteroids  : Screen("asteroids")
    data object Favorites  : Screen("favorites")
    data object ImageDetail : Screen("image_detail/{imageUrl}/{title}/{subtitle}") {
        fun createRoute(imageUrl: String, title: String, subtitle: String) =
            "image_detail/${android.net.Uri.encode(imageUrl)}/${android.net.Uri.encode(title)}/${android.net.Uri.encode(subtitle)}"
    }
}

@Composable
fun AstraNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route,
        enterTransition  = { fadeIn(tween(400)) + slideInHorizontally(tween(400)) { it / 4 } },
        exitTransition   = { fadeOut(tween(300)) },
        popEnterTransition  = { fadeIn(tween(400)) },
        popExitTransition   = { fadeOut(tween(300)) + slideOutHorizontally(tween(400)) { it / 4 } },
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onFinished = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(Screen.Mars.route) {
            MarsScreen(navController = navController)
        }

        composable(Screen.Asteroids.route) {
            AsteroidsScreen(navController = navController)
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(navController = navController)
        }

        composable(
            route = Screen.ImageDetail.route,
            arguments = listOf(
                navArgument("imageUrl")  { type = NavType.StringType },
                navArgument("title")     { type = NavType.StringType },
                navArgument("subtitle")  { type = NavType.StringType },
            ),
        ) { backStack ->
            val imageUrl = backStack.arguments?.getString("imageUrl") ?: ""
            val title    = backStack.arguments?.getString("title")    ?: ""
            val subtitle = backStack.arguments?.getString("subtitle") ?: ""
            com.astra.app.ui.screens.detail.ImageDetailScreen(
                imageUrl  = android.net.Uri.decode(imageUrl),
                title     = android.net.Uri.decode(title),
                subtitle  = android.net.Uri.decode(subtitle),
                onBack    = { navController.popBackStack() },
            )
        }
    }
}
