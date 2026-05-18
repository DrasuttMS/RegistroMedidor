package com.example.medidores.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MedicionDao {

    @Insert
    suspend fun insertar(medicion: Medicion)

    @Query("SELECT * FROM mediciones")
    suspend fun obtenerTodas(): List<Medicion>
}