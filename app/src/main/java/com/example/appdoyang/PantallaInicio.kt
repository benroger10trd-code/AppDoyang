package com.example.appdoyang

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Práctica 2.2. Ahora, al presionar ACCEDER, avisa con onAcceder(usuario)
 * y la app (AppDoyang) cambia a la pantalla Mis medallas.
 */
@Composable
fun PantallaInicio(onAcceder: (String) -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoClaro)
    ) {
        Encabezado()

        Formulario(
            usuario = usuario,
            onUsuarioChange = { usuario = it },
            contrasena = contrasena,
            onContrasenaChange = { contrasena = it },
            verContrasena = verContrasena,
            onVerContrasenaClick = { verContrasena = !verContrasena },
            onAccederClick = { onAcceder(usuario) }
        )
    }
}

/** Foto con degradado guinda y el logo encima. */
@Composable
fun Encabezado() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)),
        contentAlignment = Alignment.BottomCenter
    ) {
        Image(
            painter = painterResource(id = R.drawable.fondo_encabezado),
            contentDescription = stringResource(R.string.descripcion_fondo),
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        0f to Guinda.copy(alpha = 0.15f),
                        0.40f to Guinda.copy(alpha = 0.55f),
                        0.78f to Guinda,
                        1f to Guinda
                    )
                )
        )
        Image(
            painter = painterResource(id = R.drawable.logo_doyang),
            contentDescription = stringResource(R.string.descripcion_logo),
            modifier = Modifier
                .padding(bottom = 36.dp)
                .height(150.dp)
        )
    }
}

@Composable
fun Formulario(
    usuario: String,
    onUsuarioChange: (String) -> Unit,
    contrasena: String,
    onContrasenaChange: (String) -> Unit,
    verContrasena: Boolean,
    onVerContrasenaClick: () -> Unit,
    onAccederClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.titulo_iniciar_sesion),
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )

        OutlinedTextField(
            value = usuario,
            onValueChange = onUsuarioChange,
            label = { Text(stringResource(R.string.etiqueta_usuario)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = contrasena,
            onValueChange = onContrasenaChange,
            label = { Text(stringResource(R.string.etiqueta_contrasena)) },
            singleLine = true,
            visualTransformation = if (verContrasena) VisualTransformation.None
            else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                TextButton(onClick = onVerContrasenaClick) {
                    Text(
                        text = stringResource(
                            if (verContrasena) R.string.ocultar else R.string.mostrar
                        ),
                        color = Guinda
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onAccederClick,
            enabled = usuario.isNotBlank() && contrasena.isNotBlank(),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Guinda),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {
            Text(
                text = stringResource(R.string.boton_acceder),
                fontWeight = FontWeight.ExtraBold
            )
        }

        TextButton(
            onClick = { /* Sin acción: pertenece a una práctica posterior */ },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = stringResource(R.string.olvidaste_contrasena),
                color = Guinda
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaInicioPreview() {
    MaterialTheme {
        PantallaInicio(onAcceder = {})
    }
}