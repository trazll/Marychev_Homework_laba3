fun main() {
    print("Введите число: ")
    val input = readln()
    val n = input.toInt()
    var sum = 0
    var i = 1
    while (i <= n) {
        sum = sum + i
        i = i + 1
    }
    println("Сумма чисел от 1 до $n: $sum")
}