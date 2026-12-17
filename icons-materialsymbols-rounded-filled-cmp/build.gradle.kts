plugins {
    id("icons.cmp")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":icons-materialsymbols-cmp"))
        }
    }
}
