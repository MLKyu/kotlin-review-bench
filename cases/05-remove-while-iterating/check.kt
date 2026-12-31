fun check() {
    val s = Sessions(10); listOf("a" to 0L, "b" to 0L, "c" to 95L).forEach { s.add(Session(it.first, it.second)) }; s.sweep(100); eq(listOf("c"), s.ids())
}
