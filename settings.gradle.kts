pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net")
    }
}

rootProject.name = "ferret"

for (platform in listOf("common", "fabric", "neoforge")) {
    include(platform)
    project(":$platform").name = "${rootProject.name}-$platform"
}

includeBuild("build-logic")