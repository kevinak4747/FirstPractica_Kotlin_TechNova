package view

import model.Trabajador
import javax.swing.text.html.HTML.Attribute.N

class Vista {

    fun mostrarMenu(){
        println("Bienvenido a nuestra app, elija una letra")
        println("A: Alta de trabajador")
        println("M: Modificar trabajador")
        println("D: Despachar trabajador")
        println("P: Pagar trabajador")
        println("N: Nueva sede")
        println("R: Reformas de la sede")
        println("V: Ver sede")
        println("S: Salir")
        println("Elija una opción: ")
    }

    fun eligeOpcion(): String?{
        return readlnOrNull()   //o recoge el valor de la linea o devuelve un null (readlnOrNull) esto es un metodo interno de java
    }

    fun showMessage(message: String){
        println(message)
    }



}