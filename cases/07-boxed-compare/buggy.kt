class Row(val sellerId: Int?, val title: String)

/**
 * Two neighbouring rows of the same seller are shown under one header.
 * Rows without a seller (null) count as one group, "other sellers".
 */
class Headers(private val rows: List<Row>) {
    fun needsHeader(position: Int): Boolean {
        if (position == 0) return true
        return rows[position].sellerId !== rows[position - 1].sellerId
    }
}
