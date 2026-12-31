/**
 * Tells listeners about new messages. A listener is registered once, and may remove itself while it is being called.
 * Used from one thread.
 */
class Messages {
    private val listeners = mutableListOf<(String) -> Unit>()

    fun listen(listener: (String) -> Unit): () -> Unit {
        listeners += listener
        return { listeners -= listener }
    }

    fun publish(message: String) {
        listeners.toList().forEach { it(message) }
    }
}
