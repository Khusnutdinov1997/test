package homeWork.homeWork1

fun main() {

    var amount = 10

    val sentThisMonth = 74000.0

    val cardType = "Mir"

    val maxMasterCardLimit = 75000.0

    val minTransferAmountForMasterCard = 300

    val commission:Double = when (cardType) {
        "MasterCard", "Maestro" -> {
            if (amount >= minTransferAmountForMasterCard && amount + sentThisMonth <= maxMasterCardLimit) {
                0.0
            } else {
                (0.8 * amount) + 20
            }
        }

        "VkPay" -> {
            0.0
        }

        "Visa", "Mir" -> {
            val percent = (75.0 / 100) * amount
            if (percent < 35.0) 35.0 else percent
        }
        else -> {
            print("Неизвестный тип карты")
            0.0
        }
    }

    println("Тип карты $cardType")
    println("Сумма перевода $amount.руб")
    println("Комиссия: %.2f .руб".format(commission))
    println("Итого списано с карты: %.2f руб.".format(commission + amount))
}