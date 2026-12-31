fun check() {
    val c = NameCache { i, l -> "$l$i" }; c.name(1, "ko"); eq("en1", c.name(1, "en"))
}
