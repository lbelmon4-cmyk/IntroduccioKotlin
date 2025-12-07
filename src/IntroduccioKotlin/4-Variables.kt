package introduccioKotlin

fun main() {
    val numFinal = 3 //dedueix que és int
    val numAsignoValorMesTard: Int //creo una variable i indico el valor més tard
    val numAsignoValor: Int = 3 //creo variable amb tipus i valor

    numAsignoValorMesTard = 8
    println("numAsignoValorMesTard: " + numAsignoValorMesTard)

    //numAsignoValorMesTard = 7 això provoca error perquè val no es pot reasignar

    var num1: Int = 4
    println("num1: $num1")
    num1 = 6
    println("num1: $num1")
}
