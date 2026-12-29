plugins {
    alias(libs.plugins.configure.base)
    alias(libs.plugins.setup.repositories)
}

val mergedJars: Configuration = configurations.dependencyScope("mergedJars").get()
val mergedSources: Configuration = configurations.dependencyScope("mergedSources").get()

dependencies {
    for (platform in listOf("common", "fabric", "neoforge")) {
        val subprojectPath = "${project.name}-$platform"

        mergedJars(project(path = subprojectPath, configuration = "runtimeElements"))
        mergedSources(project(path = subprojectPath, configuration = "mainSourceElements"))
    }
}

val resolvableMergedClasses = configurations.resolvable("resolvableMergedClasses") {
    extendsFrom(mergedJars)
    isTransitive = false

    attributes {
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.CLASSES))
    }
}

val resolvableMergedResources = configurations.resolvable("resolvableMergedResources") {
    extendsFrom(mergedJars)
    isTransitive = false

    attributes {
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.RESOURCES))
    }
}

val resolvableMergedSources = configurations.resolvable("resolvableMergedSources") {
    extendsFrom(mergedSources)
    isTransitive = false
}

tasks.withType<Jar> {
    from(rootProject.file("LICENSE"))
}

tasks.named<Jar>("jar") {
    from(resolvableMergedClasses, resolvableMergedResources)
    duplicatesStrategy = DuplicatesStrategy.FAIL
}

tasks.named<Jar>("sourcesJar") {
    from(resolvableMergedSources)
    duplicatesStrategy = DuplicatesStrategy.FAIL
}

publishing {
    repositories {
        mavenLocal()
    }

    publications {
        create<MavenPublication>("mavenJava") {
            from(components.getByName("java"))
        }
    }
}