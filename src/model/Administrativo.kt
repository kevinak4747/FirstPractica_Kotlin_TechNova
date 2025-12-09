package model

class Administrativo(
    nombre: String,
    apellidos: String,
    nif: String,
    salario: Double,
    jornadaLaboral: Boolean,
    sede: Sede?,
    var departamento: TiposDepartamentos,
    var horasExtras: Int = 0
): Trabajador(
    nombre,
    apellidos,
    nif,
    salario,
    jornadaLaboral,
    sede
)