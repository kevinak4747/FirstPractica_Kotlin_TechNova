import controller.AskData
import controller.Controlador
import model.Sede
import view.Vista

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val view = Vista()  //te creas la vista
    val askData = AskData()
    val controlador = Controlador(view,askData)  //al controlador le pasas la vista creada para recoger las opciones que el usuario ponga en la vista
    controlador.inicializarDatos()
    controlador.start()   //de esta manera llammos al proyecto creado en el controlador
}