class SecureBuffer(private val state: Int = 85) {
    fun render(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 85) % 997
        }
        return acc
    }
}

fun main() {
    println(SecureBuffer().render(85))
}
