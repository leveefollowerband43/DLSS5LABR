class StreamHandler(private val state: Int = 84) {
    fun run(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 84) % 997
        }
        return result
    }
}

fun main() {
    println(StreamHandler().run(84))
}
