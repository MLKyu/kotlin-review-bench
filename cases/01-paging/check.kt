fun check() {
    val src = (1..7).toList(); eq(src, Pager(3) { o, l -> src.drop(o).take(l) }.loadAll())
}
