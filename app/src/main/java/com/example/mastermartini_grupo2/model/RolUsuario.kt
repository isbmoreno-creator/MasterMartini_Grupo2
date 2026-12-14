package com.example.mastermartini_grupo2.model

interface RolUsuario {

    fun puedeVerProductos(): Boolean

    fun puedeAdministrarProductos(): Boolean

    fun puedeGestionarUsuarios(): Boolean
}


// ==========================================
// ADMINISTRADOR
// ==========================================

class RolAdministrador : RolUsuario {

    override fun puedeVerProductos(): Boolean {
        return true
    }

    override fun puedeAdministrarProductos(): Boolean {
        return true
    }

    override fun puedeGestionarUsuarios(): Boolean {
        return true
    }
}


// ==========================================
// SUPERVISOR
// ==========================================

class RolSupervisor : RolUsuario {

    override fun puedeVerProductos(): Boolean {
        return true
    }

    override fun puedeAdministrarProductos(): Boolean {
        return true
    }

    override fun puedeGestionarUsuarios(): Boolean {
        return false
    }
}


// ==========================================
// VENDEDOR
// ==========================================

class RolVendedor : RolUsuario {

    override fun puedeVerProductos(): Boolean {
        return true
    }

    override fun puedeAdministrarProductos(): Boolean {
        return false
    }

    override fun puedeGestionarUsuarios(): Boolean {
        return false
    }
}


// ==========================================
// CLIENTE
// ==========================================

class RolCliente : RolUsuario {

    override fun puedeVerProductos(): Boolean {
        return true
    }

    override fun puedeAdministrarProductos(): Boolean {
        return false
    }

    override fun puedeGestionarUsuarios(): Boolean {
        return false
    }
}


// ==========================================
// CONVERSOR DE ROL
// ==========================================

fun obtenerRolUsuario(rol: String): RolUsuario {

    return when (rol) {

        "Administrador" -> RolAdministrador()

        "Supervisor" -> RolSupervisor()

        "Vendedor" -> RolVendedor()

        else -> RolCliente()
    }
}