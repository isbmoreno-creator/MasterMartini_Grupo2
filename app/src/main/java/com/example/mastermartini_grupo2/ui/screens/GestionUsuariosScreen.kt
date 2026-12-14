package com.example.mastermartini_grupo2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mastermartini_grupo2.model.User
import com.example.mastermartini_grupo2.ui.theme.VerdeMasterMartini
import com.example.mastermartini_grupo2.viewmodel.UserViewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestionUsuariosScreen(
    onBackClick: () -> Unit,
    userViewModel: UserViewModel = viewModel()
) {

    var usuarios by remember {
        mutableStateOf<List<User>>(emptyList())
    }

    var usuarioSeleccionado by remember {
        mutableStateOf<User?>(null)
    }

    var rolSeleccionado by remember {
        mutableStateOf("")
    }

    // Cargar usuarios
    LaunchedEffect(Unit) {
        usuarios = userViewModel.getUsers()
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Gestión de usuarios",
                        color = Color.White
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBackClick
                    ) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },

                colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                    containerColor = VerdeMasterMartini,
                    titleContentColor = Color.White
                )
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "Usuarios registrados",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = VerdeMasterMartini
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            if (usuarios.isEmpty()) {

                Text(
                    text = "No hay usuarios registrados.",
                    color = Color.Gray
                )

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),

                    contentPadding = PaddingValues(
                        bottom = 20.dp
                    ),

                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(usuarios) { usuario ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),

                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),

                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                Text(
                                    text = usuario.nombre,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = VerdeMasterMartini
                                )

                                Spacer(
                                    modifier = Modifier.height(4.dp)
                                )

                                Text(
                                    text = usuario.correo,
                                    color = Color.Gray
                                )

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Text(
                                    text = "Rol actual: ${usuario.rol}",
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(10.dp)
                                )

                                Button(
                                    onClick = {

                                        usuarioSeleccionado = usuario
                                        rolSeleccionado = usuario.rol

                                    },

                                    modifier = Modifier.fillMaxWidth(),

                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = VerdeMasterMartini,
                                        contentColor = Color.White
                                    )
                                ) {

                                    Text("Cambiar rol")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // ==========================================
    // DIÁLOGO PARA CAMBIAR ROL
    // ==========================================

    usuarioSeleccionado?.let { usuario ->

        AlertDialog(

            onDismissRequest = {
                usuarioSeleccionado = null
            },

            title = {
                Text("Cambiar rol")
            },

            text = {

                Column {

                    Text(
                        text = "Usuario: ${usuario.nombre}",
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        text = "Selecciona un nuevo rol:"
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    // ADMINISTRADOR
                    Button(
                        onClick = {
                            rolSeleccionado = "Administrador"
                        },

                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeMasterMartini,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Administrador")
                    }

                    // SUPERVISOR
                    Button(
                        onClick = {
                            rolSeleccionado = "Supervisor"
                        },

                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeMasterMartini,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Supervisor")
                    }

                    // VENDEDOR
                    Button(
                        onClick = {
                            rolSeleccionado = "Vendedor"
                        },

                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeMasterMartini,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Vendedor")
                    }

                    // CLIENTE
                    Button(
                        onClick = {
                            rolSeleccionado = "Cliente"
                        },

                        modifier = Modifier.fillMaxWidth(),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeMasterMartini,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Cliente")
                    }

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "Rol seleccionado: $rolSeleccionado",
                        fontWeight = FontWeight.Bold,
                        color = VerdeMasterMartini
                    )
                }
            },

            confirmButton = {

                Button(
                    onClick = {

                        userViewModel.updateUserRole(
                            usuario.correo,
                            rolSeleccionado
                        )

                        usuarios = usuarios.map {

                            if (
                                it.correo.equals(
                                    usuario.correo,
                                    ignoreCase = true
                                )
                            ) {

                                it.copy(
                                    rol = rolSeleccionado
                                )

                            } else {

                                it
                            }
                        }

                        usuarioSeleccionado = null
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeMasterMartini,
                        contentColor = Color.White
                    )
                ) {

                    Text("Guardar")
                }
            },

            dismissButton = {

                Button(
                    onClick = {
                        usuarioSeleccionado = null
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeMasterMartini,
                        contentColor = Color.White
                    )
                ) {

                    Text("Cancelar")
                }
            }
        )
    }
}