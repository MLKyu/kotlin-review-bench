fun check() {
    var calls = 0; try { Retry(2).run<Unit> { calls++; throw java.io.IOException() } } catch (e: java.io.IOException) {}; eq(3, calls)
}
