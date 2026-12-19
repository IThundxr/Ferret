plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.common)
    alias(libs.plugins.setup.repositories)
}

dependencies {
    compileOnly(libs.bundles.mixin)
    annotationProcessor(libs.mixin.extras)
}