package com.example.elchinaloense.data.repository

import com.example.elchinaloense.data.local.PlatilloDao
import com.example.elchinaloense.data.local.PlatilloEntity
import kotlinx.coroutines.flow.Flow

class PlatilloRepository(
    private val platilloDao: PlatilloDao
) {
    val platillos: Flow<List<PlatilloEntity>> = platilloDao.obtenerTodos()

    suspend fun obtenerPorId(id: Int): PlatilloEntity? {
        return platilloDao.obtenerPorId(id)
    }

    suspend fun insertarPlatillo(platillo: PlatilloEntity): Long {
        return platilloDao.insertar(platillo)
    }

    suspend fun actualizarPlatillo(platillo: PlatilloEntity) {
        platilloDao.actualizar(platillo)
    }

    suspend fun eliminarPlatillo(platillo: PlatilloEntity) {
        platilloDao.eliminar(platillo)
    }
}