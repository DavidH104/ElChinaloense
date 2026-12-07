package com.example.elchinaloense.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.elchinaloense.data.local.UsuarioEntity
import com.example.elchinaloense.data.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginState(
    val correo: String = "",
    val password: String = "",
    val errorCorreo: String? = null,
    val errorPassword: String? = null,
    val mensajeError: String? = null,
    val loginExitoso: Boolean = false
)

data class FormularioUsuarioState(
    val idEditando: Int? = null,
    val nombre: String = "",
    val correo: String = "",
    val password: String = "",
    val rol: String = "cliente",
    val errorNombre: String? = null,
    val errorCorreo: String? = null,
    val errorPassword: String? = null,
    val mensajeEstado: String? = null,
    val guardadoExitoso: Boolean = false
) {
    val esEdicion: Boolean get() = idEditando != null
}

class UsuarioViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    val usuarios: StateFlow<List<UsuarioEntity>> = repository.usuarios
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _usuarioActivo = MutableStateFlow<UsuarioEntity?>(null)
    val usuarioActivo: StateFlow<UsuarioEntity?> = _usuarioActivo.asStateFlow()

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    private val _formularioState = MutableStateFlow(FormularioUsuarioState())
    val formularioState: StateFlow<FormularioUsuarioState> = _formularioState.asStateFlow()

    private val _usuarioAEliminar = MutableStateFlow<UsuarioEntity?>(null)
    val usuarioAEliminar: StateFlow<UsuarioEntity?> = _usuarioAEliminar.asStateFlow()

    private val _mensajeGeneral = MutableStateFlow<String?>(null)
    val mensajeGeneral: StateFlow<String?> = _mensajeGeneral.asStateFlow()

    // --- LOGIN ---
    fun onLoginCorreoChange(valor: String) {
        _loginState.update { it.copy(correo = valor, errorCorreo = null, mensajeError = null) }
    }

    fun onLoginPasswordChange(valor: String) {
        _loginState.update { it.copy(password = valor, errorPassword = null, mensajeError = null) }
    }

    fun iniciarSesion() {
        val actual = _loginState.value
        val correoLimpio = actual.correo.trim()
        val passLimpia = actual.password.trim()

        val errCorreo = when {
            correoLimpio.isEmpty() -> "Ingresa tu correo electrónico."
            !Patterns.EMAIL_ADDRESS.matcher(correoLimpio).matches() -> "Formato de correo no válido."
            else -> null
        }
        val errPass = if (passLimpia.isEmpty()) "Ingresa tu contraseña." else null

        if (errCorreo != null || errPass != null) {
            _loginState.update { it.copy(errorCorreo = errCorreo, errorPassword = errPass) }
            return
        }

        viewModelScope.launch {
            val encontrado = repository.iniciarSesion(correoLimpio, passLimpia)
            if (encontrado != null) {
                _usuarioActivo.value = encontrado
                _loginState.value = LoginState(loginExitoso = true)
            } else {
                _loginState.update { it.copy(mensajeError = "Correo o contraseña incorrectos.") }
            }
        }
    }

    fun consumirLoginExitoso() {
        _loginState.update { it.copy(loginExitoso = false) }
    }

    fun cerrarSesion() {
        _usuarioActivo.value = null
        _loginState.value = LoginState()
    }

    // --- FORMULARIO CRUD USUARIOS ---
    fun prepararNuevoUsuario() {
        _formularioState.value = FormularioUsuarioState()
    }

    fun cargarUsuarioParaEditar(id: Int) {
        viewModelScope.launch {
            val encontrado = repository.obtenerPorId(id)
            if (encontrado != null) {
                _formularioState.value = FormularioUsuarioState(
                    idEditando = encontrado.id,
                    nombre = encontrado.nombre,
                    correo = encontrado.correo,
                    password = encontrado.password,
                    rol = encontrado.rol
                )
            } else {
                _mensajeGeneral.value = "No se encontró el usuario seleccionado."
            }
        }
    }

    fun onNombreChange(valor: String) {
        _formularioState.update { it.copy(nombre = valor, errorNombre = null, mensajeEstado = null) }
    }

    fun onCorreoChange(valor: String) {
        _formularioState.update { it.copy(correo = valor, errorCorreo = null, mensajeEstado = null) }
    }

    fun onPasswordChange(valor: String) {
        _formularioState.update { it.copy(password = valor, errorPassword = null, mensajeEstado = null) }
    }

    fun onRolChange(valor: String) {
        _formularioState.update { it.copy(rol = valor, mensajeEstado = null) }
    }

    fun guardarUsuario() {
        val actual = _formularioState.value
        val nombreLimpio = actual.nombre.trim()
        val correoLimpio = actual.correo.trim()
        val passLimpia = actual.password.trim()
        val rolFinal = actual.rol.ifBlank { "cliente" }

        val errNombre = if (nombreLimpio.isEmpty()) "El nombre es obligatorio." else null
        val errCorreo = when {
            correoLimpio.isEmpty() -> "El correo es obligatorio."
            !Patterns.EMAIL_ADDRESS.matcher(correoLimpio).matches() -> "Ingresa un correo válido."
            else -> null
        }
        val errPass = when {
            passLimpia.isEmpty() -> "La contraseña es obligatoria."
            passLimpia.length < 4 -> "Mínimo 4 caracteres."
            else -> null
        }

        if (errNombre != null || errCorreo != null || errPass != null) {
            _formularioState.update {
                it.copy(
                    errorNombre = errNombre,
                    errorCorreo = errCorreo,
                    errorPassword = errPass,
                    mensajeEstado = "Corrige los campos marcados para continuar."
                )
            }
            return
        }

        viewModelScope.launch {
            try {
                if (actual.idEditando != null) {
                    val actualizado = UsuarioEntity(
                        id = actual.idEditando,
                        nombre = nombreLimpio,
                        correo = correoLimpio,
                        password = passLimpia,
                        rol = rolFinal
                    )
                    repository.actualizarUsuario(actualizado)
                    _mensajeGeneral.value = "Usuario actualizado correctamente."
                } else {
                    if (repository.correoExiste(correoLimpio)) {
                        _formularioState.update {
                            it.copy(
                                errorCorreo = "Este correo ya está registrado.",
                                mensajeEstado = "El correo ya existe en la base local."
                            )
                        }
                        return@launch
                    }
                    val nuevo = UsuarioEntity(
                        nombre = nombreLimpio,
                        correo = correoLimpio,
                        password = passLimpia,
                        rol = if (correoLimpio.equals("admin@admin.com", ignoreCase = true)) "admin" else rolFinal
                    )
                    repository.insertarUsuario(nuevo)
                    _mensajeGeneral.value = "Usuario registrado correctamente."
                }
                _formularioState.update { it.copy(guardadoExitoso = true, mensajeEstado = null) }
            } catch (e: Exception) {
                _formularioState.update {
                    it.copy(mensajeEstado = "Error al guardar usuario: ${e.localizedMessage ?: "intenta de nuevo"}")
                }
            }
        }
    }

    fun consumirGuardadoExitoso() {
        _formularioState.update { it.copy(guardadoExitoso = false) }
    }

    // --- ELIMINAR ---
    fun solicitarEliminarUsuario(usuario: UsuarioEntity) {
        _usuarioAEliminar.value = usuario
    }

    fun cancelarEliminarUsuario() {
        _usuarioAEliminar.value = null
    }

    fun confirmarEliminarUsuario() {
        val objetivo = _usuarioAEliminar.value ?: return
        viewModelScope.launch {
            repository.eliminarUsuario(objetivo)
            _usuarioAEliminar.value = null
            _mensajeGeneral.value = "Usuario \"${objetivo.nombre}\" eliminado."
        }
    }

    fun limpiarMensajeGeneral() {
        _mensajeGeneral.value = null
    }

    companion object {
        fun provideFactory(repository: UsuarioRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(UsuarioViewModel::class.java)) {
                        return UsuarioViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        }
    }
}