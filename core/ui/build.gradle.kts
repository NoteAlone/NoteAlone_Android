plugins {
    alias(libs.plugins.notealone.android.library)
    alias(libs.plugins.notealone.compose)
}

android {
    namespace = "com.notealone.core.ui"
}

dependencies {
    // BaseViewModel을 상속하는 화면 모듈도 ViewModel을 알아야 해서 api로 연다.
    api(libs.androidx.lifecycle.viewmodel)
}
