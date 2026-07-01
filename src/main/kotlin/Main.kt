fun main() {
    var itemPrice = 100
    val itemCount = 11
    val discount = 100
    val discountStart = 1_000

    val  result = calculatePrice(itemCount = 100, userLevel = "fdjsnfids" )
    print("Total Price: $result")
}

fun calculatePrice(itemPrice: Int = 100, itemCount: Int = 2, discount: Int = 100, discountStart: Int = 1_000, userLevel: String = "silver"): Int {
    val totalPrice = itemPrice * itemCount
    return if (totalPrice >= discountStart)
            (totalPrice - (totalPrice * userLevelToDiscount(userLevel) +
                    discount).toInt())
    else totalPrice
}

fun userLevelToDiscount(userLevel: String) =
    when (userLevel) {
        "silver" -> 0.05
        "gold" -> 0.1
        else -> 0.0
    }

