package com.example.mastermartini_grupo2.api.repository

import com.example.mastermartini_grupo2.api.RetrofitClient
import com.example.mastermartini_grupo2.model.Recipe
import okhttp3.MultipartBody
import okhttp3.RequestBody

class RecipeBackendRepository {

    suspend fun obtenerRecetas(): List<Recipe> {
        val response = RetrofitClient.recetaBackendApi.obtenerRecetas()

        android.util.Log.d(
            "BACKEND",
            "Código HTTP: ${response.code()}"
        )

        android.util.Log.d(
            "BACKEND",
            "Respuesta: ${response.body()}"
        )

        if (response.isSuccessful) {
            return response.body() ?: emptyList()
        } else {
            throw Exception("Error al obtener recetas: ${response.code()}")
        }
    }

    suspend fun crearReceta(
        name: RequestBody,
        descripcion: RequestBody,
        tiempo: RequestBody,
        imagen: MultipartBody.Part
    ): Recipe {

        val response = RetrofitClient.recetaBackendApi.crearReceta(
            name, descripcion, tiempo, imagen
        )

        if (response.isSuccessful) {
            return response.body()
                ?: throw Exception("El servidor no devolvió la receta")
        } else {
            throw Exception("Error al crear receta: ${response.code()}")
        }
    }

    suspend fun actualizarReceta(
        id: Long,
        name: RequestBody,
        descripcion: RequestBody,
        tiempo: RequestBody,
        imagen: MultipartBody.Part?
    ): Recipe {

        val response = RetrofitClient.recetaBackendApi.actualizarReceta(
            id, name, descripcion, tiempo, imagen
        )

        if (response.isSuccessful) {
            return response.body()
                ?: throw Exception("El servidor no devolvió la receta")
        } else {
            throw Exception("Error al actualizar receta: ${response.code()}")
        }
    }

    suspend fun eliminarReceta(id: Long): Boolean {
        val response = RetrofitClient.recetaBackendApi.eliminarReceta(id)
        return response.isSuccessful
    }
}
