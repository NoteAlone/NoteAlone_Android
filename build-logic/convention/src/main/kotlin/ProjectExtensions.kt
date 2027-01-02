import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.getByType

internal const val MIN_SDK = 26
internal const val TARGET_SDK = 36

/** gradle/libs.versions.toml에 적힌 라이브러리를 이름으로 찾는다. */
internal fun Project.lib(name: String): Provider<MinimalExternalModuleDependency> =
    extensions.getByType<VersionCatalogsExtension>().named("libs").findLibrary(name).get()
