package introduccioKotlin

fun main() {
    val nom = "Lluis"
    val edat = 40

    System.out.printf("Hola %s, tens %d anys\n", nom, edat)

    val nom2 = "Anna"
    val nota = 8.75

    val resultat = String.format("L'estudiant %s ha tret un %.1f", nom2, nota)
    println(resultat)

    val nom3 = "Pau"
    val edat2 = 18

    println("El nom és $nom3 i té $edat2 anys")
    println("D'aquí a 10 anys tindrà ${edat2 + 10} anys")

    var numero = 1
    val texto = "El número és $numero"
    println(texto)
}
