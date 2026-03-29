fun main() {
    // 1. Creamos una lista de números del 1 al 10
    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    println("Lista completa: $numeros")

    // 2. Filtramos la lista para quedarnos solo con los pares
    // El símbolo % 0 == 0 significa que al dividir por 2, sobra 0
    val numerosPares = numeros.filter { it % 2 == 0 }

    // 3. Mostramos el resultado
    println("Los números pares de la lista son: $numerosPares")
}