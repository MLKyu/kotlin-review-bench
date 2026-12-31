fun check() {
    eq("b", Offers(listOf(Offer("a", 1, 3.0), Offer("b", 1, 5.0))).cheapest()?.name)
}
