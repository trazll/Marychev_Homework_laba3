import kotlin.random.Random
fun main() {
    print("Введите ваше имя: ")
    val name = readln()
    println("В каком городе вы живете?")
    val city = readln()
    println("Сколько вам лет?")
    val age = readln()
    println("Какой ваш любимый цвет?")
    val colour = readln()
    val list = listOf("Ты крутой!", "Хорошая работа!")
    val index = Random.nextInt(from = 0, until = 2)
    val randind = list[index]
    println("\nРезультаты опроса:")
    println("Имя: $name")
    println("Любимый цвет: $city")
    println("Любимое животное: $age")
    println("Любимый фильм: $colour")
    println("Отзыв: $randind")
}