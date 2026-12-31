/** The user's favourites. Only [add] and [remove] may change them, because each change is written to the log. */
class Favorites {
    private val ids = mutableListOf<Int>()
    private val log = mutableListOf<String>()

    fun add(id: Int) { if (id !in ids) { ids.add(id); log.add("+$id") } }
    fun remove(id: Int) { if (ids.remove(id)) log.add("-$id") }

    /** A snapshot: later changes do not show up in it. */
    fun current(): List<Int> = ids.toList()
    fun history(): List<String> = log.toList()
}
