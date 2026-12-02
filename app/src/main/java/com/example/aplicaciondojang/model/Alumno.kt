package com.example.aplicaciondojang.model

import androidx.annotation.StringRes

/** Medallas ganadas por un alumno en el campeonato actual. */
data class Medalla(
    val oro: Int = 0,
    val plata: Int = 0,
    val bronce: Int = 0
) {
    val total: Int get() = oro + plata + bronce
}

/** Un alumno del dojang. Nombre y cinturón son recursos de String. */
data class Alumno(
    @StringRes val nombre: Int,
    @StringRes val cinturon: Int,
    val medallas: Medalla
)
