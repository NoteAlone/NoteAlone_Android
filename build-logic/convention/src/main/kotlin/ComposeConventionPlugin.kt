import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Compose로 UI를 그리는 모듈의 공통 설정 */
class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            dependencies {
                add("implementation", platform(lib("androidx-compose-bom")))
                add("implementation", lib("androidx-compose-ui"))
                add("implementation", lib("androidx-compose-ui-graphics"))
                add("implementation", lib("androidx-compose-ui-tooling-preview"))
                add("implementation", lib("androidx-compose-material3"))
                add("debugImplementation", lib("androidx-compose-ui-tooling"))
            }
        }
    }
}
