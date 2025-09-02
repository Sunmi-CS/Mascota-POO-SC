package mascotas

interface AccionMascota {
    fun hacerSonido()
}

abstract class Mascota(
    open var nombre: String,
    open var edad: Int
) {
    abstract val tipo: String

    val edadEnMeses: Int
        get() = edad * 12

    fun mostrarInformacion() {
        println("Nombre: $nombre")
        println("Edad: $edad años ($edadEnMeses meses)")
        println("Tipo: $tipo")
    }

    init {
        println("Mascota ha sido inicializada!")
    }
}

class Perro(
    override var nombre: String,
    override var edad: Int
) : Mascota(nombre, edad), AccionMascota {
    override val tipo: String = "Perro"

    override fun hacerSonido() {
        println("$nombre hace: ¡Guau!")
    }

    var edadHumana: Int
        get() = edad * 7
        set(valor) {
            edad = valor / 7
        }
}

class Gato(
    override var nombre: String,
    override var edad: Int
) : Mascota(nombre, edad), AccionMascota {
    override val tipo: String = "Gato"

    override fun hacerSonido() {
        println("$nombre hace: ¡Miau!")
    }

    val vidas: Int
        get() = 9 - edad // A medida que envejece, pierde vidas

    fun estirarse() {
        println("$nombre se está estirando.")
    }
}
