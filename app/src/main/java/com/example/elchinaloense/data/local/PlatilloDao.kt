package com.example.elchinaloense.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PlatilloDao {

    @Query("SELECT * FROM platillos ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<PlatilloEntity>>

    @Query("SELECT * FROM platillos WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): PlatilloEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(platillo: PlatilloEntity): Long

    @Update
    suspend fun actualizar(platillo: PlatilloEntity)

    @Delete
    suspend fun eliminar(platillo: PlatilloEntity)
}