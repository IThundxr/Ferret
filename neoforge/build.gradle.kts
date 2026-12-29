plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.neoforge)
    alias(libs.plugins.setup.repositories)
}

dependencies {
    implementation(project(":${parent!!.name}-common"))
}