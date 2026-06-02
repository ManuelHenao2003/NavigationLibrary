package com.krlcfr.librarynav.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.krlcfr.librarynav.ui.screens.ConfirmacionScreen
import com.krlcfr.librarynav.ui.screens.DetalleScreen
import com.krlcfr.librarynav.ui.screens.HomeScreen
import com.krlcfr.librarynav.ui.screens.LibroScreen

@Composable

fun AppNavigation(modifier: Modifier = Modifier){
    val navHostController = rememberNavController()

    NavHost(
        navController = navHostController,
        startDestination = "main"
    ) {
        composable("main") {
            HomeScreen(navHostController)
        }
        composable("catalog") {
            LibroScreen(navHostController)
        }
        composable("detail/{bookTitle}") { backStackEntry ->
            val bookName = backStackEntry.arguments?.getString("bookTitle")
            DetalleScreen(navHostController, bookName)
        }
        composable("confirmation/{bookTitle}") { backStackEntry ->
            val bookName = backStackEntry.arguments?.getString("bookTitle")
            ConfirmacionScreen(navHostController, bookName)
        }
    }}




