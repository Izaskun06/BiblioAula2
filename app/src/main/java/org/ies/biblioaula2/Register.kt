package org.ies.biblioaula2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.biblioaula2.ui.theme.BiblioAulaTheme

class Register : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BiblioAulaTheme {
                PantallaRegistro { finish() }
            }
        }
    }
}

@Composable
fun PantallaRegistro(volver: () -> Unit = {}) {
    val tiposUsuario = listOf("Alumno", "Profesor", "Bibliotecario")

    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var repetirContrasena by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }
    var tipoElegido by remember { mutableStateOf(tiposUsuario[0]) }
    var mensaje by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_biblioaula),
                contentDescription = "Logo de BiblioAula2",
                modifier = Modifier.size(80.dp)
            )
            Text(text = "BiblioAula2", fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(text = "Crea tu cuenta")

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = if (verContrasena) VisualTransformation.None
                else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = repetirContrasena,
                onValueChange = { repetirContrasena = it },
                label = { Text("Repite la contraseña") },
                singleLine = true,
                visualTransformation = if (verContrasena) VisualTransformation.None
                else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = verContrasena,
                    onCheckedChange = { verContrasena = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Ver contraseñas")
            }

            Text(text = "Soy:", fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                tiposUsuario.forEach { tipo ->
                    RadioButton(
                        selected = (tipo == tipoElegido),
                        onClick = { tipoElegido = tipo }
                    )
                    Text(
                        text = tipo,
                        modifier = Modifier.clickable { tipoElegido = tipo }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (nombre.isBlank() || correo.isBlank() || contrasena.isBlank() || repetirContrasena.isBlank()) {
                        mensaje = "Tienes que rellenar todos los campos"
                    } else if (!correo.contains("@")) {
                        mensaje = "El correo tiene que llevar @"
                    } else if (contrasena.length < 6) {
                        mensaje = "La contraseña tiene que tener 6 caracteres o más"
                    } else if (contrasena != repetirContrasena) {
                        mensaje = "Las contraseñas no son iguales"
                    } else {
                        mensaje = "¡Cuenta creada! Bienvenido/a, $nombre ($tipoElegido)"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Crear cuenta")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = mensaje)
            Button(onClick = volver) {
                Text("Volver al login")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaRegistroPreview() {
    BiblioAulaTheme {
        PantallaRegistro()
    }
}
