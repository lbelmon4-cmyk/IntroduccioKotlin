package IntroduccioKotlin

fun main() {
    var numero: Int = 10

    if (numero == 4){
        println("És igual a 4")
    }

    if (numero == 4){
        println("És igual a 4")
    }else{
        println("No és igual a 4")
    }

    if(numero <= 3){
        println("És menor igual a 3")
    }else if (numero > 3 && numero < 10){
        println("Es troba entre 4 i 9")
    }else{
        println("Igual o més gran que 10")
    }

    var tincCarnetConduir: Boolean = true
    if (tincCarnetConduir){
        println("Tinc el carnet de conduir")
    }

    var socMajorEdat: Boolean = false
    if (!socMajorEdat){
        println("No soc major d'edat")
    }
    var month: Int = 3
    when (month) {
        1 -> println("Gener")
        2 -> println("Febrer")
        3 -> println("Març")
        4 -> println("Abril")
        5 -> println("Maig")
        6 -> println("Juny")
        7 -> println("Juliol")
        8 -> println("Agost")
        9 -> println("Setembre")
        10 -> println("OctubrE")
        11 -> println("Novembre")
        12 -> println("Desembre")
        else -> {
            println("Dades incorrectes")
        }
    }

    when (month) {
        1,2,3 -> println("Primer trimestre de l'any")
        4,5,6 -> println("Segon trimestre de l'any")
        7,8,9 -> println("Tercer trimestre de l'any")
        10,11,12 -> println("Quart trimestre de l'any")
        else -> {
            println("Dades incorrectes")
        }
    }

    when (month) {
        in 1..6 -> println("Primer semestre")
        in 7..12 -> println("Segon semestre")
        !in 1..12 -> println("Dades incorrectes")
    }

    when (month){
        is Int -> println("És un enter")
        is String -> println("És un string")
        is Boolean -> println("És un boolean")
    }

}
