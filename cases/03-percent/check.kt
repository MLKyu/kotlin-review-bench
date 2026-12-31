fun check() {
    val p = Progress(200); p.add(50); eq(25, p.percent())
}
