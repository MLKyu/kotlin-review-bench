import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive

/**
 * Calls [load] every [everyMs] until it returns a value. A load that throws is counted in [failures] and tried again.
 * Cancelling the coroutine is not a failure and is not counted.
 */
class Poller(private val everyMs: Long, private val load: suspend () -> String?) {
    var failures = 0
        private set

    init {
        require(everyMs > 0)
    }

    suspend fun poll(): String {
        while (true) {
            try {
                load()?.let { return it }
            } catch (e: Exception) {
                currentCoroutineContext().ensureActive()
                failures++
            }
            delay(everyMs)
        }
    }
}
