package com.example.mastermartini_grupo2.model

data class User(
    val nombre: String,
    val correo: String,
    val telefono: String,
    val direccion: String,
    val rutEmpresa: String,
    val tipoNegocio: String,
    val tamanoNegocio: String,
    val preferenciasContenido: String,
    val contrasena: String,
    val rol: String
)
