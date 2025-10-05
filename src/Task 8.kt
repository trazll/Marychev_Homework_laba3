import kotlin.random.Random
fun main() {
    val num1 = Random.nextInt(from = 0, until = 6)
    val num2 = Random.nextInt(from = 0, until = 6)
    val num3 = Random.nextInt(from = 0, until = 6)
    println("Результат: $num1 $num2 $num3")
    if (num1 == num2 && num2 == num3) {
        println("Джекпот!")
    }
}