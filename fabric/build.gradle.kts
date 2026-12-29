plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.configure.fabric)
    alias(libs.plugins.setup.repositories)
}

loom {
    accessWidenerPath.set(file("src/main/resources/ferret.classtweaker"))
}

dependencies {
    implementation(project(":${parent!!.name}-common"))
    
    implementation(libs.fabric.loader)
    api(libs.fabric.api)
}