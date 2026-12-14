package dev.hyperdesk

/** Pure routing policy, independent of Android framework classes. */
internal object DesktopRouting {
    private val scrcpyNames = setOf("desktop", "scrcpy", "hyperdesk-scrcpy")

    fun isDirectScrcpy(name: String, displayType: Int?): Boolean =
        name.lowercase(java.util.Locale.ROOT) in scrcpyNames && (displayType == null || displayType == 5)

    fun needsBridge(sdk: Int, directScrcpy: Boolean): Boolean = sdk >= 37 && !directScrcpy
}
