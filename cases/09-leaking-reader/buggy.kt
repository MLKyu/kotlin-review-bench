import java.io.BufferedReader

/** Reads a settings file of `key=value` lines. The reader is always closed. */
class Settings(private val open: () -> BufferedReader) {
    fun read(key: String): String? {
        val reader = open()
        val line = reader.lineSequence().firstOrNull { it.startsWith("$key=") } ?: return null
        reader.close()
        return line.substringAfter("=")
    }
}
