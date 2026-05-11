package com.example.desafio3.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "applications")
data class Application(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val candidatoId: String,
    val candidatoNombre: String,
    val ofertaId: String,
    val ofertaTitulo: String,
    val empresa: String = "",
    val descripcion: String = "",
    val salario: String = "",
    val resultado: String = "Pendiente", // Pendiente, Aprobado, Rechazado
    val fechaAplicacion: Long = System.currentTimeMillis(),
    val observaciones: String = ""
)
