import kotlin.random.Random
fun main() {
    var count = 1
    while (count <= 10) {
        val cube = Random.nextInt(from = 1, until = 7)
        println("Бросок $count: $cube")
        count = count + 1
    }
}