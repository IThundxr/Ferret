import dev.ithundxr.ferret.gradle.libraryOf

plugins {
    id("net.fabricmc.fabric-loom")
    id("provide-common")
}

dependencies {
    minecraft(libraryOf("minecraft"))
}
