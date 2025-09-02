package mascotas

fun crearMascotas() {
    val perro = Perro("Max", 3)
    perro.mostrarInformacion()
    perro.hacerSonido()
    perro.edadHumana = 21
    println("La edad humana del perro ${perro.nombre} es ${perro.edadHumana} años.")

    println("\n---")

    val gato = Gato("Lucas", 2)
    gato.mostrarInformacion()
    gato.hacerSonido()
    gato.estirarse()
    println("El gato ${gato.nombre} tiene ${gato.vidas} vidas restantes.")

}

fun main() {
    crearMascotas()
}
