plugins {
    alias(libs.plugins.notealone.android.library)
    alias(libs.plugins.notealone.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.notealone.data"
}

dependencies {
    implementation(project(":core:network"))
    implementation(project(":core:localstorage"))

    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.json)
}
