package com.example.appdoyang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

val Guinda = Color(0xFF8E1B24)
val FondoClaro = Color(0xFFF7F4F0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppDoyang()
            }
        }
    }
}

/**
 * Raíz de la app (todo en la misma Activity).
 * usuarioActual vale null mientras nadie haya iniciado sesión.
 */
@Composable
fun AppDoyang() {
    var usuarioActual by remember { mutableStateOf<String?>(null) }
    val usuario = usuarioActual

    if (usuario == null) {
        PantallaInicio(onAcceder = { usuarioActual = it })
    } else {
        MisMedallasLayout(usuario = usuario)
    }
}
