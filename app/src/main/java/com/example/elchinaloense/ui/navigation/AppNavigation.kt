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
import com.example.elchinaloense.ui.screens.FormularioUsuarioScreen
import com.example.elchinaloense.ui.screens.ListaPlatillosScreen
import com.example.elchinaloense.ui.screens.ListaUsuariosScreen
import com.example.elchinaloense.ui.screens.LoginScreen
import com.example.elchinaloense.ui.screens.PedidosScreen
import com.example.elchinaloense.viewmodel.PedidoViewModel
import com.example.elchinaloense.viewmodel.PlatilloViewModel
import com.example.elchinaloense.viewmodel.UsuarioViewModel

private object Rutas {
    const val LISTA = "lista_platillos"
    const val LOGIN = "login"
    const val PEDIDOS = "pedidos"
    const val FORMULARIO_NUEVO = "formulario_platillo"
    const val FORMULARIO_EDITAR = "formulario_platillo/{platilloId}"
    const val ARG_ID = "platilloId"

    const val USUARIOS = "lista_usuarios"
    const val USUARIO_NUEVO = "formulario_usuario"
    const val USUARIO_EDITAR = "formulario_usuario/{usuarioId}"
    const val ARG_USUARIO_ID = "usuarioId"

    fun rutaEditar(id: Int): String = "formulario_platillo/$id"
    fun rutaEditarUsuario(id: Int): String = "formulario_usuario/$id"
}

@Composable
fun AppNavigation(
    platilloViewModel: PlatilloViewModel,
    usuarioViewModel: UsuarioViewModel,
    pedidoViewModel: PedidoViewModel
) {
    val navController = rememberNavController()

    val platillos by platilloViewModel.platillos.collectAsStateWithLifecycle()
    val formularioState by platilloViewModel.formularioState.collectAsStateWithLifecycle()
    val platilloAEliminar by platilloViewModel.platilloAEliminar.collectAsStateWithLifecycle()
    val mensajeGeneral by platilloViewModel.mensajeGeneral.collectAsStateWithLifecycle()

    val usuarioActivo by usuarioViewModel.usuarioActivo.collectAsStateWithLifecycle()
    val loginState by usuarioViewModel.loginState.collectAsStateWithLifecycle()
    val usuarios by usuarioViewModel.usuarios.collectAsStateWithLifecycle()
    val formularioUsuarioState by usuarioViewModel.formularioState.collectAsStateWithLifecycle()
    val usuarioAEliminar by usuarioViewModel.usuarioAEliminar.collectAsStateWithLifecycle()
    val mensajeUsuarios by usuarioViewModel.mensajeGeneral.collectAsStateWithLifecycle()

    val carrito by pedidoViewModel.carrito.collectAsStateWithLifecycle()
    val pedidos by pedidoViewModel.pedidos.collectAsStateWithLifecycle()
    val pedidoAEliminar by pedidoViewModel.pedidoAEliminar.collectAsStateWithLifecycle()
    val mensajePedido by pedidoViewModel.mensajePedido.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {
        composable(route = Rutas.LISTA) {
            val esAdmin = usuarioActivo?.rol.equals("admin", ignoreCase = true)

            ListaPlatillosScreen(
                nombreUsuarioActivo = usuarioActivo?.nombre,
                esAdmin = esAdmin,
                cantidadCarrito = carrito.sumOf { it.cantidad },
                platillos = platillos,
                platilloAEliminar = platilloAEliminar,
                mensajeGeneral = mensajeGeneral ?: mensajePedido,
                onConsumirMensaje = {
                    platilloViewModel.limpiarMensajeGeneral()
                    pedidoViewModel.limpiarMensaje()
                },
                onAgregarCarritoClick = pedidoViewModel::agregarAlCarrito,
                onAgregarClick = {
                    platilloViewModel.prepararNuevoPlatillo()
                    navController.navigate(Rutas.FORMULARIO_NUEVO)
                },
                onEditarClick = { id ->
                    platilloViewModel.cargarPlatilloParaEditar(id)
                    navController.navigate(Rutas.rutaEditar(id))
                },
                onSolicitarEliminar = platilloViewModel::solicitarEliminarPlatillo,
                onConfirmarEliminar = platilloViewModel::confirmarEliminarPlatillo,
                onCancelarEliminar = platilloViewModel::cancelarEliminarPlatillo,
                onIrAPedidosClick = {
                    navController.navigate(Rutas.PEDIDOS)
                },
                onIrALoginClick = {
                    navController.navigate(Rutas.LOGIN)
                },
                onIrARegistroClick = {
                    usuarioViewModel.prepararNuevoUsuario()
                    navController.navigate(Rutas.USUARIO_NUEVO)
                },
                onIrAUsuariosClick = {
                    navController.navigate(Rutas.USUARIOS)
                },
                onCerrarSesionClick = {
                    usuarioViewModel.cerrarSesion()
                }
            )
        }

        composable(route = Rutas.PEDIDOS) {
            val esAdmin = usuarioActivo?.rol.equals("admin", ignoreCase = true)
            PedidosScreen(
                esAdmin = esAdmin,
                correoUsuarioActivo = usuarioActivo?.correo,
                carrito = carrito,
                pedidos = pedidos,
                pedidoAEliminar = pedidoAEliminar,
                mensaje = mensajePedido,
                onConsumirMensaje = pedidoViewModel::limpiarMensaje,
                onAgregarUno = pedidoViewModel::agregarAlCarrito,
                onQuitarUno = pedidoViewModel::quitarUnoDelCarrito,
                onConfirmarPedido = {
                    pedidoViewModel.confirmarPedido(usuarioActivo?.nombre, usuarioActivo?.correo)
                },
                onAsignarTiempo = pedidoViewModel::asignarTiempoEstimado,
                onCambiarEstado = pedidoViewModel::cambiarEstadoPedido,
                onSolicitarEliminar = pedidoViewModel::solicitarEliminarPedido,
                onConfirmarEliminar = pedidoViewModel::confirmarEliminarPedido,
                onCancelarEliminar = pedidoViewModel::cancelarEliminarPedido,
                onNavegarAtras = { navController.popBackStack() }
            )
        }

        composable(route = Rutas.LOGIN) {
            LoginScreen(
                estado = loginState,
                onCorreoChange = usuarioViewModel::onLoginCorreoChange,
                onPasswordChange = usuarioViewModel::onLoginPasswordChange,
                onIniciarSesionClick = usuarioViewModel::iniciarSesion,
                onLoginExitoso = {
                    usuarioViewModel.consumirLoginExitoso()
                    navController.popBackStack()
                },
                onIrARegistroClick = {
                    usuarioViewModel.prepararNuevoUsuario()
                    navController.navigate(Rutas.USUARIO_NUEVO)
                },
                onEntrarSinCuentaClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Rutas.FORMULARIO_NUEVO) {
            FormularioScreen(
                estado = formularioState,
                onNombreChange = platilloViewModel::onNombreChange,
                onCategoriaChange = platilloViewModel::onCategoriaChange,
                onPrecioChange = platilloViewModel::onPrecioChange,
                onDescripcionChange = platilloViewModel::onDescripcionChange,
                onGuardarClick = platilloViewModel::guardarPlatillo,
                onGuardadoCompletado = {
                    platilloViewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.FORMULARIO_EDITAR,
            arguments = listOf(navArgument(Rutas.ARG_ID) { type = NavType.IntType })
        ) {
            FormularioScreen(
                estado = formularioState,
                onNombreChange = platilloViewModel::onNombreChange,
                onCategoriaChange = platilloViewModel::onCategoriaChange,
                onPrecioChange = platilloViewModel::onPrecioChange,
                onDescripcionChange = platilloViewModel::onDescripcionChange,
                onGuardarClick = platilloViewModel::guardarPlatillo,
                onGuardadoCompletado = {
                    platilloViewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = { navController.popBackStack() }
            )
        }

        composable(route = Rutas.USUARIOS) {
            ListaUsuariosScreen(
                usuarios = usuarios,
                usuarioAEliminar = usuarioAEliminar,
                mensajeGeneral = mensajeUsuarios,
                onConsumirMensaje = usuarioViewModel::limpiarMensajeGeneral,
                onAgregarUsuarioClick = {
                    usuarioViewModel.prepararNuevoUsuario()
                    navController.navigate(Rutas.USUARIO_NUEVO)
                },
                onEditarUsuarioClick = { id ->
                    usuarioViewModel.cargarUsuarioParaEditar(id)
                    navController.navigate(Rutas.rutaEditarUsuario(id))
                },
                onSolicitarEliminar = usuarioViewModel::solicitarEliminarUsuario,
                onConfirmarEliminar = usuarioViewModel::confirmarEliminarUsuario,
                onCancelarEliminar = usuarioViewModel::cancelarEliminarUsuario,
                onNavegarAtras = { navController.popBackStack() }
            )
        }

        composable(route = Rutas.USUARIO_NUEVO) {
            val esAdminActual = usuarioActivo?.rol.equals("admin", ignoreCase = true)
            FormularioUsuarioScreen(
                estado = formularioUsuarioState,
                esAdminActual = esAdminActual,
                onNombreChange = usuarioViewModel::onNombreChange,
                onCorreoChange = usuarioViewModel::onCorreoChange,
                onPasswordChange = usuarioViewModel::onPasswordChange,
                onRolChange = usuarioViewModel::onRolChange,
                onGuardarClick = usuarioViewModel::guardarUsuario,
                onGuardadoCompletado = {
                    usuarioViewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.USUARIO_EDITAR,
            arguments = listOf(navArgument(Rutas.ARG_USUARIO_ID) { type = NavType.IntType })
        ) {
            val esAdminActual = usuarioActivo?.rol.equals("admin", ignoreCase = true)
            FormularioUsuarioScreen(
                estado = formularioUsuarioState,
                esAdminActual = esAdminActual,
                onNombreChange = usuarioViewModel::onNombreChange,
                onCorreoChange = usuarioViewModel::onCorreoChange,
                onPasswordChange = usuarioViewModel::onPasswordChange,
                onRolChange = usuarioViewModel::onRolChange,
                onGuardarClick = usuarioViewModel::guardarUsuario,
                onGuardadoCompletado = {
                    usuarioViewModel.consumirGuardadoExitoso()
                    navController.popBackStack()
                },
                onNavegarAtras = { navController.popBackStack() }
            )
        }
    }
}