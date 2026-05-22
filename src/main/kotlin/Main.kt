fun main() {
    var itemPrice = 100
    val itemCount = 11
    val discount = 100
    val discountStart = 1_000

    // == - сравнивает именно значения, а === непосредственно содержимое

    var totalPrice = itemPrice * itemCount
    var result = if (totalPrice > discountStart) totalPrice - discount else  totalPrice
    println(result)


}
