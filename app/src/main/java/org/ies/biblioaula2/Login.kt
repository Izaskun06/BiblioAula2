package org.ies.biblioaula2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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

class Login : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BiblioAulaTheme {
                PantallaLogin { startActivity(Intent(this, Register::class.java)) }
            }
        }
    }
}

@Composable
fun PantallaLogin(abrirRegistro: () -> Unit = {}) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }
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
                modifier = Modifier.size(110.dp)
            )
            Text(text = "BiblioAula2", fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(text = "La biblioteca del instituto")

            Spacer(modifier = Modifier.height(32.dp))

            TextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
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
                Text(text = "Ver contraseña")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (correo.isBlank() || contrasena.isBlank()) {
                        mensaje = "Escribe tu correo y tu contraseña"
                    } else if (correo.trim() == "admin@biblioaula2.com" && contrasena == "admin123") {
                        mensaje = "¡Hola! Has entrado en BiblioAula2"
                    } else {
                        mensaje = "El correo o la contraseña no son correctos"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Iniciar sesión")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = mensaje)
            Button(onClick = abrirRegistro) {
                Text("Ir al registro")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaLoginPreview() {
    BiblioAulaTheme {
        PantallaLogin()
    }
}
