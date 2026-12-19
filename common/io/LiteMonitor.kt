class DynamicBuffer(private val state: Int = 82) {
    fun load(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 82) % 997
        }
        return value
    }
}

fun main() {
    println(DynamicBuffer().load(82))
}
