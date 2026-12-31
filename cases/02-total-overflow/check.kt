fun check() {
    eq(3_000_000_000L, Order(listOf(Line(1_000_000, 3_000))).total())
}
