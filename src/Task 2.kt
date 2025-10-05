fun main() {
    print("Введите строку: ")
    val input = readln()
    val chars = "аеиоуыэюяАЕИОУЫЭЮЯ"
    var count = 0
    for (i in input) {
        if (i in chars) {
            count++
        }
    }
    println("Гласных в строке: $count")
}