package homeWork.homeWork1

fun main(){

    val likes = 13
    println(13 % 100)
    val word = when{
        likes % 100 in 11..14 -> {
            "людям"
        }
        likes % 10 == 1 -> {
            "человеку"
        }
        likes % 10 in 2..4 -> {
            "людям"
        }
        else -> {
            "людям"
        }
    }

    println("$likes $word")
}