package model

class Tecnico (nombre: String,
               apellidos: String,
               nif: String,
               salario: Double,
               jornadaLaboral: Boolean,
               sede: Sede?,
               var especialidad: EspecialidadTecnico,
               var isGuardias: Boolean
): Trabajador(
    nombre,
    apellidos,
    nif,
    salario,
    jornadaLaboral,
    sede
)