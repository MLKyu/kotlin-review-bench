import java.util.concurrent.ConcurrentHashMap

/** Gives each order number out once, also when called from several threads. */
class Claims {
    private val owners = ConcurrentHashMap<String, String>()

    /** True for the one caller that got the order. */
    fun claim(order: String, worker: String): Boolean {
        return owners.putIfAbsent(order, worker) == null
    }

    fun ownerOf(order: String): String? = owners[order]
}
