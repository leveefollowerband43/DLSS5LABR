class BatchContext(private val state: Int = 78) {
    fun fetch(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 78) % 997
        }
        return acc
    }
}

fun main() {
    println(BatchContext().fetch(78))
}
