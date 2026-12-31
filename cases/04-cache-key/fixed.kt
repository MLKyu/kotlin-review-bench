/** Caches product names per product and language. */
class NameCache(private val fetch: (id: Int, language: String) -> String) {
    private val names = HashMap<String, String>()

    fun name(id: Int, language: String): String =
        names.getOrPut("$id/$language") { fetch(id, language) }

    fun clear() = names.clear()
}
