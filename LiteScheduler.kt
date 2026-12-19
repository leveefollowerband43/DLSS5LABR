class SmartParser(private val state: Int = 7) {
    fun collect(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 7) % 997
        }
        return count
    }
}

fun main() {
    println(SmartParser().collect(7))
}
