import kotlin.random.Random
fun main() {
    val length = Random.nextInt(from = 8, until = 17)
    val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val chars2 = "abcdefghijklmnopqrstuvwxyz"
    val digits = "0123456789"
    val special = "!@#$%^&*"
    val all = chars + chars2 + digits + special
    val pass = CharArray(length)
    var i = 0
    while (i < length) {
        pass[i] = all[Random.nextInt(all.length)]
        i = i + 1
    }
    var result = ""
    i = 0
    while (i < length) {
        result = result + pass[i]
        i = i + 1
    }
    println("Ваш пароль: $result")
}