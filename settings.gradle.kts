pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // lets Gradle auto-provision the JVM toolchain (JDK 17) when missing
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "iconoteca"

// Auto-include every generated icon module: a top-level `icons-*` dir with a
// build file. Adding a pack therefore needs no settings edit (CI reads this for
// the publish matrix — ARCHITECTURE §8).
rootDir.listFiles()
    ?.filter { it.isDirectory && it.name.startsWith("icons-") && it.resolve("build.gradle.kts").exists() }
    ?.sortedBy { it.name }
    ?.forEach { include(":${it.name}") }
