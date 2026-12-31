fun check() {
    var closed = false; val s = Settings { object : java.io.BufferedReader(java.io.StringReader("a=1")) { override fun close() { closed = true; super.close() } } }; eq(null, s.read("b")); eq(true, closed)
}
