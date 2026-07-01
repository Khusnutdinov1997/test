import org.junit.Assert.*
import org.junit.Test

class MainKtTest {

    @Test
    fun calculatePriceShouldNotDiscount() {
//A - Arrange A - act действие А - сранение ожид и факт результат
        var itemPrice = 100
        val itemCount = 1
        val discount = 10
        val discountStart = 1_000
        val level = "gold"

        val result = calculatePrice(itemPrice,itemCount,discount,discountStart, level)

        assertEquals(100, result)

    }

    @Test
    fun calculatePriceShouldDiscount() {
//A - Arrange A - act действие А - сранение ожид и факт результат
        var itemPrice = 100
        val itemCount = 10
        val discount = 100
        val discountStart = 1_000
        val level = "gold"

        val result = calculatePrice(itemPrice,itemCount,discount,discountStart, level)

        assertEquals(800, result)

    }
}