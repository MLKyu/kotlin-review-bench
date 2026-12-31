fun check() {
    val m = Messages(); val got = mutableListOf<String>(); var stop = {}; stop = m.listen { got += "a"; stop() }; m.listen { got += "b" }; m.listen { got += "c" }; m.publish("x"); eq(listOf("a", "b", "c"), got)
}
