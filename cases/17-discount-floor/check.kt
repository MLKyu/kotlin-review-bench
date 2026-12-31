fun check() {
    eq(95_000, Pricing(0).toPay(100_000, Coupon(10, 5_000)))
}
