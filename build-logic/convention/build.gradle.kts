plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "notealone.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "notealone.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("compose") {
            id = "notealone.compose"
            implementationClass = "ComposeConventionPlugin"
        }
        register("hilt") {
            id = "notealone.hilt"
            implementationClass = "HiltConventionPlugin"
        }
        register("presentation") {
            id = "notealone.presentation"
            implementationClass = "PresentationConventionPlugin"
        }
    }
}
