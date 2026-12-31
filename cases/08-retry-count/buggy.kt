import java.io.IOException

/** Calls [block] and, when it fails with an IOException, retries it up to [retries] more times. */
class Retry(private val retries: Int, private val wait: (attempt: Int) -> Unit = {}) {
    fun <T> run(block: () -> T): T {
        var attempt = 0
        while (true) {
            try {
                return block()
            } catch (e: IOException) {
                if (++attempt >= retries) throw e
                wait(attempt)
            }
        }
    }
}
