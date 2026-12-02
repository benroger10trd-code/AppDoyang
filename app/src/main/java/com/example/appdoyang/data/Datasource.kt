package com.example.appdoyang.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.appdoyang.R // <-- tu package + ".R"
import com.example.appdoyang.model.Alumno // <-- tu package + ".model"

/**
 * Las clases de datos NO guardan el texto, guardan una REFERENCIA al recurso
 * de strings.xml (@StringRes). El texto se obtiene en la pantalla con stringResource().
 */
data class Actividad(
    val id: Int,
    @StringRes val nombre: Int
)

data class TipoMedalla(
    val id: Int,
    @StringRes val nombre: Int,
    @DrawableRes val imagen: Int,
    val colorFondo: Color
)

/** Origen de los datos de la app: las pantallas piden aquí las listas, no las escriben ellas. */
object Datasource {

    fun cargarActividades(): List<Actividad> = listOf(
        Actividad(1, R.string.actividad_formas),
        Actividad(2, R.string.actividad_combate),
        Actividad(3, R.string.actividad_bongsoul)
    )

    fun cargarMedallas(): List<TipoMedalla> = listOf(
        TipoMedalla(1, R.string.medalla_oro, R.drawable.medalla_oro, Color(0xFFFBF3DC)),
        TipoMedalla(2, R.string.medalla_plata, R.drawable.medalla_plata, Color(0xFFECEDEF)),
        TipoMedalla(3, R.string.medalla_bronce, R.drawable.medalla_bronce, Color(0xFFF6E4D6))
    )

    /** Campeonato vigente (más adelante saldrá de la base de datos). */
    @StringRes
    fun campeonatoActual(): Int = R.string.campeonato_actual

    /** Lista de alumnos con las medallas que ganaron en el campeonato actual. */
    fun cargaAlumnos(): List<Alumno> = listOf(
        Alumno(1, R.string.alumno1_nombre, R.string.cinta_azul, 2, 1, 0),
        Alumno(2, R.string.alumno2_nombre, R.string.cinta_verde, 1, 1, 1),
        Alumno(3, R.string.alumno3_nombre, R.string.cinta_roja, 1, 1, 1),
        Alumno(4, R.string.alumno4_nombre, R.string.cinta_negra, 1, 0, 1),
        Alumno(5, R.string.alumno5_nombre, R.string.cinta_azul, 0, 2, 1),
        Alumno(6, R.string.alumno6_nombre, R.string.cinta_amarilla, 0, 0, 1),
        Alumno(7, R.string.alumno7_nombre, R.string.cinta_verde, 1, 0, 0),
        Alumno(8, R.string.alumno8_nombre, R.string.cinta_roja, 0, 1, 2),
        Alumno(9, R.string.alumno9_nombre, R.string.cinta_negra, 3, 0, 0),
        Alumno(10, R.string.alumno10_nombre, R.string.cinta_blanca, 0, 0, 0),
        Alumno(11, R.string.alumno11_nombre, R.string.cinta_azul, 1, 1, 0),
        Alumno(12, R.string.alumno12_nombre, R.string.cinta_verde, 0, 1, 1),
        Alumno(13, R.string.alumno13_nombre, R.string.cinta_roja, 2, 0, 1),
        Alumno(14, R.string.alumno14_nombre, R.string.cinta_amarilla, 0, 1, 0),
        Alumno(15, R.string.alumno15_nombre, R.string.cinta_azul, 1, 2, 0),
        Alumno(16, R.string.alumno16_nombre, R.string.cinta_negra, 0, 1, 2),
        Alumno(17, R.string.alumno17_nombre, R.string.cinta_verde, 1, 0, 1),
        Alumno(18, R.string.alumno18_nombre, R.string.cinta_blanca, 0, 0, 0),
        Alumno(19, R.string.alumno19_nombre, R.string.cinta_roja, 1, 1, 1),
        Alumno(20, R.string.alumno20_nombre, R.string.cinta_negra, 2, 1, 0)
    )
}