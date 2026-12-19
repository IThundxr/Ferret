import dev.ithundxr.ferret.gradle.getProperty
import dev.ithundxr.ferret.gradle.versionOf
import org.gradle.kotlin.dsl.support.uppercaseFirstChar

plugins {
    java
    `maven-publish`
}

val modId = parent!!.name
val modName = modId.uppercaseFirstChar()
val modVersion = versionOf("mod-version")

ext["mod_id"] = modId
ext["mod_name"] = modName

// Only return the first 2 components of the minecraft version, ignoring the hotfix component
val artifactMinecraftVersion = versionOf("minecraft")
    .split('.')
    .take(2)
    .joinToString(".")

group = "dev.ithundxr.${modId}"
version = "${modVersion}+mc${artifactMinecraftVersion}"

// TODO - Move elsewhere
val authors = "IThundxr"
tasks.processResources {
    fun prop(name: String) = Pair(name, getProperty(name))
    fun versionProp(name: String) = Pair("${name}_version", versionOf(name))

    val properties = mapOf(
        "mod_id" to modId,
        "mod_name" to modName,
        "mod_version" to modVersion,
        "mod_authors" to authors,
        "mod_authors_json" to authors.formatForJson(),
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
    from(rootProject.file("LICENSE.md"))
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
            suppressAllPomMetadataWarnings()
        }
    }
}

// trick to sneak multiple entries into a single placeholder in a JSON file.
// the file must be valid even with placeholders, so we can't just do something like this: [${placeholder}]
// instead, the placeholder is expected to be in a string, like this: ["${placeholder}"]
// this takes a string in the format 'a, b, c' and adds quotes, so the end result will be like this: a", "b", "c
// when filled into the placeholder, you get a valid list: ["a", "b", "c"]
fun String.formatForJson(): String = split(", ").joinToString("\", \"")
