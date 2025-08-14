package com.darleyleal.arplanets.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.darleyleal.arplanets.screens.ARScreen
import com.darleyleal.arplanets.screens.PlanetScreen

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun AppNavigation(modifier: Modifier = Modifier, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.PLANET_SCREEN,
        modifier = modifier
    ) {
        composable(route = Routes.AR_SCREEN) { backStackEntry ->
            val planetArg = backStackEntry.arguments?.getString("planet") ?: ""
            ARScreen(planet = planetArg)
        }
        composable(route = Routes.PLANET_SCREEN) {
            PlanetScreen(
                onNavigateToARScreen = { selectedPlanet ->
                    navController.navigate("ar/${selectedPlanet}")
                }
            )
        }
    }
}