package com.example.elchinaloense.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.elchinaloense.ui.screens.FormularioScreen
import com.example.elchinaloense.ui.screens.ListaPlatillosScreen
import com.example.elchinaloense.viewmodel.PlatilloViewModel

private object Rutas {
    const val LISTA = "lista_platillos"
    const val FORMULARIO_NUEVO = "formulario_platillo"
    const val FORMULARIO_EDITAR = "formulario_platillo/{platilloId}"
    const val ARG_ID = "platilloId"

    fun rutaEditar(id: Int): String = "formulario_platillo/$id"
}

@Composable
fun AppNavigation(
    viewModel: PlatilloViewModel
) {
    val navController = rememberNavController()
    val platillos by viewModel.platillos.collectAsStateWithLifecycle()
    val formularioState by viewModel.formularioState.collectAsStateWithLifecycle()
    val platilloAEliminar by viewModel.platilloAEliminar.collectAsStateWithLifecycle()
    val mensajeGeneral by viewModel.mensajeGeneral.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {
        composable(route = Rutas.LISTA) {
            ListaPlatillosScreen(
                platillos = platillos,
                platilloAEliminar = platilloAEliminar,
                mensajeGeneral = mensajeGeneral,
                onConsumirMensaje = viewModel::limpiarMensajeGeneral,
                onAgregarClick = {
                    viewModel.prepararNuevoPlatillo()
                    navController.navigate(Rutas.FORMULARIO_NUEVO)
                },
                onEditarClick = { id ->
                    viewModel.cargarPlatilloParaEditar(id)
                    navController.navigate(Rutas.rutaEditar(id))
                },
                onSolicitarEliminar = viewModel::solicitarEliminarPlatillo,
                onConfirmarEliminar = viewModel::confirmarEliminarPlatillo,
                onCancelarEliminar = viewModel::cancelarEliminarPlatillo
            )
        }

        composable(route = Rutas.FORMULARIO_NUEVO) {
            FormularioScreen(
                estado = formularioState,
                onNombreChange = viewModel::onNombreChange,
                onCategoriaChange = viewModel::onCategoriaChange,
                onPrecioChange = viewModel::onPrecioChange,
                onDescripcionChange = viewModel::onDescripcionChange,
                onGuardarClick = viewModel::guardarPlatillo,
                onGuardadoCompletado = {
                    viewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Rutas.FORMULARIO_EDITAR,
            arguments = listOf(
                navArgument(Rutas.ARG_ID) { type = NavType.IntType }
            )
        ) {
            FormularioScreen(
                estado = formularioState,
                onNombreChange = viewModel::onNombreChange,
                onCategoriaChange = viewModel::onCategoriaChange,
                onPrecioChange = viewModel::onPrecioChange,
                onDescripcionChange = viewModel::onDescripcionChange,
                onGuardarClick = viewModel::guardarPlatillo,
                onGuardadoCompletado = {
                    viewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = {
                    navController.popBackStack()
                }
            )
        }
    }
}