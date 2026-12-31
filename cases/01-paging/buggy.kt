/** Loads every item. A page shorter than [pageSize] is the last one. */
class Pager<T>(private val pageSize: Int, private val load: (offset: Int, limit: Int) -> List<T>) {
    init {
        require(pageSize > 0)
    }

    fun loadAll(): List<T> {
        val all = mutableListOf<T>()
        var page = 0
        while (true) {
            val items = load(page * pageSize, pageSize)
            all += items
            if (items.size <= pageSize) return all
            page++
        }
    }
}
