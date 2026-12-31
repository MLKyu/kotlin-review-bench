fun check() {
    eq(java.time.LocalDate.of(2027, 3, 31), Subscription(java.time.LocalDate.of(2027, 1, 31)).renewal(2))
}
