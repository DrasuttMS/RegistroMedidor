package com.example.medidores.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medidores.data.Medicion
import com.example.medidores.repository.MedicionRepository
import kotlinx.coroutines.launch

class MedicionViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    val listaMediciones = mutableStateListOf<Medicion>()

    fun cargarMediciones() {

        viewModelScope.launch {

            val datos = repository.listar()

            listaMediciones.clear()
            listaMediciones.addAll(datos)
        }
    }

    fun guardarMedicion(
        tipo: String,
        valor: Int,
        fecha: String
    ) {

        viewModelScope.launch {

            repository.guardar(
                Medicion(
                    tipo = tipo,
                    valor = valor,
                    fecha = fecha
                )
            )

            cargarMediciones()
        }
    }
}