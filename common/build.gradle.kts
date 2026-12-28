plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.common)
    alias(libs.plugins.setup.repositories)
}

loom {
    accessWidenerPath.set(file("src/main/resources/ferret-common.classtweaker"))
}

dependencies {
    compileOnly(libs.bundles.mixin)
    annotationProcessor(libs.mixin.extras)
}