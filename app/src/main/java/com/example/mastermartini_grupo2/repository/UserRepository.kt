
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
            gson.fromJson(json, Array<User>::class.java).toList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Agregar un usuario
    suspend fun addUser(user: User) {
        context.dataStore.edit { preferences ->

            val usuarios = try {
                gson.fromJson(
                    preferences[USUARIOS] ?: "[]",
                    Array<User>::class.java
                ).toMutableList()
            } catch (e: Exception) {
                mutableListOf()
            }

            usuarios.removeAll {
                it.correo.equals(user.correo, ignoreCase = true)
            }

            usuarios.add(user)

            preferences[USUARIOS] = gson.toJson(usuarios)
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

            context.dataStore.edit { preferences ->
                preferences[USUARIOS] = gson.toJson(usuarios)
            }
        }
    }

    // Obtener usuario actualmente conectado
    suspend fun getUser(): User? {
        val preferences = context.dataStore.data.first()

        val correoActual = preferences[USUARIO_ACTUAL] ?: return null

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

    // Cambiar usuario actualmente conectado
    suspend fun setCurrentUser(correo: String) {
        context.dataStore.edit { preferences ->
            preferences[USUARIO_ACTUAL] = correo
        }
    }

    // Cambiar rol de usuario
    suspend fun updateUserRole(correo: String, nuevoRol: String) {
        val usuarios = getUsers().toMutableList()

        val posicion = usuarios.indexOfFirst {
            it.correo.equals(correo, ignoreCase = true)
        }

        if (posicion != -1) {
            usuarios[posicion] = usuarios[posicion].copy(rol = nuevoRol)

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

    // Recuperar contraseña
    suspend fun recuperarContrasena(
        correo: String,
        nuevaContrasena: String
    ): Boolean {
        val usuarios = getUsers().toMutableList()

        val posicion = usuarios.indexOfFirst {
            it.correo.equals(correo.trim(), ignoreCase = true)
        }

        if (posicion == -1) {
            return false
        }

        usuarios[posicion] = usuarios[posicion].copy(
            contrasena = nuevaContrasena
        )

        context.dataStore.edit { preferences ->
            preferences[USUARIOS] = gson.toJson(usuarios)
        }

        return true
    }

    // Limpiar datos para aislar las pruebas unitarias
    suspend fun clearDataForTest() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
