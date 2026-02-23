package com.blackmagic.blackmagicrecipe

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object GreetingScreen

@Serializable
object Login

@Composable
fun NavGraph() {

    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = GreetingScreen) {
        composable<GreetingScreen> {
            GreetingScreen(
                { navController.navigate(Login) }
            )
        }
        composable<Login> { LoginScreen({}) }
    }
}