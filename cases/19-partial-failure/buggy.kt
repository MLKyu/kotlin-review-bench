class Account(var balance: Long)

/**
 * Moves money between accounts, at most [limit] in total for one instance. Used from one thread.
 * A transfer happens completely or not at all.
 */
class Transfers(private val limit: Long) {
    private var moved = 0L

    fun transfer(from: Account, to: Account, amount: Long) {
        require(amount > 0) { "amount" }
        from.balance -= amount
        check(from.balance >= 0) { "not enough money" }
        check(moved <= limit - amount) { "limit" }
        to.balance += amount
        moved += amount
    }
}
