package model

class Sede (
    var nombre: String,
    val ubicacion: String,
    var capacidadTotal: Int,
    val trabajadores :MutableList<Trabajador> = mutableListOf<Trabajador>()


){
    val capacidadUsada:Int get()=trabajadores.size

    override fun toString(): String {
        val builder = StringBuilder()
        builder.append("Nombre de la sede: $nombre\t\t")
        builder.append("Ciudad: $ubicacion\t\t")
        builder.append("Capacidad: $capacidadTotal trabajadores.\t\t\n")
        builder.append("---Trabajadores---\n")
        if (trabajadores.isEmpty()) {
            builder.append("No hay trabajadores en esta sede actualmente\n")
        } else {
            for (t in trabajadores) {
                builder.append("NIF: ${t.nif} - Nombre: ${t.nombre} ${t.apellidos} - ")
                builder.append("Salario base: ${"%.2f".format(t.salario)}€ - ")
                builder.append("Jornada ${if (t.jornadaLaboral) "completa" else "parcial"} - ")
                when (t) {
                    is Administrativo -> {
                        builder.append("Administrativo - Departamento: ${t.departamento} - Horas extras: ${t.horasExtras}")
                    }
                    is Tecnico -> {
                        builder.append("Técnico - Especialidad: ${t.especialidad} - ")
                        builder.append(if (t.isGuardias) "Hace guardias" else "No Hace guardias")
                    }
                    is Directivo -> {
                        builder.append("Directivo - Área: ${t.supervisionArea} - ")
                        builder.append("Bonus: ${"%.2f".format(t.bonusAnual)}€")
                    }
                }
                builder.append("\n")
            }
            builder.append("--- Total: ${trabajadores.size} trabajadores ---\n")
        }
        return builder.toString()
    }


}

