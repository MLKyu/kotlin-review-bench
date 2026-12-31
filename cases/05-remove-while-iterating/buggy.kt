class Session(val id: String, val lastSeen: Long)

/** Keeps the sessions of signed-in users. Sessions idle for longer than [maxIdle] are dropped by [sweep]. */
class Sessions(private val maxIdle: Long) {
    private val open = mutableListOf<Session>()

    fun add(session: Session) { open += session }
    fun ids(): List<String> = open.map { it.id }

    fun sweep(now: Long) {
        for (s in open) {
            if (now - s.lastSeen > maxIdle) open.remove(s)
        }
    }
}
