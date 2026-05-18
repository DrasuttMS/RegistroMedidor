package com.example.medidores.repository

import com.example.medidores.data.Medicion
import com.example.medidores.data.MedicionDao

class MedicionRepository(
    private val dao: MedicionDao
) {

    suspend fun guardar(medicion: Medicion) {
        dao.insertar(medicion)
    }

    suspend fun listar(): List<Medicion> {
        return dao.obtenerTodas()
    }
}