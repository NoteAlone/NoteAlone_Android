plugins {
    alias(libs.plugins.notealone.android.library)
    alias(libs.plugins.notealone.hilt)
    alias(libs.plugins.room)
}

android {
    namespace = "com.notealone.core.localstorage"
}

room {
    // DB 구조가 바뀐 기록을 남긴다. 앱 업데이트 때 기존 데이터를 옮기는 데 필요하므로 git에 올린다.
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    implementation(libs.androidx.datastore.preferences)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    implementation(libs.kotlinx.coroutines.android)
}
