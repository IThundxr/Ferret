import dev.ithundxr.ferret.gradle.BuildInfo
import dev.ithundxr.ferret.gradle.libraryOf
import net.fabricmc.loom.task.RenderDocRunTask
import net.fabricmc.loom.task.RenderDocRunUITask
import net.fabricmc.loom.task.RunGameTask
import net.fabricmc.loom.util.Strings

plugins {
    id("net.fabricmc.fabric-loom")
}

// Dependencies
dependencies {
    minecraft(libraryOf("minecraft"))
}

// Few helper props for sharing basic configuration between projects (such as tracy/renderdoc support)
val tracyCapturePath = providers.gradleProperty("loom.tracyCapturePath").map { File(it) }
val renderDocCliPath = providers.gradleProperty("loom.renderDocCliPath").map { File(it) }
val renderDocUiPath = providers.gradleProperty("loom.renderDocUiPath").map { File(it) }

loom {
    mods.maybeCreate(BuildInfo.MOD_ID).apply {
        sourceSet("main")
        sourceSet("main", ":${parent!!.name}-common")
    }

    runs {
        named("client") {
            jvmArguments.addAll(BuildInfo.RunConfig.JVM_ARGUMENTS)
            systemProperties.putAll(BuildInfo.RunConfig.SYSTEM_PROPERTIES)
            programArguments.addAll(BuildInfo.RunConfig.PROGRAM_ARGUMENTS)
            environmentVars.putAll(BuildInfo.RunConfig.ENVIRONMENT_VARIABLES)
        }

        // If tracy is available create a run which inherits from the client run
        if (tracyCapturePath.isPresent) {
            create("clientTracy") {
                inherit(getByName("client"))
            }
        }

        named("server")

        configureEach {
            generateRunConfig = true
            preferGradleTask = true

            // Standardized naming for runs & separate folder
            displayName = "${BuildInfo.MOD_NAME} Fabric ${Strings.capitalizeCamelCaseName(name)}"
            ideConfigFolder = "Fabric"
        }
    }
}

// Setup paths for tracy/renderdoc
tasks {
    if (tracyCapturePath.isPresent) {
        named<RunGameTask>("runClientTracy").configure {
            tracy {
                tracyCapture.set(tracyCapturePath.get())
                output.set(workingDir.resolve("profile.tracy"))
            }
        }
    }

    if (renderDocCliPath.isPresent) {
        withType<RenderDocRunTask>().configureEach {
            renderDocExecutable.set(renderDocCliPath.get())
        }
    }

    if (renderDocUiPath.isPresent) {
        withType<RenderDocRunUITask>().configureEach {
            renderDocExecutable.set(renderDocUiPath.get())
        }
    }
}
