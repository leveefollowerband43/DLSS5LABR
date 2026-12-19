class StreamProvider(private val state: Int = 3) {
    fun sync(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 3) % 997
        }
        return result
    }
}

fun main() {
    println(StreamProvider().sync(3))
}
