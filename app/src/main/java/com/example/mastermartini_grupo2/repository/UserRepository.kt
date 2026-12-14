package com.example.mastermartini_grupo2.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mastermartini_grupo2.model.User
import com.google.gson.Gson
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class UserRepository(private val context: Context) {

    companion object {
        private val USUARIOS = stringPreferencesKey("usuarios")
        private val USUARIO_ACTUAL = stringPreferencesKey("usuario_actual")
    }

    private val gson = Gson()

    // Obtener todos los usuarios
    suspend fun getUsers(): List<User> {

        val preferences = context.dataStore.data.first()

        val json = preferences[USUARIOS] ?: return emptyList()

        return try {
            gson.fromJson(
                json,
                Array<User>::class.java
            ).toList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Agregar un usuario
    suspend fun addUser(user: User) {

        val usuarios = getUsers().toMutableList()

        usuarios.add(user)

        context.dataStore.edit { preferences ->

            preferences[USUARIOS] = gson.toJson(usuarios)

            // Dejamos este usuario como usuario actualmente conectado
            preferences[USUARIO_ACTUAL] = user.correo
        }
    }

    // Actualizar usuario
    suspend fun updateUser(user: User) {

        val usuarios = getUsers().toMutableList()

        val posicion = usuarios.indexOfFirst {
            it.correo.equals(user.correo, ignoreCase = true)
        }

        if (posicion != -1) {
            usuarios[posicion] = user
        }

        context.dataStore.edit { preferences ->

            preferences[USUARIOS] = gson.toJson(usuarios)
        }
    }

    // Obtener el usuario actualmente conectado
    suspend fun getUser(): User? {

        val preferences = context.dataStore.data.first()

        val correoActual = preferences[USUARIO_ACTUAL]
            ?: return null

        return getUsers().firstOrNull {
            it.correo.equals(correoActual, ignoreCase = true)
        }
    }

    // Buscar usuario por correo
    suspend fun getUserByEmail(correo: String): User? {

        return getUsers().firstOrNull {
            it.correo.equals(correo.trim(), ignoreCase = true)
        }
    }

    // Cambiar el usuario actualmente conectado
    suspend fun setCurrentUser(correo: String) {

        context.dataStore.edit { preferences ->
            preferences[USUARIO_ACTUAL] = correo
        }
    }

    // Cambiar el rol de un usuario
    suspend fun updateUserRole(
        correo: String,
        nuevoRol: String
    ) {

        val usuarios = getUsers().toMutableList()

        val posicion = usuarios.indexOfFirst {
            it.correo.equals(correo, ignoreCase = true)
        }

        if (posicion != -1) {

            val usuarioActualizado = usuarios[posicion].copy(
                rol = nuevoRol
            )

            usuarios[posicion] = usuarioActualizado

            context.dataStore.edit { preferences ->
                preferences[USUARIOS] = gson.toJson(usuarios)
            }
        }
    }

    // Validar inicio de sesión
    suspend fun validarLogin(
        correo: String,
        contrasena: String
    ): User? {

        val usuario = getUsers().firstOrNull {
            it.correo.equals(correo.trim(), ignoreCase = true) &&
                    it.contrasena == contrasena.trim()
        }

        if (usuario != null) {
            setCurrentUser(usuario.correo)
        }

        return usuario
    }

    suspend fun recuperarContrasena(correo: String, nuevaContrasena: String): Boolean {
        val usuarios = getUsers().toMutableList()

        val posicion = usuarios.indexOfFirst {
            it.correo.equals(correo.trim(), ignoreCase = true)
        }

        if (posicion == -1) {
            return false
        }

        val usuarioActualizado = usuarios[posicion].copy(
            contrasena = nuevaContrasena
        )

        usuarios[posicion] = usuarioActualizado

        context.dataStore.edit { preferences ->
            preferences[USUARIOS] = gson.toJson(usuarios)
        }

        return true
    }
}