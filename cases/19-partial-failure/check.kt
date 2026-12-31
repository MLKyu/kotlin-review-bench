fun check() {
    val a = Account(10L); runCatching { Transfers(100L).transfer(a, Account(0L), 50L) }; eq(10L, a.balance)
}
