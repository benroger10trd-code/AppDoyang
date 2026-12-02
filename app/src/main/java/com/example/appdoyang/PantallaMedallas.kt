package com.example.appdoyang

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appdoyang.data.Actividad
import com.example.appdoyang.data.Datasource
import com.example.appdoyang.data.TipoMedalla

/* =========================================================================
   MisMedallasLayout: CON variables de estado.
   Aquí viven los estados que se "elevan" desde RegistrarMedalla.
   ========================================================================= */
@Composable
fun MisMedallasLayout(usuario: String, modifier: Modifier = Modifier) {
    val actividades = remember { Datasource.cargarActividades() }
    val medallas = remember { Datasource.cargarMedallas() }

    // Variables de estado observables (se redibuja la pantalla cuando cambian)
    var conteo by remember { mutableStateOf(mapOf(1 to 2, 2 to 1, 3 to 3)) } // id medalla -> cantidad
    var registrando by remember { mutableStateOf(false) }
    var viendoLista by remember { mutableStateOf(false) } // práctica 3.1
    var actividadSeleccionada by remember { mutableStateOf(actividades[1].id) } // Combate
    var medallaSeleccionada by remember { mutableStateOf(medallas[0].id) }      // Oro
    var ultimoRegistro by remember {
        mutableStateOf<Pair<Actividad, TipoMedalla>?>(Pair(actividades[1], medallas[0]))
    }

    // El botón "atrás" del teléfono cierra el formulario en lugar de salir de la app
    BackHandler(enabled = registrando || viendoLista) {
        registrando = false
        viendoLista = false
    }

    if (viendoLista) {
        ListaMedallasAlumnos(onVolver = { viendoLista = false }, modifier = modifier)
    } else if (registrando) {
        RegistrarMedalla(
            campeonato = Datasource.campeonatoActual(),
            actividades = actividades,
            medallas = medallas,
            actividadSeleccionada = actividadSeleccionada,
            onActividadChange = { actividadSeleccionada = it },
            medallaSeleccionada = medallaSeleccionada,
            onMedallaChange = { medallaSeleccionada = it },
            onGuardar = {
                val actividad = actividades.first { it.id == actividadSeleccionada }
                val medalla = medallas.first { it.id == medallaSeleccionada }
                conteo = conteo + (medalla.id to ((conteo[medalla.id] ?: 0) + 1))
                ultimoRegistro = Pair(actividad, medalla)
                registrando = false
            },
            onVolver = { registrando = false },
            modifier = modifier
        )
    } else {
        ResumenMedallas(
            usuario = usuario,
            medallas = medallas,
            conteo = conteo,
            ultimoRegistro = ultimoRegistro,
            onRegistrarClick = { registrando = true },
            onHistorialClick = { viendoLista = true },
            modifier = modifier
        )
    }
}

/* =========================================================================
   RegistrarMedalla: SIN variables de estado (stateless).
   Recibe los valores y los eventos por parámetros; no guarda nada.
   ========================================================================= */
@Composable
fun RegistrarMedalla(
    campeonato: Int,
    actividades: List<Actividad>,
    medallas: List<TipoMedalla>,
    actividadSeleccionada: Int,
    onActividadChange: (Int) -> Unit,
    medallaSeleccionada: Int,
    onMedallaChange: (Int) -> Unit,
    onGuardar: () -> Unit,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(14.dp)

    Column(modifier = modifier
        .fillMaxSize()
        .background(FondoClaro)) {

        CabeceraGuinda(
            titulo = stringResource(R.string.titulo_registrar_medalla),
            subtitulo = stringResource(R.string.subtitulo_nuevo_resultado)
        ) {
            TextButton(onClick = onVolver) {
                Text(stringResource(R.string.volver), color = Color.White)
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Etiqueta(stringResource(R.string.etiqueta_campeonato))
            Text(
                text = stringResource(campeonato),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(forma)
                    .background(Color.White)
                    .border(1.dp, BordeClaro, forma)
                    .padding(16.dp)
            )

            Spacer(Modifier.height(6.dp))
            Etiqueta(stringResource(R.string.etiqueta_actividad))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                actividades.forEach { actividad ->
                    val seleccionada = actividad.id == actividadSeleccionada
                    if (seleccionada) {
                        Button(
                            onClick = { onActividadChange(actividad.id) },
                            shape = forma,
                            colors = ButtonDefaults.buttonColors(containerColor = Guinda),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) { Text(stringResource(actividad.nombre), fontWeight = FontWeight.ExtraBold) }
                    } else {
                        OutlinedButton(
                            onClick = { onActividadChange(actividad.id) },
                            shape = forma,
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) { Text(stringResource(actividad.nombre), color = Color(0xFF1E1A1B)) }
                    }
                }
            }

            Spacer(Modifier.height(6.dp))
            Etiqueta(stringResource(R.string.etiqueta_medalla))
            medallas.forEach { medalla ->
                val seleccionada = medalla.id == medallaSeleccionada
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(forma)
                        .background(if (seleccionada) medalla.colorFondo else Color.White)
                        .border(
                            if (seleccionada) 2.dp else 1.dp,
                            if (seleccionada) Guinda else BordeClaro,
                            forma
                        )
                        .clickable { onMedallaChange(medalla.id) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Image(
                        painter = painterResource(id = medalla.imagen),
                        contentDescription = null, // el nombre ya aparece como texto al lado
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(Modifier.width(14.dp))
                    Text(
                        text = stringResource(medalla.nombre),
                        fontWeight = if (seleccionada) FontWeight.ExtraBold else FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    RadioButton(
                        selected = seleccionada,
                        onClick = null,
                        colors = RadioButtonDefaults.colors(selectedColor = Guinda)
                    )
                }
            }
        }

        Button(
            onClick = onGuardar,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Guinda),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .height(56.dp)
        ) {
            Text(stringResource(R.string.boton_guardar_medalla), fontWeight = FontWeight.ExtraBold)
        }
    }
}

/* ============================ Piezas internas ============================ */

@Composable
private fun ResumenMedallas(
    usuario: String,
    medallas: List<TipoMedalla>,
    conteo: Map<Int, Int>,
    ultimoRegistro: Pair<Actividad, TipoMedalla>?,
    onRegistrarClick: () -> Unit,
    onHistorialClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier
        .fillMaxSize()
        .background(FondoClaro)) {

        CabeceraGuinda(
            titulo = stringResource(R.string.saludo_usuario, usuario),
            subtitulo = stringResource(R.string.dojang_unidad)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = stringResource(R.string.titulo_mis_medallas),
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                medallas.forEach { medalla ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = medalla.imagen),
                            contentDescription = stringResource(medalla.nombre),
                            modifier = Modifier.size(72.dp)
                        )
                        Text(
                            text = (conteo[medalla.id] ?: 0).toString(),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(text = stringResource(medalla.nombre), fontSize = 12.sp)
                    }
                }
            }

            ultimoRegistro?.let { (actividad, medalla) ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White)
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.ultimo_registro),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF5C5456)
                    )
                    Text(
                        text = stringResource(Datasource.campeonatoActual()),
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = stringResource(
                            R.string.registro_formato,
                            stringResource(actividad.nombre),
                            stringResource(medalla.nombre)
                        ),
                        color = Guinda,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onRegistrarClick,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Guinda),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(stringResource(R.string.boton_registrar_medalla), fontWeight = FontWeight.ExtraBold)
            }
            OutlinedButton(
                onClick = onHistorialClick,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = stringResource(R.string.boton_ver_historial),
                    color = Guinda,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
fun CabeceraGuinda(
    titulo: String,
    subtitulo: String,
    modifier: Modifier = Modifier,
    contenidoSuperior: @Composable () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(Guinda)
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        contenidoSuperior()
        Text(titulo, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitulo, color = Color.White.copy(alpha = 0.9f), fontSize = 13.sp)
    }
}

@Composable
private fun Etiqueta(texto: String) {
    Text(texto, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF4A4344))
}

private val BordeClaro = Color(0xFFD9D3D0)

/* ================================ Vistas previas ========================= */

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MisMedallasPreview() {
    MaterialTheme { MisMedallasLayout(usuario = "Daniela") }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegistrarMedallaPreview() {
    // Al ser sin estado, se puede mostrar con valores fijos
    MaterialTheme {
        RegistrarMedalla(
            campeonato = Datasource.campeonatoActual(),
            actividades = Datasource.cargarActividades(),
            medallas = Datasource.cargarMedallas(),
            actividadSeleccionada = 2,
            onActividadChange = {},
            medallaSeleccionada = 1,
            onMedallaChange = {},
            onGuardar = {},
            onVolver = {}
        )
    }
}