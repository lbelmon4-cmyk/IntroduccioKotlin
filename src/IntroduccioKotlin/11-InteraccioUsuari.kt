package IntroduccioKotlin

fun main() {
    print("Escriu el teu nom: ")
    val nom = readln()
    println("Hola, $nom!")

    print("Introdueix la teva edat: ")
    val edat = readln().toInt()
    println("Tens $edat anys")

    print("Introdueix la teva alçada: ")
    val altura = readln().toDouble()
    println("Mides $altura metres")

    var num: Int

    do {
        print("Introdueix un número (0 per acabar): ")
        num = readln().toInt()
    } while (num != 0)
}
