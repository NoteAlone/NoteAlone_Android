import java.util.Properties

plugins {
    alias(libs.plugins.notealone.android.library)
    alias(libs.plugins.notealone.hilt)
    alias(libs.plugins.kotlin.serialization)
}

val localProperties = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
}

android {
    namespace = "com.notealone.core.network"

    defaultConfig {
        // 서버 주소는 local.properties에 BASE_URL=https://.../ 형태로 적는다. (마지막 / 필수)
        val baseUrl = localProperties.getProperty("BASE_URL", "http://localhost/")
        buildConfigField("String", "BASE_URL", "\"$baseUrl\"")
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation(project(":core:localstorage"))

    // :data에서 API 인터페이스를 만들 때 Retrofit을 써야 해서 api로 공개한다.
    api(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.json)
}
