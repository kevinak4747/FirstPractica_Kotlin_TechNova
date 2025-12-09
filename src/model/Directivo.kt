package model

class Directivo(nombre: String,
                apellidos: String,
                nif: String,
                salario: Double,
                jornadaLaboral: Boolean,
                sede: Sede?,
                val supervisionArea: String,
                var bonusAnual: Double
): Trabajador(
    nombre,
    apellidos,
    nif,
    salario,
    jornadaLaboral,
    sede
)