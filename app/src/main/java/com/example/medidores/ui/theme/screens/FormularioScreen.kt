package com.example.medidores.ui.screens

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medidores.viewmodel.MedicionViewModel
import java.util.Calendar

@Composable
fun FormularioScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {

    var tipo by remember {
        mutableStateOf("Agua")
    }

    var valor by remember {
        mutableStateOf("")
    }

    var fecha by remember {
        mutableStateOf("")
    }

    val tipos = listOf("Agua", "Luz", "Gas")

    // CALENDARIO
    val context = LocalContext.current

    val calendario = Calendar.getInstance()

    val year = calendario.get(Calendar.YEAR)
    val month = calendario.get(Calendar.MONTH)
    val day = calendario.get(Calendar.DAY_OF_MONTH)

    val datePickerDialog = DatePickerDialog(
        context,
        { _: DatePicker, selectedYear: Int, selectedMonth: Int, selectedDay: Int ->

            fecha = "$selectedYear-${selectedMonth + 1}-$selectedDay"
        },
        year,
        month,
        day
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Medidor de:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        tipos.forEach { opcion ->

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                RadioButton(
                    selected = tipo == opcion,
                    onClick = {
                        tipo = opcion
                    }
                )

                when (opcion) {

                    "Agua" -> {

                        Icon(
                            imageVector = Icons.Default.WaterDrop,
                            contentDescription = "Agua",
                            modifier = Modifier.padding(top = 10.dp)
                        )
                    }

                    "Luz" -> {

                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Luz",
                            modifier = Modifier.padding(top = 10.dp)
                        )
                    }

                    "Gas" -> {

                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Gas",
                            modifier = Modifier.padding(top = 10.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = opcion,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = valor,
            onValueChange = {
                valor = it
            },
            label = {
                Text("Medidor")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = {
                fecha = it
            },
            label = {
                Text("Fecha")
            },
            trailingIcon = {

                Button(
                    onClick = {
                        datePickerDialog.show()
                    }
                ) {

                    Text("📅")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (
                    valor.isNotEmpty() &&
                    fecha.isNotEmpty()
                ) {

                    viewModel.guardarMedicion(
                        tipo,
                        valor.toInt(),
                        fecha
                    )

                    navController.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Guardar")
        }
    }
}