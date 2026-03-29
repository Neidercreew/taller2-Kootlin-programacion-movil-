// 1. La Interfaz (Es como una orden: "el que me use, tiene que hacer ruido")
interface Sonido {
    fun hacerRuido()
}

// 2. Clase Perro que usa la interfaz
class Perro : Sonido {
    override fun hacerRuido() {
        println("El perro dice: ¡Guau Guau!")
    }
}

// 3. Clase Gato que usa la interfaz
class Gato : Sonido {
    override fun hacerRuido() {
        println("El gato dice: ¡Miau Miau!")
    }
}

fun main() {
    // 4. Creamos los animales
    val miPerro = Perro()
    val miGato = Gato()

    println("--- Probando las Interfaces ---")
    miPerro.hacerRuido()
    miGato.hacerRuido()
}