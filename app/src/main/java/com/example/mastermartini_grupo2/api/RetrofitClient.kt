package com.example.mastermartini_grupo2.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



object RetrofitClient {

    // API externa: Explorar recetas
    private const val BASE_URL = "https://dummyjson.com/"

    // Microservicio Spring Boot: Mis recetas
    private const val BACKEND_URL = "http://127.0.0.1:8081/api/v1/"

    // Conexión con DummyJSON
    val recipeApi: RecipeApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RecipeApi::class.java)
    }

    // Conexión con Spring Boot
    val recetaBackendApi: RecetaBackendApi by lazy {
        Retrofit.Builder()
            .baseUrl(BACKEND_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RecetaBackendApi::class.java)
    }
}