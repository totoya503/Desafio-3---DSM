package com.example.desafio3.data.model

data class User(
    val id: String = "",
    val nombre: String = "",
    val apellido: String = "",
    val correo: String = "",
    val rol: String = "", // "Candidato" or "Entrevistador"
    val años_experiencia: Int = 0,
    val titulo_academico: String = ""
)
