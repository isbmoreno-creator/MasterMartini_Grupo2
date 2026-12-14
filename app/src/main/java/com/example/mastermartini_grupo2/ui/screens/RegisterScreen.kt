package com.example.mastermartini_grupo2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mastermartini_grupo2.model.User
import com.example.mastermartini_grupo2.viewmodel.UserViewModel
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
private val VerdeMasterMartini = Color(0xFF005B4F)
private val DoradoMasterMartini = Color(0xFFC9A500)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onBackClick: () -> Unit
) {
    val userViewModel: UserViewModel = viewModel()

    val nombre = remember { mutableStateOf("") }
    val correo = remember { mutableStateOf("") }
    val telefono = remember { mutableStateOf("") }
    val direccion = remember { mutableStateOf("") }
    val rutEmpresa = remember { mutableStateOf("") }
    val tipoNegocio = remember { mutableStateOf("") }
    val tamanoNegocio = remember { mutableStateOf("") }
    val preferenciasContenido = remember { mutableStateOf("") }

    val errores = remember { mutableStateOf(setOf<String>()) }
    val registroExitoso = remember { mutableStateOf(false) }
    var contrasena by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("Cliente") }
    var rolExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Registro",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = VerdeMasterMartini,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        if (registroExitoso.value) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                AnimatedVisibility(
                    visible = registroExitoso.value,
                    enter = fadeIn() + scaleIn()
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Registro exitoso",
                            tint = VerdeMasterMartini,
                            modifier = Modifier.size(72.dp)
                        )

                        Text(
                            text = "¡Registro exitoso!",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "Tus datos fueron guardados correctamente.",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )

                        Button(
                            onClick = onRegisterSuccess,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdeMasterMartini
                            )
                        ) {
                            Text("Volver al inicio")
                        }
                    }
                }

        }

        } else {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Crea tu perfil",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Completa tus datos para comenzar.",
                    fontSize = 16.sp
                )

                TextField(
                    value = nombre.value,
                    onValueChange = {
                        nombre.value = it
                        errores.value = errores.value - "nombre"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Nombre") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Nombre"
                        )
                    },
                    isError = errores.value.contains("nombre"),
                    supportingText = {
                        if (errores.value.contains("nombre")) {
                            Text("El nombre es obligatorio")
                        }
                    }
                )

                TextField(
                    value = correo.value,
                    onValueChange = {
                        correo.value = it
                        errores.value = errores.value - "correo"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Correo") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Correo"
                        )
                    },
                    isError = errores.value.contains("correo"),
                    supportingText = {
                        if (errores.value.contains("correo")) {
                            Text("Ingresa un correo válido")
                        }
                    }
                )
                TextField(
                    value = contrasena,
                    onValueChange = { contrasena = it },
                    label = { Text("Contraseña") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Contraseña"
                        )
                    },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                TextField(
                    value = telefono.value,
                    onValueChange = {
                        telefono.value = it
                        errores.value = errores.value - "telefono"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Teléfono") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "Teléfono"
                        )
                    },
                    isError = errores.value.contains("telefono"),
                    supportingText = {
                        if (errores.value.contains("telefono")) {
                            Text("Ingresa un teléfono válido")
                        }
                    }
                )

                TextField(
                    value = direccion.value,
                    onValueChange = {
                        direccion.value = it
                        errores.value = errores.value - "direccion"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Dirección") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Dirección"
                        )
                    },
                    isError = errores.value.contains("direccion"),
                    supportingText = {
                        if (errores.value.contains("direccion")) {
                            Text("La dirección es obligatoria")
                        }
                    }
                )

                TextField(
                    value = rutEmpresa.value,
                    onValueChange = {
                        rutEmpresa.value = it
                        errores.value = errores.value - "rutEmpresa"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("RUT de empresa") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Business,
                            contentDescription = "RUT de empresa"
                        )
                    },
                    isError = errores.value.contains("rutEmpresa"),
                    supportingText = {
                        if (errores.value.contains("rutEmpresa")) {
                            Text("Ingresa un RUT válido")
                        }
                    }
                )

                TextField(
                    value = tipoNegocio.value,
                    onValueChange = {
                        tipoNegocio.value = it
                        errores.value = errores.value - "tipoNegocio"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Tipo de negocio") },
                    isError = errores.value.contains("tipoNegocio"),
                    supportingText = {
                        if (errores.value.contains("tipoNegocio")) {
                            Text("El tipo de negocio es obligatorio")
                        }
                    }
                )

                TextField(
                    value = tamanoNegocio.value,
                    onValueChange = {
                        tamanoNegocio.value = it
                        errores.value = errores.value - "tamanoNegocio"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Tamaño de negocio") },
                    isError = errores.value.contains("tamanoNegocio"),
                    supportingText = {
                        if (errores.value.contains("tamanoNegocio")) {
                            Text("El tamaño del negocio es obligatorio")
                        }
                    }
                )

                TextField(
                    value = preferenciasContenido.value,
                    onValueChange = {
                        preferenciasContenido.value = it
                        errores.value = errores.value - "preferenciasContenido"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Preferencias de contenido") },
                    isError = errores.value.contains("preferenciasContenido"),
                    supportingText = {
                        if (errores.value.contains("preferenciasContenido")) {
                            Text("Las preferencias son obligatorias")
                        }
                    }
                )

                ExposedDropdownMenuBox(
                    expanded = rolExpanded,
                    onExpandedChange = {
                        rolExpanded = !rolExpanded
                    }
                ) {
                    TextField(
                        value = rol,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Rol") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = rolExpanded
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )

                    ExposedDropdownMenu(
                        expanded = rolExpanded,
                        onDismissRequest = {
                            rolExpanded = false
                        }
                    ) {
                        listOf(
                            "Administrador",
                            "Supervisor",
                            "Vendedor",
                            "Cliente"
                        ).forEach { opcion ->
                            DropdownMenuItem(
                                text = { Text(opcion) },
                                onClick = {
                                    rol = opcion
                                    rolExpanded = false
                                }
                            )
                        }
                    }
                }

                Button(
                    onClick = {

                        val user = User(
                            nombre = nombre.value,
                            correo = correo.value,
                            telefono = telefono.value,
                            direccion = direccion.value,
                            rutEmpresa = rutEmpresa.value,
                            tipoNegocio = tipoNegocio.value,
                            tamanoNegocio = tamanoNegocio.value,
                            preferenciasContenido = preferenciasContenido.value,
                            contrasena = contrasena,
                            rol = rol
                        )

                        val validationErrors =
                            userViewModel.getValidationErrors(user)

                        if (validationErrors.isEmpty()) {

                            userViewModel.addUser(user)

                            errores.value = emptySet()
                            registroExitoso.value = true

                        } else {

                            errores.value = validationErrors
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DoradoMasterMartini
                    )
                ) {
                    Text("Registrarse")
                }
            }
        }
    }
}

