import dev.ithundxr.ferret.gradle.BuildInfo
import dev.ithundxr.ferret.gradle.versionOf
import net.neoforged.moddevgradle.internal.utils.StringUtils

plugins {
    id("net.neoforged.moddev")
    id("consume-common")
}

neoForge {
    version = versionOf("neoforge")
    validateAccessTransformers = true

    mods.maybeCreate(BuildInfo.MOD_ID).apply {
        sourceSet(sourceSets.getByName("main"))
    }

    runs {
        create("client") {
            client()

            jvmArguments.addAll(BuildInfo.RunConfig.JVM_ARGUMENTS)
            systemProperties.putAll(BuildInfo.RunConfig.SYSTEM_PROPERTIES)
            programArguments.addAll(BuildInfo.RunConfig.PROGRAM_ARGUMENTS)
        }

        create("server") {
            server()

            programArguments.add("--nogui")
        }

        // These runs should be generic gradle runs however that isn't possible until
        // https://github.com/neoforged/ModDevGradle/pull/360 gets merged.
        configureEach {
            systemProperty("forge.logging.markers", "")
            systemProperty("forge.logging.console.level", "debug")
            
            // Standardized naming for runs & separate folder
            ideName = "${BuildInfo.MOD_NAME} NeoForge ${StringUtils.capitalize(name)} ($path)"
            ideFolderName = "NeoForge"
        }
    }
}
