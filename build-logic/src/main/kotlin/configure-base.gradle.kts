import dev.ithundxr.ferret.gradle.BuildInfo
import dev.ithundxr.ferret.gradle.versionOf

plugins {
    java
    `maven-publish`
}

val modVersion = BuildInfo.MOD_VERSION

// Only return the first 2 components of the minecraft version, ignoring the hotfix component
val artifactMinecraftVersion = versionOf("minecraft")
    .split('.')
    .take(2)
    .joinToString(".")

group = BuildInfo.GROUP
version = "${modVersion}+mc${artifactMinecraftVersion}"

tasks.processResources {
    fun versionProp(name: String) = Pair("${name}_version", versionOf(name))

    val properties = mapOf(
        "mod_id" to BuildInfo.MOD_ID,
        "mod_name" to BuildInfo.MOD_NAME,
        "mod_version" to modVersion,
        "mod_authors" to BuildInfo.AUTHORS.joinToString(", "),
        "mod_authors_json" to BuildInfo.AUTHORS.formatForJson(),
        versionProp("minecraft"),
        versionProp("fabric_api"),
        versionProp("fabric_loader"),
        versionProp("neoforge"),
        versionProp("java"),
    )

    inputs.properties(properties)

    filesMatching(setOf("fabric.mod.json", "META-INF/neoforge.mods.toml")) {
        expand(properties)
    }
}

tasks.withType<Jar> {
    from(rootProject.file("LICENSE"))
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(versionOf("java"))
    withSourcesJar()
}

publishing {
    repositories {
        mavenLocal()
    }

    publications {
        create<MavenPublication>("mavenJava") {
            from(components.getByName("java"))
        }
    }
}

// trick to sneak multiple entries into a single placeholder in a JSON file.
// the file must be valid even with placeholders, so we can't just do something like this: [${placeholder}]
// instead, the placeholder is expected to be in a string, like this: ["${placeholder}"]
// this takes a string in the format 'a, b, c' and adds quotes, so the end result will be like this: a", "b", "c
// when filled into the placeholder, you get a valid list: ["a", "b", "c"]
fun List<String>.formatForJson(): String = joinToString("\", \"")
