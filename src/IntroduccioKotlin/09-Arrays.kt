package IntroduccioKotlin

fun main() {
    val noms = arrayOf("Anna", "Pau", "Marta")

    println(noms[0])   // Anna
    println(noms[2])   // Marta

    noms[1] = "Pere"

    println(noms.size)

    for (nom in noms) {
        println(nom)
    }

    for (i in noms.indices) {
        println("Posició $i: ${noms[i]}")
    }
}
