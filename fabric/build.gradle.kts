plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.fabric)
    alias(libs.plugins.setup.repositories)
}

dependencies {
    implementation(libs.fabric.loader)
    api(libs.fabric.api)
}