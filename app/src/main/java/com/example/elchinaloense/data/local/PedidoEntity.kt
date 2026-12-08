package com.example.elchinaloense.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pedidos")
data class PedidoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val cliente: String,
    val correoCliente: String,
    val resumenProductos: String,
    val total: Double,
    val estado: String = "preparando",
    val tiempoEstimado: String = "Por confirmar",
    val fecha: String
)