package com.example.elchinaloense.data.repository

import com.example.elchinaloense.data.local.UsuarioDao
import com.example.elchinaloense.data.local.UsuarioEntity
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(private val usuarioDao: UsuarioDao) {

    val usuarios: Flow<List<UsuarioEntity>> = usuarioDao.obtenerTodos()

    suspend fun obtenerPorId(id: Int): UsuarioEntity? = usuarioDao.obtenerPorId(id)

    suspend fun iniciarSesion(correo: String, password: String): UsuarioEntity? =
        usuarioDao.iniciarSesion(correo, password)

    suspend fun correoExiste(correo: String): Boolean =
        usuarioDao.obtenerPorCorreo(correo) != null

    suspend fun insertarUsuario(usuario: UsuarioEntity) = usuarioDao.insertar(usuario)

    suspend fun actualizarUsuario(usuario: UsuarioEntity) = usuarioDao.actualizar(usuario)

    suspend fun eliminarUsuario(usuario: UsuarioEntity) = usuarioDao.eliminar(usuario)
}