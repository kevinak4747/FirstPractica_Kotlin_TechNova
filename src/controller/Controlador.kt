package controller

import model.*
import view.Vista

class Controlador(private val view: Vista, val askData: AskData) {
    val sedes = mutableListOf<Sede>()
    val trabajadores= mutableListOf<Trabajador>()
    fun start(){
        var encendido = true
        while(encendido) {
            view.mostrarMenu()   //aquí recoger el listado de opciones del menú
            when(view.eligeOpcion()?.uppercase()){   //depende de lo que eliga pues haremos una cosa u otra ( hecho con un while) , puede ser null porque puede que el usuario no haya puesto nada por el ?
                "A"->addTrabajador()
                "M"->modifyTrabajador()
                "D"->deletetrabajador()
                "P"->payTrabajador()
                "N"->addSede()
                "R"->modifySede()
                "V"->seeSede()
                "S"->encendido = false
                else-> view.showMessage("Elija una opción correcta\n")
            }
        }
        view.showMessage("Gracias por utilizar nuestra app, hasta la próxima")
    }

    fun mostrarNombresSedes(){
        println()
        println("Nombres de las sedes")
        for (s in sedes){
            print(s.nombre + (" | "))
        }
        println()
        println()
    }

    fun seeSede(){
        if (sedes.isEmpty()){
            throw excepciones.Excepciones(1)
        }
        mostrarNombresSedes()
        val nombreSedeMirar = askData.askString("Dime el nombre de la sede de la cual quiere ver sus trabajadores: ")
        val sedeObjeto = ObjectSede(nombreSedeMirar)
        println(sedeObjeto.toString())
    }

    fun modifySede(){
        if (sedes.isEmpty()){
            throw excepciones.Excepciones(1)
        }
        mostrarNombresSedes()
        val nombreSedeModificar = askData.askString("Dime el nombre de la sede que quiere modificar: ")
        var sedeObjeto = ObjectSede(nombreSedeModificar)
        var salir = true
        while (salir){
            var opcionSedeModificar = askData.askString("Dime que quieres modificar de la sede 1-(NOMBRE DE SEDE) , 2-(CAPACIDAD DE LA SEDE) o 0-(SALIR) : ")
            when (opcionSedeModificar){
                "1" -> {
                    var nuevoNombreSede = askData.askString("Dime el nuevo nombre de esta sede: ")
                    if (sedeObjeto.nombre.equals(nuevoNombreSede , ignoreCase = true)){
                        println("ERROR: El nombre de la sede es el mismo pruebe otro \n")
                    }

                    else {
                        var nombreSedeEnUso = false
                        for (s in sedes) {
                            if (s.nombre.equals(nuevoNombreSede, ignoreCase = true) && s != sedeObjeto) {
                                nombreSedeEnUso = true
                            }
                        }

                        if (nombreSedeEnUso) {
                            println("ERROR: Ya existe otra sede con ese nombre, introduzca un nuevo nombre diferente.\n")
                        }

                        else {
                            sedeObjeto.nombre = nuevoNombreSede
                            println("El nombre de la sede ha sido actualizado correctamente.\n")
                        }
                    }
                }

                "2"-> {
                    var nuevaCapacidadSede = askData.askInt("Dime la nueva capacidad para la sede: ", "Error: La capacidad tiene que ser superior a 0", 1)
                    if(sedeObjeto.trabajadores.size > nuevaCapacidadSede){
                        println("La nueva capacidad de la sede es menor que la cantidad de trabajadores que contiene, por lo que esto no es válido . \n")

                    }
                    else if(sedeObjeto.capacidadTotal == nuevaCapacidadSede){
                        println("La capacidad de la sede que quiere actualizar es la misma, pruebe una capacidad nueva \n")
                    }
                    else{
                        sedeObjeto.capacidadTotal = nuevaCapacidadSede
                        println("Capacidad total de la sede actualizada correctamente \n")
                    }
                }
                "0"->{
                    println("Adios hasta la próxima!")
                    salir = false
                }
                else->{
                    println("La opción que has introducido no es válida vuélvelo a intentar, seleccione un número")
                }
            }
        }


    }


    fun deletetrabajador(){
        if(trabajadores.isEmpty()){
            throw excepciones.Excepciones(6)
        }
        val nif=askData.askNif("Dime el nif del trabajador que quieres eliminar: ")
        val trabajadorObjeto = returnObjectTrabajador(nif)
        trabajadores.remove(trabajadorObjeto)
        for (sede in sedes){
            if (trabajadorObjeto.sede == sede){
                sede.trabajadores.remove(trabajadorObjeto)
            }
        }
        println("Trabajador despachado correctamente de la sede \n")


    }

    fun payTrabajador(){
        if(trabajadores.isEmpty()){
            throw excepciones.Excepciones(6)
        }
        val nif=askData.askNif("Dime el nif del trabajador al que quieres pagar: ")
        val trabajadorObjeto = returnObjectTrabajador(nif)
        var totalCobro : Double = 0.0
        if (trabajadorObjeto.jornadaLaboral){
            totalCobro = trabajadorObjeto.salario

        }

        else{
            totalCobro = trabajadorObjeto.salario/2

        }

        if(trabajadorObjeto is Administrativo){
            totalCobro += trabajadorObjeto.horasExtras * 35
            trabajadorObjeto.horasExtras = 0
            println("Administrativo pagado adecuadamente con una cantidad de " + totalCobro + " € \n")
        }

        else if(trabajadorObjeto is Tecnico){
            if (trabajadorObjeto.isGuardias){
                totalCobro += 600
            }
            println("Técnico pagado adecuadamente con una cantidad de " + totalCobro + " € \n")
        }

        else if (trabajadorObjeto is Directivo){
            totalCobro += trabajadorObjeto.bonusAnual/12
            println("Directivo pagado adecuadamente con una cantidad de " + totalCobro + " € \n")
        }


    }

    fun modifyTrabajador(){
        if(trabajadores.isEmpty()){
            throw excepciones.Excepciones(6)
        }
        val nif=askData.askNif("Dime el nif del trabajador que quieres modificar: ")
        val trabajadorObjeto = returnObjectTrabajador(nif)
        if(trabajadorObjeto is Administrativo){
            println("Has introducido los datos de un administrativo")
            mostrarDatosAdministrtivo(trabajadorObjeto)
            var salir=true
            while (salir){
                var opcion= askData.askString("Qué datos quieres modificar? : ")
                when(opcion){
                    "1" -> {
                        var newSalario = askData.askDouble("Dime el salario para el nuevo trabajador: ","Error: Salario no puede ser mayor que 3000€ ni menor que 1200€",1200.00,3000.00)
                        if (newSalario == trabajadorObjeto.salario){
                            println("Tienes que colocar un salario que no sea igual que el actual")
                        }
                        else{
                            trabajadorObjeto.salario = newSalario
                            println("Salario actualizado")
                        }
                    }

                    "2" -> {
                        mostrarNombresSedes()
                        var newSedeString = askData.askString("Dime el nombre de la sede a la cual quiere cambiar: ")
                        var newSedeObject = ObjectSede((newSedeString))
                        if (trabajadorObjeto.sede == newSedeObject){
                            println("Tienes que colocar una sede que no sea igual a la actual")
                        }
                        else {
                            if (newSedeObject.capacidadUsada == newSedeObject.capacidadTotal ){
                                println("No se puede añadir a esta sede ya que no tiene capacidad")
                            }
                            else{
                                var antiguaSede = trabajadorObjeto.sede
                                if (antiguaSede != null){
                                    antiguaSede.trabajadores.remove(trabajadorObjeto)
                                }
                                newSedeObject.trabajadores.add(trabajadorObjeto)
                                trabajadorObjeto.sede = newSedeObject
                                println("Sede actualizada correctamente")
                            }

                        }
                    }
                    "3" -> {
                        var newDepartamento = askData.askTipoDepartamento("Dime el nuevo departamento 'C'(CONTABILIDAD) , 'R'(RRHH) , 'S'(SECRETARIA) : ")
                        val newDepartamentoEnum= when(newDepartamento.uppercase()){
                            "C"->{TiposDepartamentos.contabilidad}
                            "R"->{TiposDepartamentos.RRHH}
                            "S"->{TiposDepartamentos.secretaria}
                            else-> null
                        }
                        if(newDepartamentoEnum==null){
                            println("No has introducido un departamento correcto")
                        }
                        else if(trabajadorObjeto.departamento ==newDepartamentoEnum){
                            println("No puedes volver a poner otra vez el mismo departamento")
                        }else {
                            trabajadorObjeto.departamento= newDepartamentoEnum
                            println("Departamento modificado correctamente")
                        }


                    }
                    "4" -> {
                        var horasExtrasPregunta = askData.askHorasExtras("Selecciona 'A'(Añadir horas extras) o 'R'(Resetar las horas a 0) : ")
                        if (horasExtrasPregunta == "R"){
                            trabajadorObjeto.horasExtras = 0
                            println("Horas extras reiniciadas a 0")
                        }
                        else{
                            var addHorasExtras = askData.askInt("Dime la cantidad de horas que quieres añadir: ","Tienes que poner un mínimo de 1 hora extra",1)
                            trabajadorObjeto.horasExtras += addHorasExtras
                            println("Horas extras actualizadas")

                        }
                    }
                    "5" -> {
                        var nuevaJornadaBoolean = askData.askBoolean("Dime el nuevo tipo de jornada 'C'(COMPLETA) o 'P'(PARCIAL) : " , "Tiene que ser C o P ", "C","P")
                        if(nuevaJornadaBoolean == true && trabajadorObjeto.jornadaLaboral|| nuevaJornadaBoolean==false && !trabajadorObjeto.jornadaLaboral){
                            println("La jornada ya es la misma ")
                        }
                        else {
                            trabajadorObjeto.jornadaLaboral = nuevaJornadaBoolean
                            println("Jornada laboral modificada adecuadamente")
                        }
                    }
                    "0" -> {
                        salir = false
                    }


                    else -> {
                        println("La opción que has introducido no es válida vuélvelo a intentar, seleccione un número correcto")
                    }

                }
            }





        }

        else if (trabajadorObjeto is Tecnico){
            println("Has introducido los datos de un Tecnico")
            mostrarDatosTecnico(trabajadorObjeto)
            var salir=true
            while (salir){
                var opcion= askData.askString("Qué datos quieres modificar? : ")
                when(opcion){
                    "1" -> {
                        var newSalario = askData.askDouble("Dime el salario para el nuevo trabajador: ","Error: Salario no puede ser mayor que 3000€ ni menor que 1200€",1200.00,3000.00)
                        if (newSalario == trabajadorObjeto.salario){
                            println("Tienes que colocar un salario que no sea igual que el actual")
                        }
                        else{
                            trabajadorObjeto.salario = newSalario
                            println("Salario actualizado")
                        }
                    }

                    "2" -> {
                        mostrarNombresSedes()
                        var newSedeString = askData.askString("Dime el nombre de la sede a la cual quiere cambiar: ")
                        var newSedeObject = ObjectSede((newSedeString))
                        if (trabajadorObjeto.sede == newSedeObject){
                            println("Tienes que colocar una sede que no sea igual a la actual")
                        }
                        else {
                            if (newSedeObject.capacidadUsada == newSedeObject.capacidadTotal ){
                                println("No se puede añadir a esta sede ya que no tiene capacidad")
                            }
                            else{
                                var antiguaSede = trabajadorObjeto.sede
                                if (antiguaSede != null){
                                    antiguaSede.trabajadores.remove(trabajadorObjeto)
                                }
                                newSedeObject.trabajadores.add(trabajadorObjeto)
                                trabajadorObjeto.sede = newSedeObject
                                println("Sede actualizada correctamente")
                            }

                        }
                    }
                    "3" -> {
                        var newEspecialidadTecnica = askData.askTipoEspecialidadTecnica("Dime el nuevo tipo de especialidad técnica 'D'(DESARROLLO) , 'M'(MANTENIMIENTO) , 'T'(TEST) : ")
                        val newEspecialidadTecnicaEnum= when(newEspecialidadTecnica.uppercase()){
                            "D"->{EspecialidadTecnico.desarrollo}
                            "M"->{EspecialidadTecnico.mantenimiento}
                            "T"->{EspecialidadTecnico.test}
                            else-> null
                        }
                        if(newEspecialidadTecnicaEnum==null){
                            println("No has introducido una especialidad correcta")
                        }
                        else if(trabajadorObjeto.especialidad == newEspecialidadTecnicaEnum){
                            println("No puedes volver a poner otra vez la misma especialidad")
                        }else {
                            trabajadorObjeto.especialidad = newEspecialidadTecnicaEnum
                            println("Especialidad modificada correctamente")
                        }

                    }
                    "4" -> {
                        var tieneGuardiasBoolean = askData.askBoolean("Indica para modificar con un 'S' si puede hacer guardias y con un 'N' si no puede: ", "Tienes que seleccionar S o N", "S", "N")
                        if(tieneGuardiasBoolean == true && trabajadorObjeto.isGuardias|| tieneGuardiasBoolean==false && !trabajadorObjeto.isGuardias){
                            println("El estado de la guardia ya es la misma ")
                        }
                        else {
                            trabajadorObjeto.isGuardias=tieneGuardiasBoolean
                            println("Guardia actualizada correctamente")
                        }
                    }
                    "5" -> {
                        var nuevaJornadaBoolean = askData.askBoolean("Dime el nuevo tipo de jornada 'C'(COMPLETA) o 'P'(PARCIAL) : " , "Tiene que ser C o P ", "C","P")
                        if(nuevaJornadaBoolean == true && trabajadorObjeto.jornadaLaboral|| nuevaJornadaBoolean==false && !trabajadorObjeto.jornadaLaboral){
                            println("La jornada ya es la misma ")
                        }
                        else {
                            trabajadorObjeto.jornadaLaboral = nuevaJornadaBoolean
                            println("Jornada laboral modificada adecuadamente")
                        }
                    }
                    "0" -> {
                        salir = false
                    }


                    else -> {
                        println("La opción que has introducido no es válida vuélvelo a intentar, seleccione un número correcto")
                    }

                }
            }



        }

        else if(trabajadorObjeto is Directivo) {
            println("Has introducido a un Directivo")
            mostrarDatosDirectivo(trabajadorObjeto)
            var salir=true
            while (salir){
                var opcion= askData.askString("Qué datos quieres modificar? : ")
                when(opcion){
                    "1" -> {
                        var newSalario = askData.askDouble("Dime el salario para el nuevo trabajador: ","Error: Salario no puede ser mayor que 3000€ ni menor que 1200€",1200.00,3000.00)
                        if (newSalario == trabajadorObjeto.salario){
                            println("Tienes que colocar un salario que no sea igual que el actual")
                        }
                        else{
                            trabajadorObjeto.salario = newSalario
                            println("Salario actualizado")
                        }
                    }

                    "2" -> {
                        mostrarNombresSedes()
                        var newSedeString = askData.askString("Dime el nombre de la sede a la cual quiere cambiar: ")
                        var newSedeObject = ObjectSede((newSedeString))
                        if (trabajadorObjeto.sede == newSedeObject){
                            println("Tienes que colocar una sede que no sea igual a la actual")
                        }
                        else {
                            if (newSedeObject.capacidadUsada == newSedeObject.capacidadTotal ){
                                println("No se puede añadir a esta sede ya que no tiene capacidad")
                            }
                            else{
                                var antiguaSede = trabajadorObjeto.sede
                                if (antiguaSede != null){
                                    antiguaSede.trabajadores.remove(trabajadorObjeto)
                                }
                                newSedeObject.trabajadores.add(trabajadorObjeto)
                                trabajadorObjeto.sede = newSedeObject
                                println("Sede actualizada correctamente")
                            }

                        }
                    }
                    "3" -> {
                       var newAreaDirigir = askData.askString("Dime la nueva área de dirección: ")
                        if (trabajadorObjeto.supervisionArea.equals(newAreaDirigir , ignoreCase = true)){
                            println("El área ya es la misma ")
                        }
                        else {
                            trabajadorObjeto.supervisionArea == newAreaDirigir
                            println("El área de supervisión ha sido actualizada correctamente")
                        }

                    }
                    "4" -> {
                        val newBonusDirectivo = askData.askDouble("Introduce el bonus del directivo: ", "ERROR: El bonus no puede ser igual o inferior a 0 ni superior a 10000", 1.0, 10000.0)
                        if (trabajadorObjeto.bonusAnual == newBonusDirectivo){
                            println("El bonus ya es el mismo por lo que no se puede actualizar")
                        }
                        else{
                            if (trabajadorObjeto.bonusAnual == newBonusDirectivo){
                                println("El bonus del trabajador es el mismo, pruebe otra cantidad")
                            }
                            else{
                                trabajadorObjeto.bonusAnual = newBonusDirectivo
                                println("El bonus del trabajador ha sido actualizado")
                            }

                        }
                    }
                    "5" -> {
                        var nuevaJornadaBoolean = askData.askBoolean("Dime el nuevo tipo de jornada 'C'(COMPLETA) o 'P'(PARCIAL) : " , "Tiene que ser C o P ", "C","P")
                        if(nuevaJornadaBoolean == true && trabajadorObjeto.jornadaLaboral|| nuevaJornadaBoolean==false && !trabajadorObjeto.jornadaLaboral){
                            println("La jornada ya es la misma ")
                        }
                        else {
                            trabajadorObjeto.jornadaLaboral = nuevaJornadaBoolean
                            println("Jornada laboral modificada adecuadamente")
                        }
                    }
                    "0" -> {
                        salir = false
                    }


                    else -> {
                        println("La opción que has introducido no es válida vuélvelo a intentar, seleccione un número correcto")
                    }

                }
            }



        }
    }

    fun mostrarDatosAdministrtivo(admin :Administrativo){ println("\n--- Datos del Administrativo ---")
        println("1-Salario: ${admin.salario}")
        println("2-Sede: ${admin.sede?.nombre}")
        println("3-Departamento: ${admin.departamento}")
        println("4-Horas extras: ${admin.horasExtras}")
        println("5-Jornada laboral: ${if (admin.jornadaLaboral) "Completa" else "Parcial"}")
        println("0-Salir")

    }
    fun mostrarDatosTecnico(tecnico: Tecnico){ println("\n--- Datos del Tecnico ---")
        println("1-Salario: ${tecnico.salario}")
        println("2-Sede: ${tecnico.sede?.nombre}")
        println("3-Especialidad: ${tecnico.especialidad}")
        println("4-Guardias:${if (tecnico.isGuardias) "Tiene Guardias" else "No tienes Guardias"}")
        println("5-Jornada laboral: ${if (tecnico.jornadaLaboral) "Completa" else "Parcial"}")
        println("0-Salir")


    }
    fun mostrarDatosDirectivo(direct :Directivo){ println("\n--- Datos del Directivo ---")
        println("1-Salario: ${direct.salario}")
        println("2-Sede: ${direct.sede?.nombre}")
        println("3-Area: ${direct.supervisionArea}")
        println("4-Bonus del Directivo:  ${direct.bonusAnual}")
        println("5-Jornada laboral: ${if (direct.jornadaLaboral) "Completa" else "Parcial"}")
        println("0-Salir")

    }


    fun isSameSede(nombreSede : String) : Boolean{
        for( s in sedes){
            if(s.nombre.equals (nombreSede , ignoreCase = true)){
                throw excepciones.Excepciones(5)
            }
        }
        return true
    }

    fun returnObjectTrabajador(nif: String) : Trabajador{
        for(t in trabajadores){
            if(t.nif.equals(nif,ignoreCase = true))
                return t
        }
        throw excepciones.Excepciones(7)
    }

    fun addSede(){
        val nombreSede = askData.askString("Dime el nombre de la sede: ")
        if (isSameSede(nombreSede)){
            val provinciaSede = askData.askString("Dime la provincia donde está la sede: ")
            val capacidadTotal = askData.askInt("Dime la cantidad máxima de trabajadores que puede haber: ","No puede ser ni igual ni menor que 0",1)
            val nuevaSede = Sede(nombreSede,provinciaSede,capacidadTotal)
            sedes.add(nuevaSede)
            println("Sede añadida correctamente. \n")
        }


    }

    fun comprobarEspacioSede(sede: String) : Boolean{
        val sedeEsp=ObjectSede(sede)
        if(sedeEsp.capacidadTotal > sedeEsp.capacidadUsada){
            return true
        }
        throw excepciones.Excepciones(3)

    }

    fun isSameNif(nif : String) : Boolean{
        for (trabajador in trabajadores){
            if(trabajador.nif == nif){
                throw excepciones.Excepciones(4)
            }

        }
        return true
    }

    fun ObjectSede(sede: String) : Sede {
        for( s in sedes){
            if(s.nombre.equals (sede , ignoreCase = true)){
                return  s
            }
        }
        throw excepciones.Excepciones(2)
    }

    fun addTrabajador(){
        if (sedes.isEmpty()){
            throw excepciones.Excepciones(1)
        }
        val nombre = askData.askString("Dime el nombre para el nuevo trabajador: ")
        val apellidos = askData.askString("Dime los apellidos para el nuevo trabajador: ")
        val nif = askData.askNif("Dime el nif para el nuevo trabajador: ")
        if (isSameNif(nif)){
            val salario = askData.askDouble("Dime el salario para el nuevo trabajador: ","Error: Salario no puede ser mayor que 3000€ ni menor que 1200€",1200.00,3000.00)
            val jornadaLaboral = askData.askBoolean("Dime que tipo de jornada tiene 'C'(Completa) o 'P'(Parcial): ", "Error la respuesta tiene que ser C o P","C","P")
            mostrarNombresSedes()
            val nombreSede= askData.askString("Dime el nombre de la sede donde quieres ingresar el trabajador: ")
            val sedeValidada= ObjectSede(nombreSede)
            if(comprobarEspacioSede(sedeValidada.nombre)) {
                val tipoTrabajador =askData.askTipoTrabajador("Dime que tipo de trabajador es 'A'(ADMINISTRATIVO) , 'T'(TÉCNICO) , 'D'(DIRECTIVO) : ")
                when (tipoTrabajador) {
                    "A" -> {
                        val departamento = askData.askTipoDepartamento("Dime el tipo de departamento 'C'(CONTABILIDAD) , 'R'(RRHH) , 'S'(SECRETARIA) : ")
                        val tipoDepartamento: TiposDepartamentos =
                            when (departamento) {
                                "C" ->
                                    TiposDepartamentos.contabilidad

                                "R" ->
                                    TiposDepartamentos.RRHH

                                "S" ->
                                    TiposDepartamentos.secretaria

                                else -> throw excepciones.Excepciones(8)


                            }
                        val newAdministrativo = Administrativo(nombre, apellidos, nif, salario, jornadaLaboral, sedeValidada, tipoDepartamento, 0)
                        trabajadores.add(newAdministrativo)
                        println("Administrativo añadido correctamente. \n")
                        sedeValidada.trabajadores.add(newAdministrativo)
                    }

                    "T" -> {
                        val especialidadTecnica = askData.askTipoEspecialidadTecnica("Dime el tipo de especialidad técnica 'D'(DESARROLLO) , 'M'(MANTENIMIENTO) , 'T'(TEST) : ")
                        val tipoEspecialidadTecnica: EspecialidadTecnico =
                            when (especialidadTecnica) {
                                "D" ->
                                    EspecialidadTecnico.desarrollo

                                "M" ->
                                    EspecialidadTecnico.mantenimiento

                                "T" ->
                                    EspecialidadTecnico.test

                                else -> throw excepciones.Excepciones(9)
                            }
                        val tieneGuardias = askData.askBoolean("Indica con un 'S' si puede hacer guardias y con un 'N' si no puede: ", "Tienes que seleccionar S o N", "S", "N")
                        val newTecnico = Tecnico(nombre,apellidos,nif,salario,jornadaLaboral,sedeValidada,tipoEspecialidadTecnica,tieneGuardias)
                        trabajadores.add(newTecnico)
                        println("Técnico añadido correctamente. \n")
                        sedeValidada.trabajadores.add(newTecnico)


                    }

                    "D" -> {
                        val area = askData.askString("Introduce el area del directivo: ")
                        val bonusDirectivo = askData.askDouble("Introduce el bonus del directivo: ", "ERROR: El bonus no puede ser igual o inferior a 0 ni superior a 10000", 1.0, 10000.0)
                        val newDirectivo =  Directivo(nombre, apellidos, nif, salario, jornadaLaboral, sedeValidada, area, bonusDirectivo)
                        trabajadores.add(newDirectivo)
                        println("Directivo añadido correctamente. \n")
                        sedeValidada.trabajadores.add(newDirectivo)
                    }
                }
            }
        }


    }

    fun inicializarDatos(){

        val sede = Sede("sede", "Barcelona", 1)
        sedes.add(sede)
        val t5=Administrativo("Marcolo", "Bugiflex", "23456789D", 1200.0, true, sede,TiposDepartamentos.secretaria)
        trabajadores.add(t5)
        sede.trabajadores.add(t5)

        val sedeP = Sede("sedeP", "Barcelona", 1)
        sedes.add(sedeP)

        val sedePrincipal = Sede("Principal", "Barcelona", 5)
        sedes.add(sedePrincipal)
        val t1=Administrativo("Marta", "Timbers", "54514464W", 1999.50, true, sedePrincipal, TiposDepartamentos.RRHH)
        val t2= Directivo("Carla", "Bosanova", "12345678Z", 2500.0, true, sedePrincipal, "Area",1200.0)
        val t3=Tecnico("Anna", "Arxivadors", "11223344B", 1550.0, true,sedePrincipal, EspecialidadTecnico.test, true)
        val t4=Administrativo("Marc", "Bugiflex", "", 1200.0, true, sedePrincipal,TiposDepartamentos.secretaria)
        trabajadores.add(t1)
        trabajadores.add(t2)
        trabajadores.add(t3)
        trabajadores.add(t4)
        sedePrincipal.trabajadores.add(t1)
        sedePrincipal.trabajadores.add(t2)
        sedePrincipal.trabajadores.add(t3)
        sedePrincipal.trabajadores.add(t4)
    }


}

