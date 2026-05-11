package com.example.desafio3.data.model

import com.google.gson.annotations.SerializedName

data class JobOffer(
    @SerializedName("id")
    val id: String = "",
    
    @SerializedName("puesto")
    val title: String = "",
    
    @SerializedName("empresa")
    val company: String = "",
    
    @SerializedName("descripcion")
    val description: String = "",
    
    @SerializedName("salario")
    val salary: String = "",
    
    val location: String = "" // No está en el JSON nuevo, pero lo mantenemos por compatibilidad si es necesario
)
