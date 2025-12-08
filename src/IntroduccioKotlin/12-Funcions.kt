package IntroduccioKotlin

fun imprimeixHolaMon(){
    println("Hola món!")
}

fun imprimeixMissatge(missatge: String){
    println(missatge)
}

fun suma(valor1: Int, valor2: Int): Int{
    var suma = valor1 + valor2
    return suma
}

fun main() {
    imprimeixHolaMon()
    imprimeixMissatge("prova de pas de paràmetres")
    println(suma(2, 4))
    var suma: Int = suma(9,1)
    println(suma)

    val sumaAnonima = { a: Int, b: Int -> a + b }
    println(sumaAnonima(3, 5))
}

