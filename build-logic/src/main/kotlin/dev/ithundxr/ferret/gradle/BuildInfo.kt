package dev.ithundxr.ferret.gradle

object BuildInfo {
    const val MOD_ID = "ferret"
    const val MOD_NAME = "Ferret"
    const val MOD_VERSION = "0.1.0"
    
    const val GROUP = "dev.ithundxr.ferret"
    val AUTHORS = listOf("IThundxr")
    
    object RunConfig {
        val JVM_ARGUMENTS = listOf(
            "-XX:+IgnoreUnrecognizedVMOptions",
            "-XX:+AllowEnhancedClassRedefinition"
        )

        val SYSTEM_PROPERTIES = mapOf(
            "mixin.debug.export" to "true"
        )

        val PROGRAM_ARGUMENTS = listOf(
            "--renderDebugLabels",
            "--vulkanValidation"
        )

        val ENVIRONMENT_VARIABLES = mapOf(
            "VK_KHRONOS_VALIDATION_VALIDATE_BEST_PRACTICES" to "true",
            "VK_KHRONOS_VALIDATION_REPORT_FLAGS" to "error,warn,perf",
        )
    }
}