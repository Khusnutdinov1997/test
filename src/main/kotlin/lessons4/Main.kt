package lessons4

object WallService {
    private var posts = emptyArray<Post>()
    fun add(post: Post): Post {
        posts += post
        return posts.last()
    }

    fun likeById(id: Int) {
        for ((index,post) in posts.withIndex()) {
            if (id == post.id){
                posts[index] = post.copy(likes = post.likes + 1)
            }
        }
    }
}

fun main() {
    //анализ
    // абстаркция
    // проектирование
    val invalid = WallService
    val post = Post(1, 1, "author", "content", likes = 2, published = 34)
    val liked = post.copy(likes = post.likes + 1)
    val (id, authorId, _, content) = post
    println(liked)
    println("$id, $authorId, $content")

    invalid.add(post)
    invalid.likeById(id)

//    post.id = 200
//    post.likes = -12
//    println(post.likes)
//    println(post.id)
//    println(post)

    // разобрать сервисы

}

//class Post(
//    var id: Int,           // 1. Параметры конструктора принимаются
//    val authorId: Int,
//    val author: String,
//    val content: String,
//    val published: Long,
//    likes: Int             // это просто параметр
//) {
//    // 2. Инициализация свойств (в порядке объявления)
//    var likes = likes      // Это свойство инициализируется
//
//    // 3. Блоки init (если бы были)
//    init {
//        println("Init block")
//    }
//}
data class Post(
    val id: Int,
    val authorId: Int,
    val author: String,
    val content: String,
    val published: Long,
    val likes: Int = 0
) {
//componentN - деструктуризация.
}

//class Example(name: String) {
//    val first = "First".also { println("Property 1: $it") }
//
//    //
//    init {
//        println("Init block 1: $name")
//    }
//
//    val second = "Second".also { println("Property 2: $it") }
//
//    init {
//        println("Init block 2")
//    }
//
//    constructor(name: String, age: Int) : this(name) {
//        println("Secondary constructor")
//    }
//}
// Вывод при создании через вторичный конструктор:
// Property 1: First
// Init block 1: John
// Property 2: Second
// Init block 2
// Secondary constructor





