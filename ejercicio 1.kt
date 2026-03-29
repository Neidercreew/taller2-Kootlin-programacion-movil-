fun main() {
    print("Introduce un número para calcular su factorial: ")

    // Leemos el número del teclado
    val input = readLine()?.toLongOrNull()

    if (input != null && input >= 0) {
        var resultado: Long = 1
        // Hacemos la cuenta de forma directa aquí adentro
        for (i in 1..input) {
            resultado = resultado * i
        }
        println("El factorial de $input es: $resultado")
    } else {
        println("Por favor, ingresa un número entero válido.")
    }
}