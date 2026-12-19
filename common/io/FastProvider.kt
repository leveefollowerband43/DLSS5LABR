class SmartParser(private val state: Int = 22) {
    fun decode(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 22) % 997
        }
        return total
    }
}

fun main() {
    println(SmartParser().decode(22))
}
