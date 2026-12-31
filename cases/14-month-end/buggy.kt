import java.time.LocalDate

/** Monthly subscription. Billed on the day it started, or on the last day of shorter months. */
class Subscription(private val start: LocalDate) {
    /** The [n]th renewal, counting from 1. */
    fun renewal(n: Int): LocalDate {
        require(n >= 1)
        var date = start
        repeat(n) { date = date.plusMonths(1) }
        return date
    }
}
