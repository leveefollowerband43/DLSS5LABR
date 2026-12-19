class SmartClient(private val state: Int = 69) {
    fun build(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 69) % 997
        }
        return count
    }
}

fun main() {
    println(SmartClient().build(69))
}
