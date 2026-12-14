package com.example.mastermartini_grupo2.model

import com.google.gson.annotations.SerializedName
data class Recipe(
    val id: Long = 0L,
    val name: String,

    @SerializedName("descripcion")
    val description: String,

    @SerializedName("tiempo")
    val estimatedTime: String,

    @SerializedName("imagen")
    val imagePath: String? = null
)