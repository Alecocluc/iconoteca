// Compose Multiplatform icon modules: KMP + Android library + Compose, the full
// target matrix, JDK 17 toolchain, and compose.foundation. Namespace derived from
// the module name (globally unique). artifactId/POM via icons.publish.
//
// Since AGP 9.0 the classic `com.android.library` plugin is incompatible with
// `kotlin.multiplatform` in the same module; the Android target now comes from
// `com.android.kotlin.multiplatform.library`, configured via `kotlin { android {} }`.
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
    id("icons.publish")
}

val pkgGroup = providers.gradleProperty("icons.group").get()

kotlin {
    android {
        namespace = "$pkgGroup." + project.name.replace('-', '.')
        compileSdk = providers.gradleProperty("icons.compileSdk").get().toInt()
        minSdk = providers.gradleProperty("icons.minSdk").get().toInt()
    }
    jvm()
    js { browser() }
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs { browser() }
    iosArm64()
    iosSimulatorArm64()

    jvmToolchain(17)

    sourceSets {
        commonMain.dependencies {
            implementation(compose.foundation)
        }
    }
}
