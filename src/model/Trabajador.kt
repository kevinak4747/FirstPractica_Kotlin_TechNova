package model

open class Trabajador (
    val nombre: String,
    val apellidos: String,
    val nif: String,
    var salario: Double,
    var jornadaLaboral: Boolean,     //true completa y media será parcial
    var sede: Sede? = null
)