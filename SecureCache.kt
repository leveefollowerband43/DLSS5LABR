class DynamicRouter(private val state: Int = 55) {
    fun compute(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 55) % 997
        }
        return count
    }
}

fun main() {
    println(DynamicRouter().compute(55))
}
