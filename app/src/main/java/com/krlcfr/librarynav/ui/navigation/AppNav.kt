package com.krlcfr.librarynav.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.krlcfr.librarynav.ui.screens.ConfirmacionScreen
import com.krlcfr.librarynav.ui.screens.DetalleReservaScreen
import com.krlcfr.librarynav.ui.screens.DetalleScreen
import com.krlcfr.librarynav.ui.screens.HomeScreen
import com.krlcfr.librarynav.ui.screens.LibroScreen
import com.krlcfr.librarynav.ui.screens.MisReservasScreen
import com.krlcfr.librarynav.ui.screens.RenovacionExitosaScreen
import com.krlcfr.librarynav.ui.screens.RenovarReservaScreen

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
        composable("mis_reservas") {
            MisReservasScreen(navHostController)
        }
        composable("detalle_reserva/{nombreLibro}/{fechaReserva}/{codigoReserva}") { backStackEntry ->
            val nombreLibro = backStackEntry.arguments?.getString("nombreLibro")
            val fechaReserva = backStackEntry.arguments?.getString("fechaReserva")
            val codigoReserva = backStackEntry.arguments?.getString("codigoReserva")
            DetalleReservaScreen(navHostController, nombreLibro, fechaReserva, codigoReserva)
        }
        composable("renovar_reserva/{nombreLibro}/{fechaActual}") { backStackEntry ->
            val nombreLibro = backStackEntry.arguments?.getString("nombreLibro")
            val fechaActual = backStackEntry.arguments?.getString("fechaActual")
            RenovarReservaScreen(navHostController, nombreLibro, fechaActual)
        }
        composable("renovacion_exitosa/{nombreLibro}/{fechaAnterior}/{fechaNueva}") { backStackEntry ->
            val nombreLibro = backStackEntry.arguments?.getString("nombreLibro")
            val fechaAnterior = backStackEntry.arguments?.getString("fechaAnterior")
            val fechaNueva = backStackEntry.arguments?.getString("fechaNueva")
            RenovacionExitosaScreen(navHostController, nombreLibro, fechaAnterior, fechaNueva)
        }
    }}




