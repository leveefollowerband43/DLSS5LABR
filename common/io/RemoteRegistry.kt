class RemoteContext(private val state: Int = 91) {
    fun decode(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 91) % 997
        }
        return result
    }
}

fun main() {
    println(RemoteContext().decode(91))
}
