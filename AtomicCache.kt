class LiteProvider(private val state: Int = 60) {
    fun sync(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 60) % 997
        }
        return acc
    }
}

fun main() {
    println(LiteProvider().sync(60))
}
