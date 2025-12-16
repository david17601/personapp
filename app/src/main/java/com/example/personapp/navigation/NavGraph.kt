package com.example.personapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.personapp.ui.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "main") {

        composable("main") {
            MainScreen(navController)
        }
        composable("add") {
            AddPersonScreen(navController)
        }
        composable("list") {
            ListPersonScreen(navController)
        }
        composable("delete") {
            DeletePersonScreen(navController)
        }
    }
}
