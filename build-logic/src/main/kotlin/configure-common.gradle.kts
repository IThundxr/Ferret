import dev.ithundxr.ferret.gradle.bundleOf
import dev.ithundxr.ferret.gradle.libraryOf

plugins {
    id("net.fabricmc.fabric-loom")
}

dependencies {
    minecraft(libraryOf("minecraft"))

    // Fabric mixin has to be added to common manually
    compileOnly(bundleOf("mixin"))
}
