package dev.ithundxr.ferret.gradle

object Constants {
    val JVM_ARGUMENTS = listOf(
        "-XX:+IgnoreUnrecognizedVMOptions",
        "-XX:+AllowEnhancedClassRedefinition"
    )

    val SYSTEM_PROPERTIES = mapOf(
        "mixin.debug.export" to "true",
        "mixin.debug.verbose" to "true"
    )

    val PROGRAM_ARGUMENTS = listOf(
        "--renderDebugLabels"
    )
}
