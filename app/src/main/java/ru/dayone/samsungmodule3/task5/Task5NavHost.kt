package ru.dayone.samsungmodule3.task5

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val HOME = "Home"
internal const val DETAILS = "Details"

@Composable
fun Task5NavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HOME, modifier = modifier) {
        composable(HOME) {
            HomeScreen(navController = navController)
        }
        composable(DETAILS) {
            DetailsScreen()
        }
    }
}
