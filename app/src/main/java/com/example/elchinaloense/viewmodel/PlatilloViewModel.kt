package com.example.elchinaloense.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.elchinaloense.data.local.PlatilloEntity
import com.example.elchinaloense.data.repository.PlatilloRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormularioPlatilloState(
    val idEditando: Int? = null,
    val nombre: String = "",
    val categoria: String = "",
    val precioTexto: String = "",
    val descripcion: String = "",
    val errorNombre: String? = null,
    val errorCategoria: String? = null,
    val errorPrecio: String? = null,
    val errorDescripcion: String? = null,
    val mensajeEstado: String? = null,
    val guardadoExitoso: Boolean = false
) {
    val esEdicion: Boolean
        get() = idEditando != null
}

class PlatilloViewModel(
    private val repository: PlatilloRepository
) : ViewModel() {

    val platillos: StateFlow<List<PlatilloEntity>> = repository.platillos
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _formularioState = MutableStateFlow(FormularioPlatilloState())
    val formularioState: StateFlow<FormularioPlatilloState> = _formularioState.asStateFlow()

    private val _platilloAEliminar = MutableStateFlow<PlatilloEntity?>(null)
    val platilloAEliminar: StateFlow<PlatilloEntity?> = _platilloAEliminar.asStateFlow()

    private val _mensajeGeneral = MutableStateFlow<String?>(null)
    val mensajeGeneral: StateFlow<String?> = _mensajeGeneral.asStateFlow()

    fun prepararNuevoPlatillo() {
        _formularioState.value = FormularioPlatilloState()
    }

    fun cargarPlatilloParaEditar(id: Int) {
        viewModelScope.launch {
            val encontrado = repository.obtenerPorId(id)
            if (encontrado != null) {
                _formularioState.value = FormularioPlatilloState(
                    idEditando = encontrado.id,
                    nombre = encontrado.nombre,
                    categoria = encontrado.categoria,
                    precioTexto = if (encontrado.precio % 1.0 == 0.0) {
                        encontrado.precio.toInt().toString()
                    } else {
                        encontrado.precio.toString()
                    },
                    descripcion = encontrado.descripcion
                )
            } else {
                _mensajeGeneral.value = "No se encontró el platillo seleccionado."
            }
        }
    }

    fun onNombreChange(valor: String) {
        _formularioState.update {
            it.copy(nombre = valor, errorNombre = null, mensajeEstado = null)
        }
    }

    fun onCategoriaChange(valor: String) {
        _formularioState.update {
            it.copy(categoria = valor, errorCategoria = null, mensajeEstado = null)
        }
    }

    fun onPrecioChange(valor: String) {
        _formularioState.update {
            it.copy(precioTexto = valor, errorPrecio = null, mensajeEstado = null)
        }
    }

    fun onDescripcionChange(valor: String) {
        _formularioState.update {
            it.copy(descripcion = valor, errorDescripcion = null, mensajeEstado = null)
        }
    }

    fun guardarPlatillo() {
        val actual = _formularioState.value
        val nombreLimpio = actual.nombre.trim()
        val categoriaLimpia = actual.categoria.trim()
        val precioLimpio = actual.precioTexto.trim().replace(",", ".")
        val descripcionLimpia = actual.descripcion.trim()

        val precioConvertido = precioLimpio.toDoubleOrNull()

        val errorNombre = if (nombreLimpio.isEmpty()) {
            "El nombre del platillo es obligatorio."
        } else null

        val errorCategoria = if (categoriaLimpia.isEmpty()) {
            "La categoría es obligatoria."
        } else null

        val errorPrecio = when {
            precioLimpio.isEmpty() -> "El precio es obligatorio."
            precioConvertido == null || precioConvertido.isNaN() || precioConvertido.isInfinite() ->
                "Ingresa un precio numérico válido."
            precioConvertido <= 0.0 -> "El precio debe ser mayor a 0."
            else -> null
        }

        val errorDescripcion = if (descripcionLimpia.isEmpty()) {
            "La descripción es obligatoria."
        } else null

        if (errorNombre != null || errorCategoria != null || errorPrecio != null || errorDescripcion != null) {
            _formularioState.update {
                it.copy(
                    errorNombre = errorNombre,
                    errorCategoria = errorCategoria,
                    errorPrecio = errorPrecio,
                    errorDescripcion = errorDescripcion,
                    mensajeEstado = "Corrige los campos marcados para guardar."
                )
            }
            return
        }

        val precioFinal = precioConvertido!!

        viewModelScope.launch {
            try {
                if (actual.idEditando != null) {
                    val platilloActualizado = PlatilloEntity(
                        id = actual.idEditando,
                        nombre = nombreLimpio,
                        categoria = categoriaLimpia,
                        precio = precioFinal,
                        descripcion = descripcionLimpia
                    )
                    repository.actualizarPlatillo(platilloActualizado)
                    _mensajeGeneral.value = "Platillo actualizado correctamente."
                } else {
                    val nuevoPlatillo = PlatilloEntity(
                        nombre = nombreLimpio,
                        categoria = categoriaLimpia,
                        precio = precioFinal,
                        descripcion = descripcionLimpia
                    )
                    repository.insertarPlatillo(nuevoPlatillo)
                    _mensajeGeneral.value = "Platillo guardado correctamente."
                }

                _formularioState.update {
                    it.copy(guardadoExitoso = true, mensajeEstado = null)
                }
            } catch (e: Exception) {
                _formularioState.update {
                    it.copy(
                        mensajeEstado = "Error al guardar en la base local: ${e.localizedMessage ?: "intenta de nuevo"}"
                    )
                }
            }
        }
    }

    fun consumirGuardadoExitoso() {
        _formularioState.update { it.copy(guardadoExitoso = false) }
    }

    fun solicitarEliminarPlatillo(platillo: PlatilloEntity) {
        _platilloAEliminar.value = platillo
    }

    fun cancelarEliminarPlatillo() {
        _platilloAEliminar.value = null
    }

    fun confirmarEliminarPlatillo() {
        val objetivo = _platilloAEliminar.value ?: return
        viewModelScope.launch {
            try {
                repository.eliminarPlatillo(objetivo)
                _platilloAEliminar.value = null
                _mensajeGeneral.value = "Platillo \"${objetivo.nombre}\" eliminado."
            } catch (e: Exception) {
                _platilloAEliminar.value = null
                _mensajeGeneral.value = "No se pudo eliminar el platillo."
            }
        }
    }

    fun limpiarMensajeGeneral() {
        _mensajeGeneral.value = null
    }

    companion object {
        fun provideFactory(repository: PlatilloRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(PlatilloViewModel::class.java)) {
                        return PlatilloViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        }
    }
}