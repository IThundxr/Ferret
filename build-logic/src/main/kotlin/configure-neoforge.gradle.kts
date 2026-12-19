import dev.ithundxr.ferret.gradle.Constants
import dev.ithundxr.ferret.gradle.getExt
import dev.ithundxr.ferret.gradle.versionOf
import net.neoforged.moddevgradle.internal.utils.StringUtils

plugins {
    id("net.neoforged.moddev")
    id("consume-common")
}

val modId = getExt("mod_id")
val modName = getExt("mod_name")

neoForge {
    version = versionOf("neoforge")
    validateAccessTransformers = true

    mods.maybeCreate(modId).apply {
        sourceSet(sourceSets.getByName("main"))
    }

    runs {
        create("client") {
            client()

            jvmArguments.addAll(Constants.JVM_ARGUMENTS)
            systemProperties.putAll(Constants.SYSTEM_PROPERTIES)
            programArguments.addAll(Constants.PROGRAM_ARGUMENTS)
        }

        create("server") {
            server()

            programArguments.add("--nogui")
        }

        configureEach {
            ideName = "$modName NeoForge ${StringUtils.capitalize(name)} ($path)"
            ideFolderName = "NeoForge"

            systemProperty("forge.logging.markers", "")
            systemProperty("forge.logging.console.level", "debug")
        }
    }
}
