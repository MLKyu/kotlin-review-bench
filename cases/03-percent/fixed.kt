/** Progress of a download, 0 to 100. */
class Progress(private val totalBytes: Long) {
    private var done = 0L

    init {
        require(totalBytes >= 0)
    }

    fun add(bytes: Long) {
        require(bytes >= 0)
        done = (done + bytes).coerceAtMost(totalBytes)
    }

    fun percent(): Int {
        if (totalBytes == 0L) return 100
        return (done * 100 / totalBytes).toInt()
    }
}
