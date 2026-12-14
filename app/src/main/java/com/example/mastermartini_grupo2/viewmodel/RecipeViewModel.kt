
package com.example.mastermartini_grupo2.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mastermartini_grupo2.model.Recipe
import com.example.mastermartini_grupo2.model.ApiRecipe
import com.example.mastermartini_grupo2.api.repository.ApiRecipeRepository
import com.example.mastermartini_grupo2.api.repository.RecipeBackendRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.MultipartBody

class RecipeViewModel(application: Application) :
    AndroidViewModel(application) {

    private val apiRepository = ApiRecipeRepository()
    private val backendRepository = RecipeBackendRepository()

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private val _errorMisRecetas = MutableStateFlow<String?>(null)
    val errorMisRecetas: StateFlow<String?> = _errorMisRecetas.asStateFlow()

    private val _apiRecipes = MutableStateFlow<List<ApiRecipe>>(emptyList())
    val apiRecipes: StateFlow<List<ApiRecipe>> = _apiRecipes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadRecipes()
    }

    // Carga las recetas de ambas fuentes
    fun loadRecipes() {
        loadMyRecipes()
        loadExploreRecipes()
    }

    // MIS RECETAS: Spring Boot + MySQL
    fun loadMyRecipes() {
        viewModelScope.launch {
            try {
                val response = backendRepository.obtenerRecetas()

                _recipes.value = response

                android.util.Log.d(
                    "BACKEND",
                    "Conexión exitosa: ${response.size} recetas"
                )

            } catch (e: Exception) {
                android.util.Log.e("BACKEND", "Error: ${e.message}", e)
                _errorMisRecetas.value =
                    "Error al conectar: ${e.message}"
            }
        }
    }

    // EXPLORAR RECETAS: DummyJSON
    fun loadExploreRecipes() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _apiRecipes.value = apiRepository.getRecipes()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar las recetas"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Convierte los datos de texto a RequestBody
    private fun textoRequestBody(texto: String) =
        texto.toRequestBody("text/plain".toMediaTypeOrNull())

    // Convierte la imagen seleccionada en Multipart
    private fun crearParteImagen(uri: Uri): MultipartBody.Part {

        val resolver = getApplication<Application>().contentResolver

        val tipoImagen = resolver.getType(uri) ?: "image/jpeg"

        val bytes = resolver.openInputStream(uri)?.use {
            it.readBytes()
        } ?: throw Exception("No se pudo leer la imagen seleccionada")

        val nombreArchivo = uri.lastPathSegment
            ?.substringAfterLast("/")
            ?: "receta.jpg"

        val requestBody = bytes.toRequestBody(
            tipoImagen.toMediaTypeOrNull()
        )

        return MultipartBody.Part.createFormData(
            "imagen",
            nombreArchivo,
            requestBody
        )
    }

    // CREAR RECETA EN SPRING BOOT
    fun addRecipe(recipe: Recipe, imageUri: Uri) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val imagen = crearParteImagen(imageUri)

                backendRepository.crearReceta(
                    name = textoRequestBody(recipe.name),
                    descripcion = textoRequestBody(recipe.description),
                    tiempo = textoRequestBody(recipe.estimatedTime),
                    imagen = imagen
                )

                loadMyRecipes()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al crear la receta"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // ELIMINAR RECETA DE SPRING BOOT
    fun deleteRecipe(id: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val success = backendRepository.eliminarReceta(id)

                if (success) {
                    _recipes.value = backendRepository.obtenerRecetas()
                } else {
                    _error.value = "No se pudo eliminar la receta"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al eliminar la receta"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // EDITAR RECETA EN SPRING BOOT
    fun updateRecipe(recipe: Recipe, imageUri: Uri? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val imagen = imageUri?.let { crearParteImagen(it) }

                backendRepository.actualizarReceta(
                    id = recipe.id,
                    name = textoRequestBody(recipe.name),
                    descripcion = textoRequestBody(recipe.description),
                    tiempo = textoRequestBody(recipe.estimatedTime),
                    imagen = imagen
                )

                _recipes.value = backendRepository.obtenerRecetas()

            } catch (e: Exception) {
                _error.value = e.message ?: "Error al actualizar la receta"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // EDITAR RECETA DE DUMMYJSON
    fun updateApiRecipe(recipe: ApiRecipe) {
        viewModelScope.launch {
            _error.value = null

            try {
                val result = apiRepository.updateRecipe(recipe)

                if (result == null) {
                    _error.value = "No se pudo editar la receta de la API"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al editar la receta"
            }
        }
    }

    // ELIMINAR RECETA DE DUMMYJSON
    fun deleteApiRecipe(id: Int) {
        viewModelScope.launch {
            _error.value = null

            try {
                val success = apiRepository.deleteRecipe(id)

                if (!success) {
                    _error.value = "No se pudo eliminar la receta de la API"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al eliminar la receta"
            }
        }
    }

    // VALIDACIONES
    fun getRecipeValidationErrors(recipe: Recipe): Set<String> {

        val errors = mutableSetOf<String>()

        if (recipe.name.isBlank()) {
            errors.add("nombre")
        }

        if (recipe.description.isBlank()) {
            errors.add("descripcion")
        }

        if (recipe.estimatedTime.isBlank()) {
            errors.add("tiempo")
        }

        return errors
    }
}




