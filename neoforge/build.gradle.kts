plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.neoforge)
    alias(libs.plugins.setup.repositories)
}

neoForge {
    interfaceInjectionData.from(file("src/main/resources/interfaces.json"))
}

dependencies {
    implementation(project(":${parent!!.name}-common"))
}