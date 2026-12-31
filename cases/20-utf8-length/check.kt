fun check() {
    eq(false, PushBody("한".repeat(2_000)).fits())
}
