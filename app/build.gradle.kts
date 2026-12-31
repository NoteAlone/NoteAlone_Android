plugins {
    alias(libs.plugins.notealone.android.application)
    alias(libs.plugins.notealone.compose)
    alias(libs.plugins.notealone.hilt)
}

android {
    namespace = "com.notealone.app"

    defaultConfig {
        applicationId = "com.notealone.app"
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    // 화면
    implementation(project(":presentation:auth"))
    implementation(project(":presentation:user"))
    implementation(project(":presentation:counselor"))

    // 데이터, 공통 UI
    implementation(project(":data"))
    implementation(project(":core:ui"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
}
