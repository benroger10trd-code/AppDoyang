package com.example.appdoyang

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appdoyang.data.Datasource
import com.example.appdoyang.data.TipoMedalla
import com.example.appdoyang.model.Alumno

/**
 * Tarjeta de UN alumno: recibe el alumno y los tipos de medalla,
 * y muestra cuántas medallas de cada tipo ganó en el campeonato actual.
 * Medidas basadas en la figura del PDF: 68 dp, 16 dp de margen y 8 dp entre elementos.
 */
@Suppress("ComposableNaming")
@Composable
fun muestraMedallasAlumno(
    alumno: Alumno,
    medallas: List<TipoMedalla>,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            // Lado izquierdo: cuadro de 68 dp con la inicial del alumno
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .width(68.dp)
                    .fillMaxHeight()
                    .background(Guinda)
            ) {
                Text(
                    text = stringResource(alumno.nombre).first().toString(),
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(alumno.nombre),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = stringResource(alumno.cinta),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF5C5456)
                )
                // Una imagen de medalla con su cantidad, por cada tipo
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    medallas.forEach { medalla ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = medalla.imagen),
                                contentDescription = stringResource(medalla.nombre),
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = alumno.cantidad(medalla.id).toString(),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Lista desplazable con todos los alumnos. LazyColumn solo dibuja los que se ven en pantalla. */
@Composable
fun ListaMedallasAlumnos(
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val alumnos = remember { Datasource.cargaAlumnos() }
    val medallas = remember { Datasource.cargarMedallas() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FondoClaro)
    ) {
        CabeceraGuinda(
            titulo = stringResource(R.string.titulo_medallas_alumnos),
            subtitulo = stringResource(Datasource.campeonatoActual())
        ) {
            TextButton(onClick = onVolver) {
                Text(stringResource(R.string.volver), color = Color.White)
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(alumnos, key = { it.id }) { alumno ->
                muestraMedallasAlumno(alumno = alumno, medallas = medallas)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ListaMedallasAlumnosPreview() {
    MaterialTheme { ListaMedallasAlumnos(onVolver = {}) }
}