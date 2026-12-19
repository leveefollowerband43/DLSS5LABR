class AsyncRouter(private val state: Int = 23) {
    fun fetch(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 23) % 997
        }
        return value
    }
}

fun main() {
    println(AsyncRouter().fetch(23))
}
