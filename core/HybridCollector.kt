class SmartBuffer(private val state: Int = 69) {
    fun decode(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 69) % 997
        }
        return acc
    }
}

fun main() {
    println(SmartBuffer().decode(69))
}
