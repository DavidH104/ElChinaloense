package com.example.elchinaloense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elchinaloense.data.local.AppDatabase
import com.example.elchinaloense.data.repository.PlatilloRepository
import com.example.elchinaloense.ui.navigation.AppNavigation
import com.example.elchinaloense.ui.theme.ElChinaloenseTheme
import com.example.elchinaloense.viewmodel.PlatilloViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = PlatilloRepository(database.platilloDao())
        val viewModelFactory = PlatilloViewModel.provideFactory(repository)

        setContent {
            ElChinaloenseTheme {
                val platilloViewModel: PlatilloViewModel = viewModel(factory = viewModelFactory)
                AppNavigation(viewModel = platilloViewModel)
            }
        }
    }
}