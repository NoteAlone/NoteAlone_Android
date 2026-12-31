plugins {
    alias(libs.plugins.notealone.android.library)
    alias(libs.plugins.notealone.hilt)
}

android {
    namespace = "com.notealone.core.localstorage"
}

dependencies {
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.coroutines.android)
}
