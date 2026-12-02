package com.example.aplicaciondojang.data

import com.example.aplicaciondojang.R
import com.example.aplicaciondojang.model.Alumno
import com.example.aplicaciondojang.model.Medalla

class Datasource() {
    fun cargaAlumnos(): List<Alumno> {
        return listOf(
            Alumno(R.string.alumno1_nombre, R.string.cinturon_negro, Medalla(3, 1, 0)),
            Alumno(R.string.alumno2_nombre, R.string.cinturon_rojo, Medalla(2, 2, 1)),
            Alumno(R.string.alumno3_nombre, R.string.cinturon_azul, Medalla(1, 3, 2)),
            Alumno(R.string.alumno4_nombre, R.string.cinturon_verde, Medalla(0, 2, 3)),
            Alumno(R.string.alumno5_nombre, R.string.cinturon_amarillo, Medalla(1, 0, 1)),
            Alumno(R.string.alumno6_nombre, R.string.cinturon_blanco, Medalla(0, 0, 1)),
            Alumno(R.string.alumno7_nombre, R.string.cinturon_negro, Medalla(4, 0, 0)),
            Alumno(R.string.alumno8_nombre, R.string.cinturon_rojo, Medalla(1, 1, 1)),
            Alumno(R.string.alumno9_nombre, R.string.cinturon_azul, Medalla(0, 3, 1)),
            Alumno(R.string.alumno10_nombre, R.string.cinturon_verde, Medalla(2, 0, 2)),
            Alumno(R.string.alumno11_nombre, R.string.cinturon_amarillo, Medalla(0, 1, 2)),
            Alumno(R.string.alumno12_nombre, R.string.cinturon_blanco, Medalla(0, 0, 0)),
            Alumno(R.string.alumno13_nombre, R.string.cinturon_negro, Medalla(2, 3, 0)),
            Alumno(R.string.alumno14_nombre, R.string.cinturon_rojo, Medalla(0, 1, 4)),
            Alumno(R.string.alumno15_nombre, R.string.cinturon_azul, Medalla(1, 1, 0)),
            Alumno(R.string.alumno16_nombre, R.string.cinturon_verde, Medalla(3, 0, 1)),
            Alumno(R.string.alumno17_nombre, R.string.cinturon_amarillo, Medalla(0, 2, 0)),
            Alumno(R.string.alumno18_nombre, R.string.cinturon_blanco, Medalla(1, 0, 0)),
            Alumno(R.string.alumno19_nombre, R.string.cinturon_negro, Medalla(1, 2, 2)),
            Alumno(R.string.alumno20_nombre, R.string.cinturon_rojo, Medalla(0, 0, 2))
        )
    }
}
