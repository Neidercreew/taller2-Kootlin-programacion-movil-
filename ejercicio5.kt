// Le ponemos "Persona5" para que no pelee con el ejercicio 4
open class Persona5(val nombre: String, val edad: Int) {
    fun mostrarDatos() {
        println("Nombre: $nombre, Edad: $edad")
    }
}

// Empleado hereda de Persona5
class Empleado(nombre: String, edad: Int, val sueldo: Double) : Persona5(nombre, edad) {
    fun mostrarSueldo() {
        println("Sueldo: $$sueldo")
    }
}

fun main() {
    print("Nombre del empleado: ")
    val nom = readLine() ?: ""

    print("Edad: ")
    val ed = readLine()?.toIntOrNull() ?: 0

    print("Sueldo: ")
    val sue = readLine()?.toDoubleOrNull() ?: 0.0

    // Usamos la nueva clase Persona5
    val trabajador = Empleado(nom, ed, sue)

    println("\n--- Ficha del Empleado ---")
    trabajador.mostrarDatos()
    trabajador.mostrarSueldo()
}