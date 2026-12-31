fun check() {
    repeat(3_000) { val c = Claims(); val won = java.util.concurrent.atomic.AtomicInteger(); val gate = java.util.concurrent.CyclicBarrier(4); (1..4).map { w -> kotlin.concurrent.thread { gate.await(); if (c.claim("o", "$w")) won.incrementAndGet() } }.forEach { it.join() }; eq(1, won.get()) }
}
