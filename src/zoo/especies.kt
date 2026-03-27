package zoologico

class Leon(nombre: String) : Animal(nombre, "Felino") {
    override fun emitirSonido() = println("¡ROAARR! El león $nombre ruge.")
    override fun comer() = println("El león $nombre come carne.")
}

class Guacamayo(nombre: String) : Animal(nombre, "Ave") {
    override fun emitirSonido() = println("¡KRAAA! El guacamayo $nombre grazna.")
    override fun comer() = println("El guacamayo $nombre come frutas y semillas.")

    fun volar() = println("$nombre está volando sobre el zoológico.")
}