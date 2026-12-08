package com.example.elchinaloense.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.elchinaloense.data.local.PedidoDao
import com.example.elchinaloense.data.local.PedidoEntity
import com.example.elchinaloense.data.local.PlatilloEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ItemCarrito(
    val platillo: PlatilloEntity,
    val cantidad: Int = 1
)

class PedidoViewModel(
    private val pedidoDao: PedidoDao
) : ViewModel() {

    val pedidos: StateFlow<List<PedidoEntity>> = pedidoDao.obtenerTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _carrito = MutableStateFlow<List<ItemCarrito>>(emptyList())
    val carrito: StateFlow<List<ItemCarrito>> = _carrito.asStateFlow()

    private val _pedidoAEliminar = MutableStateFlow<PedidoEntity?>(null)
    val pedidoAEliminar: StateFlow<PedidoEntity?> = _pedidoAEliminar.asStateFlow()

    private val _mensajePedido = MutableStateFlow<String?>(null)
    val mensajePedido: StateFlow<String?> = _mensajePedido.asStateFlow()

    fun agregarAlCarrito(platillo: PlatilloEntity) {
        _carrito.update { lista ->
            val existente = lista.find { it.platillo.id == platillo.id }
            if (existente != null) {
                lista.map {
                    if (it.platillo.id == platillo.id) it.copy(cantidad = it.cantidad + 1) else it
                }
            } else {
                lista + ItemCarrito(platillo = platillo, cantidad = 1)
            }
        }
        _mensajePedido.value = "Agregado al carrito: ${platillo.nombre}"
    }

    fun quitarUnoDelCarrito(platilloId: Int) {
        _carrito.update { lista ->
            lista.mapNotNull { item ->
                if (item.platillo.id == platilloId) {
                    if (item.cantidad > 1) item.copy(cantidad = item.cantidad - 1) else null
                } else item
            }
        }
    }

    fun confirmarPedido(nombreCliente: String?, correoCliente: String?) {
        val itemsActuales = _carrito.value
        if (itemsActuales.isEmpty()) {
            _mensajePedido.value = "Tu carrito está vacío."
            return
        }

        val resumen = itemsActuales.joinToString("\n") {
            "• ${it.cantidad}x ${it.platillo.nombre} ($${String.format(Locale.US, "%.2f", it.platillo.precio * it.cantidad)})"
        }
        val total = itemsActuales.sumOf { it.platillo.precio * it.cantidad }
        val fechaActual = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())

        val nuevoPedido = PedidoEntity(
            cliente = nombreCliente?.takeIf { it.isNotBlank() } ?: "Cliente Invitado",
            correoCliente = correoCliente ?: "invitado@local.com",
            resumenProductos = resumen,
            total = total,
            estado = "preparando",
            tiempoEstimado = "Por confirmar",
            fecha = fechaActual
        )

        viewModelScope.launch {
            pedidoDao.insertar(nuevoPedido)
            _carrito.value = emptyList()
            _mensajePedido.value = "¡Pedido enviado! El restaurante confirmará el tiempo estimado."
        }
    }

    fun asignarTiempoEstimado(pedido: PedidoEntity, tiempo: String) {
        viewModelScope.launch {
            pedidoDao.actualizar(pedido.copy(tiempoEstimado = tiempo))
            _mensajePedido.value = "Tiempo estimado de pedido #${pedido.id} actualizado a $tiempo."
        }
    }

    fun cambiarEstadoPedido(pedido: PedidoEntity) {
        val nuevoEstado = if (pedido.estado == "preparando") "entregado" else "preparando"
        val nuevoTiempo = if (nuevoEstado == "entregado") "Listo / Entregado" else pedido.tiempoEstimado
        viewModelScope.launch {
            pedidoDao.actualizar(pedido.copy(estado = nuevoEstado, tiempoEstimado = nuevoTiempo))
            _mensajePedido.value = "Pedido #${pedido.id} marcado como $nuevoEstado."
        }
    }

    fun solicitarEliminarPedido(pedido: PedidoEntity) {
        _pedidoAEliminar.value = pedido
    }

    fun cancelarEliminarPedido() {
        _pedidoAEliminar.value = null
    }

    fun confirmarEliminarPedido() {
        val objetivo = _pedidoAEliminar.value ?: return
        viewModelScope.launch {
            pedidoDao.eliminar(objetivo)
            _pedidoAEliminar.value = null
            _mensajePedido.value = "Pedido #${objetivo.id} eliminado."
        }
    }

    fun limpiarMensaje() {
        _mensajePedido.value = null
    }

    companion object {
        fun provideFactory(pedidoDao: PedidoDao): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(PedidoViewModel::class.java)) {
                        return PedidoViewModel(pedidoDao) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        }
    }
}