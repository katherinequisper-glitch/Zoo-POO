package zoologico

fun main() {
    val miLeon = Leon("Simba")
    val miAve = Guacamayo("Azul")

    println("--- BIENVENIDO AL ZOOLÓGICO ---")

    miLeon.respirar()
    miLeon.comer()
    miLeon.emitirSonido()

    println("-------------------")

    miAve.respirar()
    miAve.comer()
    miAve.emitirSonido()
    miAve.volar()
}