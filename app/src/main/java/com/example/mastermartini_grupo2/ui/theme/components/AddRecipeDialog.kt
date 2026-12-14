
package com.example.mastermartini_grupo2.ui.theme.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mastermartini_grupo2.model.Recipe

private val VerdeRecipe = Color(0xFF005B4F)
private val DoradoRecipe = Color(0xFFC9A500)

@Composable
fun AddRecipeDialog(
    onAgregar: (Recipe, Uri) -> Unit,
    onCerrar: () -> Unit,
    onValidate: (Recipe) -> Set<String>
) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var tiempo by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    var error by remember { mutableStateOf("") }

    val selectorImagen = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            imagenUri = uri
            error = ""
        }
    }

    AlertDialog(
        onDismissRequest = onCerrar,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp),
        title = {
            Text(
                text = "Agregar receta",
                color = VerdeRecipe,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = {
                        nombre = it
                        error = ""
                    },
                    label = { Text("Nombre de la receta") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = descripcion,
                    onValueChange = {
                        descripcion = it
                        error = ""
                    },
                    label = { Text("Ingredientes y preparación") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )

                OutlinedTextField(
                    value = tiempo,
                    onValueChange = {
                        tiempo = it
                        error = ""
                    },
                    label = { Text("Tiempo estimado") },
                    placeholder = { Text("Ej: 45 minutos") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Button(
                    onClick = {
                        selectorImagen.launch("image/*")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeRecipe,
                        contentColor = DoradoRecipe
                    )
                ) {
                    Text("Seleccionar fotografía")
                }

                if (imagenUri != null) {
                    RecipePhoto(
                        imagePath = imagenUri.toString(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                    )
                }

                if (error.isNotBlank()) {
                    Text(
                        text = error,
                        color = Color.Red
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val nuevaReceta = Recipe(
                        name = nombre.trim(),
                        description = descripcion.trim(),
                        estimatedTime = tiempo.trim()
                    )

                    val errores = onValidate(nuevaReceta)

                    when {
                        errores.contains("nombre") -> {
                            error = "Ingresa el nombre de la receta."
                        }

                        errores.contains("descripcion") -> {
                            error = "Ingresa la descripción."
                        }

                        errores.contains("tiempo") -> {
                            error = "Ingresa el tiempo estimado."
                        }

                        imagenUri == null -> {
                            error = "Selecciona una fotografía para la receta."
                        }

                        else -> {
                            error = ""
                            onAgregar(nuevaReceta, imagenUri!!)
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdeRecipe,
                    contentColor = DoradoRecipe
                )
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onCerrar) {
                Text(
                    text = "Cancelar",
                    color = VerdeRecipe
                )
            }
        }
    )
}
