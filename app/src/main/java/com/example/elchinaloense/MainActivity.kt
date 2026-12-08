package com.example.elchinaloense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elchinaloense.data.local.AppDatabase
import com.example.elchinaloense.data.local.DatosInicialesSeed
import com.example.elchinaloense.data.repository.PlatilloRepository
import com.example.elchinaloense.data.repository.UsuarioRepository
import com.example.elchinaloense.ui.navigation.AppNavigation
import com.example.elchinaloense.ui.theme.ElChinaloenseTheme
import com.example.elchinaloense.viewmodel.PedidoViewModel
import com.example.elchinaloense.viewmodel.PlatilloViewModel
import com.example.elchinaloense.viewmodel.UsuarioViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)

        lifecycleScope.launch(Dispatchers.IO) {
            if (database.usuarioDao().obtenerTodos().first().isEmpty()) {
                DatosInicialesSeed.obtenerUsuariosIniciales().forEach { usuario ->
                    database.usuarioDao().insertar(usuario)
                }
            }
            if (database.platilloDao().obtenerTodos().first().isEmpty()) {
                DatosInicialesSeed.obtenerPlatillosIniciales().forEach { platillo ->
                    database.platilloDao().insertar(platillo)
                }
            }
        }

        val platilloRepository = PlatilloRepository(database.platilloDao())
        val platilloFactory = PlatilloViewModel.provideFactory(platilloRepository)

        val usuarioRepository = UsuarioRepository(database.usuarioDao())
        val usuarioFactory = UsuarioViewModel.provideFactory(usuarioRepository)

        val pedidoFactory = PedidoViewModel.provideFactory(database.pedidoDao())

        setContent {
            ElChinaloenseTheme {
                val platilloViewModel: PlatilloViewModel = viewModel(factory = platilloFactory)
                val usuarioViewModel: UsuarioViewModel = viewModel(factory = usuarioFactory)
                val pedidoViewModel: PedidoViewModel = viewModel(factory = pedidoFactory)

                AppNavigation(
                    platilloViewModel = platilloViewModel,
                    usuarioViewModel = usuarioViewModel,
                    pedidoViewModel = pedidoViewModel
                )
            }
        }
    }
}