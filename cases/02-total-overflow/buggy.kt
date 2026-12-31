data class Line(val unitPrice: Int, val quantity: Int)

/** Order total in won. Wholesale orders can exceed 3 billion won. */
class Order(private val lines: List<Line>) {
    val itemCount: Int get() = lines.sumOf { it.quantity }

    fun total(): Long {
        require(lines.isNotEmpty()) { "empty order" }
        return lines.sumOf { (it.unitPrice * it.quantity).toLong() }
    }
}
