class Account(var balance: Long)

/**
 * Moves money between accounts, at most [limit] in total for one instance. Used from one thread.
 * A transfer happens completely or not at all.
 */
class Transfers(private val limit: Long) {
    private var moved = 0L

    fun transfer(from: Account, to: Account, amount: Long) {
        require(amount > 0) { "amount" }
        check(from.balance >= amount) { "not enough money" }
        check(moved <= limit - amount) { "limit" }
        from.balance -= amount
        to.balance += amount
        moved += amount
    }
}
