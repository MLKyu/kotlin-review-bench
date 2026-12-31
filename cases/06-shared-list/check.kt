fun check() {
    val f = Favorites(); f.add(1); val seen = f.current(); f.add(2); eq(listOf(1), seen)
}
