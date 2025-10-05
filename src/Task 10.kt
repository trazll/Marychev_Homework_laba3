import kotlin.random.Random
fun main() {
    val days = arrayOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
    val temp = arrayOf(0, 0, 0, 0, 0, 0, 0)
    var i = 0
    while (i < 7) {
        temp[i] = Random.nextInt(from = -10, until = 31)
        println("${days[i]}: ${temp[i]}°C")
        i = i + 1
    }
    println("\nДни с температурой ниже 0°C:")
    i = 0
    while (i < 7) {
        if (temp[i] < 0) {
            println("${days[i]}: ${temp[i]}°C")
        }
        i = i + 1
    }
}