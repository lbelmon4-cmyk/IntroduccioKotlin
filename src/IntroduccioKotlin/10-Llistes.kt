package IntroduccioKotlin

fun main() {
    val llista = listOf(1, 2, 3)
    val segon = llista[1]
    println("Segon element: $segon")

    println("Longitud llista " + llista.size)
    println("Primer de la llista: " + llista.first())
    println("Última posició de la llista: " + llista.last())

    for (element in llista) {
        println(element)
    }

    var indice = 0
    while (indice < llista.size) {
        println("Element $indice és: ${llista[indice]}")
        indice++
    }

    val llistaMutable = mutableListOf("Anna", "Pau")
    llistaMutable[0] = "Aina"
    llistaMutable.add("Joan")
    llistaMutable.remove("Pau")

    for (element in llistaMutable) {
        println(element)
    }

    for ((i, nom) in llistaMutable.withIndex()) {
        println("$i → $nom")
    }

    val ordenada = llistaMutable.sorted()
    val invertida = llistaMutable.reversed()

    println("Ordenada: $ordenada")
    println("Invertida: $invertida")
}
