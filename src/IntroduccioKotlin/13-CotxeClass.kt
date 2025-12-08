package IntroduccioKotlin

class Cotxe {
    var marca: String
    var velocitat: Int

    constructor() {
        this.marca = ""
        this.velocitat = 0
    }

    constructor(marca: String, velocitat: Int) {
        this.marca = marca
        this.velocitat = velocitat
    }

    fun accelerar() {
        velocitat += 10
        println("Accelerant. Nova velocitat: $velocitat km/h")
    }

    fun frenar() {
        velocitat -= 10
        if (velocitat < 0) velocitat = 0
        println("Frenant. Nova velocitat: $velocitat km/h")
    }

    fun parar() {
        velocitat = 0
        println("Cotxe aturat.")
    }

    fun estaEnMarxa(): Boolean {
        return velocitat > 0
    }

    override fun toString(): String {
        return "Cotxe(marca='$marca', velocitat=$velocitat)"
    }
}