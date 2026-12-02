package com.example.appdoyang.model


import androidx.annotation.StringRes

/**
 * Un alumno y las medallas que ganó en el campeonato actual.
 * El nombre y la cinta son REFERENCIAS a strings.xml (@StringRes), no texto.
 */
data class Alumno(
    val id: Int,
    @StringRes val nombre: Int,
    @StringRes val cinta: Int,
    val oro: Int,
    val plata: Int,
    val bronce: Int
) {
    /** Cantidad de medallas según el id del tipo de medalla (1 = oro, 2 = plata, 3 = bronce). */
    fun cantidad(idMedalla: Int): Int = when (idMedalla) {
        1 -> oro
        2 -> plata
        3 -> bronce
        else -> 0
    }
}
