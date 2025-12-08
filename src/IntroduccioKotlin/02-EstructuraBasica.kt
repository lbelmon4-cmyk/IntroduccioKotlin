package introduccioKotlin           // 1. Paquet (opcional)
import kotlin.math.PI             // 2. Imports (opcional)

fun calculaArea(radi: Double): Double {  // 3. Funció
    return PI * radi * radi
}

fun main() {                     // 4. Funció introduccioKotlin.main
    println("L’àrea és: ${calculaArea(5.0)}")
}