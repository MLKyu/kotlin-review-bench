/**
 * Lets a click through only if [windowMs] have passed since the last click that was let through.
 * [now] is a clock that never goes back.
 */
class ClickGate(private val windowMs: Long, private val now: () -> Long) {
    private var last: Long? = null

    fun allow(): Boolean {
        val time = now()
        val previous = last
        val ok = previous == null || time - previous >= windowMs
        if (ok) last = time
        return ok
    }
}
