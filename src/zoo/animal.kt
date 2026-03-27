package zoologico

abstract class Animal(val nombre: String, val especie: String) : SonidoAnimal {
    fun respirar() {
        println("$nombre ($especie) está respirando...")
    }

    abstract fun comer()
}