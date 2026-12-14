
package com.example.mastermartini_grupo2.api

import com.example.mastermartini_grupo2.model.Recipe
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface RecetaBackendApi {

    @GET("recetas")
    suspend fun obtenerRecetas(): Response<List<Recipe>>

    @GET("recetas/{id}")
    suspend fun obtenerReceta(
        @Path("id") id: Long
    ): Response<Recipe>

    @Multipart
    @POST("recetas")
    suspend fun crearReceta(
        @Part("name") name: RequestBody,
        @Part("descripcion") descripcion: RequestBody,
        @Part("tiempo") tiempo: RequestBody,
        @Part imagen: MultipartBody.Part
    ): Response<Recipe>

    @Multipart
    @PUT("recetas/{id}")
    suspend fun actualizarReceta(
        @Path("id") id: Long,
        @Part("name") name: RequestBody,
        @Part("descripcion") descripcion: RequestBody,
        @Part("tiempo") tiempo: RequestBody,
        @Part imagen: MultipartBody.Part?
    ): Response<Recipe>

    @DELETE("recetas/{id}")
    suspend fun eliminarReceta(
        @Path("id") id: Long
    ): Response<Void>
}
