import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * 화면 모듈(:presentation:*)의 공통 설정
 *
 * 화면 모듈은 :data와 :core:ui만 사용한다.
 * 다른 화면 모듈은 여기에도, 각 모듈의 build.gradle.kts에도 추가하지 않는다.
 */
class PresentationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("notealone.android.library")
            pluginManager.apply("notealone.compose")
            pluginManager.apply("notealone.hilt")
            pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

            dependencies {
                add("implementation", project(":data"))
                add("implementation", project(":core:ui"))

                add("implementation", lib("androidx-lifecycle-runtime-compose"))
                add("implementation", lib("androidx-navigation-compose"))
                add("implementation", lib("hilt-viewmodel-compose"))
                add("implementation", lib("kotlinx-serialization-json"))
                add("implementation", lib("lottie-compose"))
            }
        }
    }
}
