package excepciones

class Excepciones(private val codigo: Int) : Exception() {

    override val message: String
        get() = when (codigo) {
            1 -> "ERROR: La lista de Sedes está vacía. \n"
            2 -> "ERROR: No existe ninguna sede con este nombre. \n "
            3 -> "ERROR: No hay espacio disponible en esta sede.\n "
            4 -> "ERROR: No pueden existir dos trabajadores con el mismo nif. \n "
            5 -> "ERROR: No pueden existir dos sedes con el mismo nombre. \n "
            6 -> "ERROR: La lista de trabajadores está vacía. \n"
            7 -> "ERROR: No hay ningún trabajador con ese nif. \n"
            8 -> "ERROR: Debes introducir A, T o D. \n"
            9 -> "ERROR: Debes introducir D, M o T. \n"
            else -> "ERROR desconocido."
        }
}
