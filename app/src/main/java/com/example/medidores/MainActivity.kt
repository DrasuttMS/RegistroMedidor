package com.example.medidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.medidores.data.AppDatabase
import com.example.medidores.repository.MedicionRepository
import com.example.medidores.ui.navigation.AppNavigation
import com.example.medidores.viewmodel.MedicionViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "medidores_db"
        ).build()

        val repository = MedicionRepository(
            db.medicionDao()
        )

        val viewModel = MedicionViewModel(
            repository
        )

        setContent {

            AppNavigation(viewModel)
        }
    }
}