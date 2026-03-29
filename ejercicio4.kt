// 1. Este es el "molde" (La Clase)
class Persona(val nombre: String, val edad: Int) {

    // Función para que la persona diga sus datos
    fun saludar() {
        println("Hola, mi nombre es $nombre y tengo $edad años.")
    }
}

fun main() {
    // 2. Pedimos los datos para la persona
    print("Escribe el nombre: ")
    val nombreDigitado = readLine() ?: ""

    print("Escribe la edad: ")
    val edadDigitada = readLine()?.toIntOrNull() ?: 0

    // 3. Creamos el "objeto" real usando el molde
    val personaNueva = Persona(nombreDigitado, edadDigitada)

    // 4. Le pedimos a la persona que se presente
    personaNueva.saludar()
}