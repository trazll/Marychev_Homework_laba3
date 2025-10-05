import kotlin.random.Random
fun main() {
    var bal = Random.nextInt(from = 100, until = 1001) // Случайная сумма от 100 до 1000
    var day = 1
    while (bal > 0) {
        val diff = Random.nextInt(from = 10, until = 101) // Случайная сумма от 10 до 100
        bal = bal - diff
        println("День $day; снято $diff рублей; остаток: $bal рублей")
        day = day + 1
    }
}