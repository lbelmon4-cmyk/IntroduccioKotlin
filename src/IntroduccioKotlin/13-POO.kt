package IntroduccioKotlin

fun main() {
    val cotxe = Cotxe("Toyota", 0)

    println(cotxe)

    cotxe.accelerar()
    cotxe.accelerar()
    cotxe.frenar()

    cotxe.marca="Seat"

    println("\nEl cotxe està en marxa? ${cotxe.estaEnMarxa()}")
    cotxe.parar()
    println("El cotxe està en marxa? ${cotxe.estaEnMarxa()}")

    println(cotxe)

    val cotxe2 = Cotxe()
    cotxe2.marca="BMW"
    cotxe2.velocitat=120
    println(cotxe2)
}