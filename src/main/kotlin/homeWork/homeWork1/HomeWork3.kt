package homeWork.homeWork1

fun main() {
    val purchaseAmount = 12000.0
    val isRegular = true

    val afterBaseDiscount = when {
        purchaseAmount <= 1000 -> purchaseAmount
        purchaseAmount <= 10000 -> purchaseAmount - 100
        else -> purchaseAmount * 0.95
    }

    val finalAmount = if (isRegular) afterBaseDiscount * 0.99 else afterBaseDiscount

    val discountRub = purchaseAmount - finalAmount

    println("Исходная сумма: %.2f руб.".format(purchaseAmount))
    println("Итоговая сумма: %.2f руб.".format(finalAmount))
    println("Скидка составила: %.2f руб.".format(discountRub))
}