data class Offer(val name: String, val price: Int, val rating: Double)

/** Cheapest first. Offers with the same price: best rating first. */
class Offers(private val offers: List<Offer>) {
    fun sorted(): List<Offer> =
        offers.sortedWith(compareBy<Offer> { it.price }.thenByDescending { it.rating })

    fun cheapest(): Offer? = sorted().firstOrNull()
}
