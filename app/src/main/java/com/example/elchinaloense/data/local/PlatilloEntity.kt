package com.example.elchinaloense.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "platillos")
data class PlatilloEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val descripcion: String
)