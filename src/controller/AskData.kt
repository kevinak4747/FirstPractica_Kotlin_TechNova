package controller

import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.regex.Pattern

class AskData {
    private val br = BufferedReader(InputStreamReader(System.`in`))

    // ======= STRING =======
    fun askString(msg: String): String {
        print(msg)
        var answer = br.readLine() ?: ""
        while (answer.isBlank()) {
            println("\nNo puedes dejar la respuesta en blanco\n")
            print(msg)
            answer = br.readLine() ?: ""
        }
        return answer
    }

    fun askString(msg: String, size: Int): String {
        var answer: String
        do {
            answer = askString(msg)
            if (answer.length != size)
                println("La longitud del texto debe ser de $size caracteres.")
        } while (answer.length != size)
        return answer
    }

    // ======= INT =======
    fun askInt(msg: String): Int {
        while (true) {
            try {
                print(msg)
                return br.readLine().toInt()
            } catch (e: NumberFormatException) {
                println("Tienes que poner un número entero.")
            } catch (e: Exception) {
                println("Se ha producido un error inesperado.")
            }
        }
    }

    fun askInt(msg: String, errorMsg: String, min: Int): Int {
        var n = askInt(msg)
        while (n < min) {
            println(errorMsg)
            n = askInt(msg)
        }
        return n
    }

    fun askInt(msg: String, errorMsg: String, min: Int, max: Int): Int {
        var n = askInt(msg)
        while (n < min || n > max) {
            println(errorMsg)
            n = askInt(msg)
        }
        return n
    }

    // ======= DOUBLE =======
    fun askDouble(msg: String): Double {
        while (true) {
            try {
                print(msg)
                return br.readLine().toDouble()
            } catch (e: NumberFormatException) {
                println("Tienes que poner un número decimal válido.")
            } catch (e: Exception) {
                println("Se ha producido un error inesperado.")
            }
        }
    }

    fun askDouble(msg: String, errorMsg: String, min: Double): Double {
        var n = askDouble(msg)
        while (n < min) {
            println(errorMsg)
            n = askDouble(msg)
        }
        return n
    }

    fun askDouble(msg: String, errorMsg: String, min: Double, max: Double): Double {
        var n = askDouble(msg)
        while (n < min || n > max) {
            println(errorMsg)
            n = askDouble(msg)
        }
        return n
    }

    // ======= BOOLEAN =======
    fun askBoolean(msg: String, errorMsg: String, stringTrue: String, stringFalse: String): Boolean {
        while (true) {
            val answer = askString(msg)
            if (answer.equals(stringTrue, ignoreCase = true)) return true
            if (answer.equals(stringFalse, ignoreCase = true)) return false
            println(errorMsg)

        }
    }

    // ======= NIF =======
    fun askNif(msg: String): String {
        var answer: String
        var ok: Boolean
        do {
            answer = askString(msg).uppercase()
            ok = validateNif(answer)
            if (!ok) println("Tienes que introducir un NIF correcto.")
        } while (!ok)
        return answer
    }

    private fun validateNif(nif: String): Boolean {
        val regexp = Pattern.compile("[0-9]{8}[A-Z]")
        val control = "TRWAGMYFPDXBNJZSQVHLCKE"
        val invalidos = arrayOf("00000000T", "00000001R", "99999999R")

        if (invalidos.contains(nif)) return false
        if (!regexp.matcher(nif).matches()) return false

        val num = nif.substring(0, 8).toIntOrNull() ?: return false
        val letraEsperada = control[num % 23]
        return nif[8] == letraEsperada
    }

    fun askTipoTrabajador(msg: String ): String {
        while (true) {
            val answer = askString(msg).trim().uppercase()

            if (answer == "A" || answer == "T" || answer == "D") {
                return answer
            } else {
                println("Error: Debes introducir A, T o D.")
            }
        }
    }

    fun askTipoDepartamento(msg: String  ): String {
        while (true) {
            val answer = askString(msg).trim().uppercase()

            if (answer == "C" || answer == "R" || answer == "S") {
                return answer
            } else {
                println("Error: Debes introducir C, R o S.")
            }
        }
    }

    fun askTipoEspecialidadTecnica(msg: String  ): String {
        while (true) {
            val answer = askString(msg).trim().uppercase()

            if (answer == "D" || answer == "M" || answer == "T") {
                return answer
            } else {
                println("Error: Debes introducir D, M o T.")
            }
        }
    }

    fun askHorasExtras(msg: String  ): String {
        while (true) {
            val answer = askString(msg).trim().uppercase()

            if (answer == "A" || answer == "R" ) {
                return answer
            } else {
                println("Error: Debes introducir  A o R.")
            }
        }
    }

    fun askModificarAtributosSede(msg: String  ): String {
        while (true) {
            val answer = askString(msg).trim().uppercase()

            if (answer == "N" || answer == "C" ) {
                return answer
            } else {
                println("Error: Debes introducir  N o C.")
            }
        }
    }




}