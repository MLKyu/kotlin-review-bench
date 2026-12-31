fun check() {
    var t = 0L; val g = ClickGate(500) { t }; eq(true, g.allow()); t = 300; eq(false, g.allow()); t = 600; eq(true, g.allow())
}
