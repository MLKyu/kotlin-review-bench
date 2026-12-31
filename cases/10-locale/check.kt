fun check() {
    val old = java.util.Locale.getDefault(); try { java.util.Locale.setDefault(java.util.Locale.forLanguageTag("tr")); eq(true, Flags(setOf("gift")).isOn("GIFT")) } finally { java.util.Locale.setDefault(old) }
}
