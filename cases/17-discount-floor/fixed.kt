data class Coupon(val percent: Int, val maxDiscount: Int?)

/** Price after a coupon. The discount never exceeds the coupon's maximum, when it has one. */
class Pricing(private val shippingFee: Int) {
    fun discount(price: Int, coupon: Coupon): Int {
        val raw = (price.toLong() * coupon.percent / 100).toInt()
        return minOf(raw, coupon.maxDiscount ?: raw)
    }

    fun toPay(price: Int, coupon: Coupon): Int = price - discount(price, coupon) + shippingFee
}
