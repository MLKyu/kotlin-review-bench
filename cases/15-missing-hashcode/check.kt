fun check() {
    val b = Board(); b.mark(Cell(1, 2)); eq(true, b.isMarked(Cell(1, 2)))
}
