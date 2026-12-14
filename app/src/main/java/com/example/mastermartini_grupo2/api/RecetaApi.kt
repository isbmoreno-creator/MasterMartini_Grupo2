package com.example.mastermartini_grupo2.api
import com.example.mastermartini_grupo2.model.Recipe
import retrofit2.http.GET
import retrofit2.http.Path

interface RecetaApi {

    @GET("recetas")
    suspend fun obtenerRecetas(): List<Recipe>

    @GET("recetas/{id}")
    suspend fun obtenerReceta(
        @Path("id") id: Long
    ): Recipe
}