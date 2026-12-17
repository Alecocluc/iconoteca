// Android Vector Drawable modules: a resource-only `com.android.library`.
// Namespace is derived from the module name so it's globally unique.
// AGP 9 (android.newDsl=true) exposes the DSL via com.android.build.api.dsl,
// not the legacy com.android.build.gradle.LibraryExtension.
import com.android.build.api.dsl.LibraryExtension

plugins {
    id("com.android.library")
    id("icons.publish")
}

val pkgGroup = providers.gradleProperty("icons.group").get()

configure<LibraryExtension> {
    namespace = "$pkgGroup." + project.name.replace('-', '.')
    compileSdk = providers.gradleProperty("icons.compileSdk").get().toInt()
    defaultConfig {
        minSdk = providers.gradleProperty("icons.minSdk").get().toInt()
    }
}
