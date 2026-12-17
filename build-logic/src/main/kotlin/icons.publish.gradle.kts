// Shared publishing config (Vanniktech -> Maven Central). Vanniktech auto-detects
// the platform from the applied plugin (KotlinMultiplatform for *-cmp modules,
// AndroidSingleVariantLibrary for *-android), so this one plugin serves both.
// artifactId is the module name; group/version come from gradle.properties.
plugins {
    id("com.vanniktech.maven.publish")
}

val pkgGroup = providers.gradleProperty("icons.group").get()
val versionName = providers.gradleProperty("icons.version").get()
val signRequested = providers.gradleProperty("icons.signPublications").orNull == "true"

mavenPublishing {
    coordinates(pkgGroup, project.name, versionName)
    publishToMavenCentral()
    if (signRequested) {
        signAllPublications()
    }
    pom {
        name.set(project.name)
        description.set(
            "Iconoteca ${project.name} — icon pack for Jetpack Compose and Compose Multiplatform"
        )
        inceptionYear.set("2026")
        url.set("https://github.com/alecocluc/iconoteca")
        licenses {
            license {
                name.set("MIT")
                url.set("https://opensource.org/licenses/MIT")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("alecocluc")
                name.set("Álex Coca")
                url.set("https://github.com/alecocluc")
            }
        }
        scm {
            url.set("https://github.com/alecocluc/iconoteca")
            connection.set("scm:git:git://github.com/alecocluc/iconoteca.git")
            developerConnection.set("scm:git:ssh://git@github.com/alecocluc/iconoteca.git")
        }
    }
}
