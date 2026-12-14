package com.example.mastermartini_grupo2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mastermartini_grupo2.model.Product
import com.example.mastermartini_grupo2.model.User
import com.example.mastermartini_grupo2.ui.screens.GestionUsuariosScreen
import com.example.mastermartini_grupo2.ui.screens.HomeScreen
import com.example.mastermartini_grupo2.ui.screens.LoginScreen
import com.example.mastermartini_grupo2.ui.screens.MainScreen
import com.example.mastermartini_grupo2.ui.screens.PreferencesScreen
import com.example.mastermartini_grupo2.ui.screens.ProfileScreen
import com.example.mastermartini_grupo2.ui.screens.RegisterScreen
import com.example.mastermartini_grupo2.ui.screens.recipes.AddProductScreen
import com.example.mastermartini_grupo2.ui.screens.recipes.ProductListScreen
import com.example.mastermartini_grupo2.ui.screens.recipes.RecipeListScreen
import com.example.mastermartini_grupo2.ui.screens.recipes.ServiceListScreen
import com.example.mastermartini_grupo2.ui.theme.MasterMartini_Grupo2Theme
import com.example.mastermartini_grupo2.viewmodel.ProductViewModel
import com.example.mastermartini_grupo2.viewmodel.UserViewModel
import com.example.mastermartini_grupo2.model.obtenerRolUsuario
import com.example.mastermartini_grupo2.ui.screens.RecuperarContrasenaScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MasterMartini_Grupo2Theme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val productViewModel: ProductViewModel = viewModel()

    val context = LocalContext.current

    // Usuario actualmente conectado
    var usuarioActual by remember {
        mutableStateOf<User?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        // ==========================================
        // HOME
        // ==========================================

        composable("home") {

            HomeScreen(

                onRegisterClick = {
                    navController.navigate("register")
                },

                onProfileClick = {
                    navController.navigate("profile")
                },

                onLoginClick = {
                    navController.navigate("login")
                }
            )
        }

        // ==========================================
        // PREFERENCIAS
        // ==========================================

        composable("preferences") {

            PreferencesScreen(

                onSaveSuccess = {
                    navController.popBackStack()
                }
            )
        }

        // ==========================================
        // REGISTRO
        // ==========================================

        composable("register") {

            RegisterScreen(

                onRegisterSuccess = {
                    navController.popBackStack()
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // ==========================================
        // LOGIN
        // ==========================================

        composable("login") {

            val userViewModel: UserViewModel = viewModel()

            LoginScreen(

                onLoginClick = { correo, contrasena, resultado ->

                    userViewModel.validarLogin(
                        correo,
                        contrasena
                    ) { usuario ->

                        // Guardamos el usuario conectado
                        usuarioActual = usuario

                        // Enviamos el resultado al LoginScreen
                        resultado(usuario)
                    }
                },

                onLoginSuccess = {

                    navController.navigate("main") {

                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                },
                onForgotPasswordClick = {
                    navController.navigate("recuperarContrasena")
                }
            )
        }

        composable("recuperarContrasena") {
            RecuperarContrasenaScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onPasswordChanged = {
                    navController.popBackStack()
                }
            )
        }

        // ==========================================
        // PERFIL
        // ==========================================

        composable("profile") {

            ProfileScreen(

                onPreferencesClick = {
                    navController.navigate("preferences")
                },

                onBackClick = {
                    navController.popBackStack()
                },

                onLogoutClick = {

                    usuarioActual = null

                    navController.navigate("home") {

                        popUpTo("main") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        // ==========================================
        // RECETAS
        // ==========================================

        composable("recipes") {

            RecipeListScreen(

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // ==========================================
        // PRODUCTOS
        // ==========================================

        composable("products") {

            ProductListScreen(

                onBackClick = {
                    navController.popBackStack()
                },

                productViewModel = productViewModel,

                onAddProductClick = {
                    navController.navigate("addProduct")
                },

                rolUsuario = usuarioActual?.rol ?: "Cliente"
            )
        }

        // ==========================================
        // AGREGAR PRODUCTO
        // ==========================================

        composable("addProduct") {

            AddProductScreen(

                onBackClick = {
                    navController.popBackStack()
                },

                onAddProduct = { name, description, price, image ->

                    val product = Product(
                        id = 0,
                        name = name,
                        description = description,
                        price = price,
                        image = image
                    )

                    productViewModel.addProduct(product) {

                        Toast.makeText(
                            context,
                            "Producto agregado correctamente",
                            Toast.LENGTH_SHORT
                        ).show()

                        navController.popBackStack()
                    }
                }
            )
        }

        // ==========================================
        // SERVICIOS
        // ==========================================

        composable("services") {

            ServiceListScreen(

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // ==========================================
        // GESTIÓN DE USUARIOS
        // ==========================================

        composable("gestionUsuarios") {

            // Seguridad adicional:
            // solamente el Administrador puede acceder
            val rol = obtenerRolUsuario(
                usuarioActual?.rol ?: "Cliente"
            )

            if (rol.puedeGestionarUsuarios()) {

                GestionUsuariosScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )

            } else {

                navController.popBackStack()
            }
        }

        // ==========================================
        // MAIN
        // ==========================================

        composable("main") {

            MainScreen(

                onProfileClick = {
                    navController.navigate("profile")
                },

                onRecipesClick = {
                    navController.navigate("recipes")
                },

                onProductsClick = {
                    navController.navigate("products")
                },

                onServicesClick = {
                    navController.navigate("services")
                },

                onGestionUsuariosClick = {

                    // Solo Administrador
                    val rol = obtenerRolUsuario(
                        usuarioActual?.rol ?: "Cliente"
                    )

                    if (rol.puedeGestionarUsuarios()) {
                        navController.navigate("gestionUsuarios")
                    }
                },

                rolUsuario = usuarioActual?.rol ?: "Cliente"
            )
        }
    }
}