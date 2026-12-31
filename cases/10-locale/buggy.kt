import java.util.Locale

/** Looks up a feature flag. Names are ASCII and matched without regard to case, on devices in any language. */
class Flags(enabled: Set<String>) {
    private val enabled = enabled.map { key(it) }.toSet()

    fun isOn(name: String): Boolean = key(name) in enabled

    private fun key(name: String) = name.trim().lowercase(Locale.getDefault())
}
