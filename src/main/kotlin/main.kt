import kotlin.math.max

fun main() {
    val amount = 1000
    val transferTax = 0.0075
    val minTax = 35

//    var commission = (amount * transferTax).toInt()
//    commission = if (commission > minTax) commission else minTax
    val commission = max((amount * transferTax).toInt(), minTax)
    println("Комиссия составили $commission рублей")


}