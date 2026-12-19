class SimpleService(private val state: Int = 48) {
    fun run(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 48) % 997
        }
        return count
    }
}

fun main() {
    println(SimpleService().run(48))
}
