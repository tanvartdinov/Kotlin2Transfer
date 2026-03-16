import kotlin.math.max

fun main() {
    val amount = 10000
    val transferTax = 0.0075
    val minTax = 35

    val commission = max((amount * transferTax).toInt(), minTax)
    println("Комиссия составили $commission рублей")
}