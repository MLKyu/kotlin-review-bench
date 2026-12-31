/** A push message body. The push service rejects bodies longer than [LIMIT] bytes in UTF-8. */
class PushBody(private val text: String) {
    fun fits(): Boolean = text.length <= LIMIT

    fun isBlank(): Boolean = text.isBlank()

    companion object { const val LIMIT = 4_096 }
}
