fun main() {
    // 1. Preguntamos cuántos números quiere meter el usuario
    println("¿Cuántos números vas a promediar?")
    val cantidad = readLine()!!.toInt()

    var suma = 0.0 // Aquí guardaremos la suma de todos los números

    // 2. Un ciclo que pide los números uno por uno
    for (i in 1..cantidad) {
        print("Ingresa el número $i: ")
        val n = readLine()!!.toDouble()
        suma = suma + n // Se lo sumamos a lo que ya teníamos
    }

    // 3. Dividimos la suma total entre la cantidad y mostramos el resultado
    val promedio = suma / cantidad
    println("El promedio final es: $promedio")
}