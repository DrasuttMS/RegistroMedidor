package com.example.medidores.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.medidores.ui.screens.FormularioScreen
import com.example.medidores.ui.screens.ListaScreen
import com.example.medidores.viewmodel.MedicionViewModel

@Composable
fun AppNavigation(
    viewModel: MedicionViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {

        composable("lista") {

            ListaScreen(
                navController,
                viewModel
            )
        }

        composable("formulario") {

            FormularioScreen(
                navController,
                viewModel
            )
        }
    }
}