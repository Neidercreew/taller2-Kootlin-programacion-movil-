fun main() {
    // 1. Empezamos con los dos primeros números de la serie
    var a = 0
    var b = 1

    println("Los primeros 20 números de Fibonacci son:")

    // 2. Un ciclo que se repite 20 veces
    for (i in 1..20) {
        print("$a ") // Imprimimos el número actual

        // 3. Calculamos el siguiente sumando los dos anteriores
        val siguiente = a + b
        a = b // El segundo pasa a ser el primero
        b = siguiente // El nuevo pasa a ser el segundo
    }
}