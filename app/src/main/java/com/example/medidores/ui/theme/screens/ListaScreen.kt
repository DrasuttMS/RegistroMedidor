package com.example.medidores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medidores.viewmodel.MedicionViewModel
import androidx.compose.runtime.Composable

@Composable
fun ListaScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {

    LaunchedEffect(Unit) {
        viewModel.cargarMediciones()
    }

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate("formulario")
                }
            ) {
                Text("+")
            }
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            items(viewModel.listaMediciones) { medicion ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        when(medicion.tipo) {

                            "Agua" -> Icon(
                                Icons.Default.WaterDrop,
                                contentDescription = null
                            )

                            "Luz" -> Icon(
                                Icons.Default.Bolt,
                                contentDescription = null
                            )

                            else -> Icon(
                                Icons.Default.LocalFireDepartment,
                                contentDescription = null
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {

                            Text("Tipo: ${medicion.tipo}")
                            Text("Valor: ${medicion.valor}")
                            Text("Fecha: ${medicion.fecha}")
                        }
                    }
                }
            }
        }
    }
}