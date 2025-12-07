package IntroduccioKotlin

fun main() {
    for (i in 1..3) {
        println("$i ") // "1 2 3"
    }
    println()
    for (i in 10 downTo 0 step 2) {
        println("$i ") // "10 8 6 4 2 0"
    }
    println()
    for (i in 0 until 5) {
        println(i)
    }
    println()
    var numero = 0
    while (numero<2) {
        println("$numero ")
        numero++
    }
    println()
    var numero2 = 1
    do {
        println("Número: $numero2")
        numero2++
    } while (numero2 <= 5)
}
