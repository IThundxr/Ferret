pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net")
    }
}

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            from(files("./libs.versions.toml"))
        }
    }
}

rootProject.name = "ferret"

includeBuild("build-logic")

rootDir.listFiles()
    .filter { it.isDirectory }
    .filter { it != rootDir }
    .filter { it.name != "buildSrc" && it.name != "build-logic" }
    .filter { it.resolve("build.gradle").exists() || it.resolve("build.gradle.kts").exists() }
    .forEach {
        val projectName = ":${rootProject.name}-${it.toRelativeString(rootDir)}"

        include(projectName)
        project(projectName).projectDir = it 
    }