package com.example.holocron.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.holocron.HolocronApp
import com.example.holocron.ui.home.HomeScreen
import com.example.holocron.ui.personajes.PersonajesScreen
import com.example.holocron.ui.detalle.DetalleScreen
import com.example.holocron.ui.peliculas.PeliculasScreen

@Composable
fun HolocronNavHost() {
    val navController = rememberNavController()
    val app = LocalContext.current.applicationContext as HolocronApp
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onPersonajes = { navController.navigate("personajes") },
                onPeliculas = { navController.navigate("peliculas") }
            )
        }
        composable("personajes") {
            PersonajesScreen(
                app = app,
                onBack = { navController.popBackStack() },
                onPersonajeClick = { navController.navigate("detalle/$it") }
            )
        }
        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            DetalleScreen(
                id = entry.arguments?.getInt("id") ?: 1,
                app = app,
                onBack = { navController.popBackStack() }
            )
        }
        composable("peliculas") {
            PeliculasScreen(app = app, onBack = { navController.popBackStack() })
        }
    }
}
